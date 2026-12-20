package com.palata.game

import android.app.Activity
import android.os.Bundle
import android.graphics.*
import android.view.*
import android.media.ToneGenerator
import android.media.AudioManager

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN)
        setContentView(PalataView(this))
    }
}

private class PalataView(context: android.content.Context) : View(context) {
    companion object { private val tone = ToneGenerator(AudioManager.STREAM_MUSIC, 35) }
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private val title = Paint(Paint.ANTI_ALIAS_FLAG).apply { typeface = Typeface.create("serif", Typeface.BOLD); color = Color.rgb(224,218,202); textSize = 42f }
    private val body = Paint(Paint.ANTI_ALIAS_FLAG).apply { typeface = Typeface.create("serif", Typeface.NORMAL); color = Color.rgb(194,190,178); textSize = 19f }
    private val small = Paint(Paint.ANTI_ALIAS_FLAG).apply { typeface = Typeface.create("sans-serif", Typeface.NORMAL); color = Color.rgb(145,145,136); textSize = 13f }
    private var page = 0
    private val pages = listOf(
        "Ночная смена" to "Психиатрическая клиника Святой Агнес. 03:17.\n\nВы — доктор, вызванный на ночное дежурство. Предыдущий врач оставил только короткую записку: «Не отвечайте, если палата 13 позовёт вас по имени».",
        "Коридор" to "Лампы гудят над пустым коридором. На стене часы остановились. За дверью поста слышен скрежет — будто кто-то медленно двигает мебель.\n\nНа полу лежит карточка доступа. На ней свежая надпись: ВЫ УЖЕ БЫЛИ ЗДЕСЬ.",
        "Пост медсестры" to "На столе — журнал дежурств, чашка с остывшим чаем и кассета без подписи. Последняя запись сделана вашим почерком. Но вы никогда не работали в этой клинике.\n\nВ журнале упоминается пациент: ЭЛИАС ВЕЙЛ. Палата 13.",
        "Архив" to "Папки пахнут сыростью. В деле Вейла вместо фотографии прикреплено зеркало. Внутри — протокол эксперимента «ПАМЯТЬ И НАБЛЮДАТЕЛЬ».\n\nПоследняя строка подчёркнута красным: «Наблюдатель не должен узнавать себя».",
        "Палата 13" to "Дверь открывается сама. Внутри стоит человек спиной к вам. На стене десятки царапин складываются в одну фразу: «Доктор, вы опоздали».\n\nЧеловек поворачивается. У него ваше лицо.",
        "Последняя запись" to "Вы находите диктофон. Из динамика звучит ваш собственный голос: «Если ты это слушаешь, значит, цикл начался снова. Не выпускай его. И главное — не верь тому, кто назовёт тебя доктором».",
        "Конец смены" to "За окном сереет небо. В коридоре снова горит свет. На столе лежит свежий журнал дежурств.\n\nВ графе «Следующий врач» уже вписано ваше имя. Чернила ещё не высохли."
    )
    override fun onDraw(c: Canvas) {
        super.onDraw(c)
        c.save(); c.scale(width / 420f, height / 840f)
        p.shader = LinearGradient(0f,0f,420f,840f,intArrayOf(Color.rgb(13,16,17),Color.rgb(27,29,28),Color.rgb(8,10,11)),null,Shader.TileMode.CLAMP)
        c.drawRect(0f,0f,420f,840f,p); p.shader=null
        p.color=Color.argb(55,0,0,0); c.drawRect(0f,0f,420f,840f,p)
        p.color=Color.rgb(40,43,40); p.strokeWidth=1f
        for(i in 0..9){val y=440f+i*i*3.2f;c.drawLine(0f,y,420f,y,p)}
        c.drawLine(0f,480f,210f,330f,p);c.drawLine(420f,480f,210f,330f,p)
        p.shader=RadialGradient(210f,110f,180f,intArrayOf(Color.argb(42,190,185,150),Color.argb(0,190,185,150)),null,Shader.TileMode.CLAMP)
        c.drawCircle(210f,110f,180f,p);p.shader=null
        p.color=Color.rgb(74,75,67);c.drawRoundRect(166f,105f,254f,114f,3f,3f,p)
        if(page==0) drawStart(c) else drawStory(c)
        for(i in 0..90){val x=((i*73+page*29)%420).toFloat();val y=((i*137+page*61)%840).toFloat();p.color=Color.argb(12,220,215,195);c.drawPoint(x,y,p)}
        c.restore()
    }
    private fun drawStart(c:Canvas){
        p.color=Color.rgb(125,36,34);c.drawRect(38f,278f,42f,408f,p)
        title.textSize=58f;title.color=Color.rgb(218,211,194);c.drawText("PALATA",54f,335f,title)
        body.textSize=15f;body.color=Color.rgb(145,143,132);c.drawText("ЗАПИСИ НОЧНОГО ДЕЖУРСТВА",57f,366f,body)
        body.textSize=18f;body.color=Color.rgb(186,181,166);drawLines(c,"Некоторые двери лучше не открывать.",58f,445f,body,26f)
        button(c,"НАЧАТЬ СМЕНУ",58f,610f,362f,670f)
        small.textSize=12f;c.drawText("ПСИХОЛОГИЧЕСКИЙ ХОРРОР  •  ГЛАВА I",58f,715f,small)
        small.textSize=11f;c.drawText("НАДЕНЬТЕ НАУШНИКИ. НЕ ДОВЕРЯЙТЕ ТИШИНЕ.",58f,740f,small)
    }
    private fun drawStory(c:Canvas){
        small.textSize=12f;small.color=Color.rgb(139,137,125);c.drawText("КЛИНИКА СВЯТОЙ AGNES     •     03:17",28f,52f,small)
        p.color=Color.rgb(110,35,32);c.drawRect(28f,76f,32f,125f,p)
        title.textSize=31f;title.color=Color.rgb(218,211,194);c.drawText(pages[page].first,48f,111f,title)
        p.color=Color.rgb(18,21,21);c.drawRoundRect(282f,166f,390f,430f,4f,4f,p)
        p.color=Color.rgb(53,55,50);p.style=Paint.Style.STROKE;p.strokeWidth=2f;c.drawRoundRect(282f,166f,390f,430f,4f,4f,p);p.style=Paint.Style.FILL
        p.color=Color.rgb(92,79,59);c.drawCircle(367f,302f,4f,p)
        p.color=Color.argb(20,200,190,160);c.drawRect(290f,175f,382f,420f,p)
        p.color=Color.argb(226,15,18,18);c.drawRoundRect(28f,450f,392f,700f,5f,5f,p)
        p.color=Color.rgb(70,67,57);p.style=Paint.Style.STROKE;c.drawRoundRect(28f,450f,392f,700f,5f,5f,p);p.style=Paint.Style.FILL
        body.textSize=18f;body.color=Color.rgb(202,197,181);drawLines(c,pages[page].second,50f,490f,body,28f)
        val label=when(page){1->"ОСМОТРЕТЬ КАРТОЧКУ";2->"ПРОЧИТАТЬ ЖУРНАЛ";3->"ИЗУЧИТЬ ДЕЛО";4->"ВОЙТИ В ПАЛАТУ";5->"ПРОСЛУШАТЬ ЗАПИСЬ";else->"ПРОДОЛЖИТЬ"}
        button(c,label,28f,735f,392f,792f)
        small.textSize=11f;c.drawText("ГЛАВА I     •     ${page.toString().padStart(2,'0')} / 06",28f,820f,small)
    }
    private fun drawLines(c:Canvas,text:String,x:Float,y:Float,paint:Paint,line:Float){
        var yy=y
        text.split("\n").forEach{para->
            var current=""
            para.split(" ").forEach{word->
                val test=if(current.isEmpty())word else "$current $word"
                if(paint.measureText(test)>315f&&current.isNotEmpty()){c.drawText(current,x,yy,paint);yy+=line;current=word}else current=test
            }
            if(current.isNotEmpty()){c.drawText(current,x,yy,paint);yy+=line};yy+=8f
        }
    }
    private fun button(c:Canvas,text:String,l:Float,t:Float,r:Float,b:Float){
        p.color=Color.rgb(91,37,34);c.drawRoundRect(l,t,r,b,3f,3f,p)
        p.color=Color.rgb(143,75,62);p.style=Paint.Style.STROKE;p.strokeWidth=1f;c.drawRoundRect(l,t,r,b,3f,3f,p);p.style=Paint.Style.FILL
        val tp=Paint(Paint.ANTI_ALIAS_FLAG).apply{color=Color.rgb(237,225,205);textSize=14f;typeface=Typeface.create("sans-serif-medium",Typeface.NORMAL);textAlign=Paint.Align.CENTER;letterSpacing=.08f}
        c.drawText(text,(l+r)/2f,(t+b)/2f+5f,tp)
    }
    override fun onTouchEvent(e:MotionEvent):Boolean{
        if(e.action==MotionEvent.ACTION_UP){
            page=if(page==0)1 else if(page==6)0 else page+1
            tone.startTone(ToneGenerator.TONE_PROP_BEEP,75);invalidate();return true
        };return true
    }
}
