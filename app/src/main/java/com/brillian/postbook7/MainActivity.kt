package com.brillian.postbook7

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    // data buku
    private val titles = arrayOf(
        "Politik Hukum dalam Pengelolaan Keuangan Daerah",
        "Politik Identitas: Dalam Perspektif Al-Qur`An dan Teori Modern",
        "Pengantar Ilmu Politik : Tiga Aspek Perspektif Ilmu Politik",
        "Antara Hukum dan Politik: Membedah Putusan MK dalam Sengketa Pilpres 2024"
    )

    private val dates = arrayOf(
        "29 Nov 2013",
        "8 Sep 2022",
        "8 Agu 2023",
        "12 Des 2024"
    )

    private val descriptions = arrayOf(
        "Politik Hukum dalam Pengelolaan Keuangan Daerah: Pembentukan dan pembangunan hukum dalam bidang pengelolaan keuangan daerah tidak dapat dilepaskan dari tujuan negara Indonesia yang telah digariskan dalam konstitusi negara Indonesia. Pengelolaan keuangan daerah yang berpihak kepada rakyat merupakan...",
        "Agama bisa menjadi bagian sentral dari identitas seseorang. Kata agama berasal dari kata Latin yang berarti “mengikat.” Agama sebagai “sistem kepercayaan dan ritual yang terorganisir yang berpusat pada yang gaib” (Wallace, 2013). Menjadi anggota suatu agama sering kali berarti lebih dari sekadar berbagi keyakinan dan berpartisipasi dalam...",
        "Tahukah Anda apa itu Diskursus Politik? Diskursus mengenai politik tidak ada habisnya, selama manusia masih menapaki kaki di muka bumi maka selama itu pula kebutuhannya terhadap politik selalu melekat. Hal tersebut dikarenakan bahwa seluruh roda penggerak dalam kehidupan ini memerlukan peran politik di dalamnya, meskipun...",
        "Buku ini memuat perdebatan mengenai bagaimana pelaksanaan pemilihan umum presiden dan wakil presiden tahun 2024. Perdebatan yang disajikan tak melulu hukum, namun juga politik, etika dan psikologi. Buku ini juga dilengkapi dengan argumentasi para pakar dan hakim konstitusi dalam memandang pelaksanaan pemilihan umum presiden..."
    )

    private val images = arrayOf(
        R.drawable.hp1,
        R.drawable.hp2,
        R.drawable.hp3,
        R.drawable.hp4
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Politik Books"

        val card1: CardView = findViewById(R.id.card1)
        val card2: CardView = findViewById(R.id.card2)
        val card3: CardView = findViewById(R.id.card3)
        val card4: CardView = findViewById(R.id.card4)

        card1.setOnClickListener { openDetail(0) }
        card2.setOnClickListener { openDetail(1) }
        card3.setOnClickListener { openDetail(2) }
        card4.setOnClickListener { openDetail(3) }
    }

    private fun openDetail(index: Int) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("title", titles[index])
            putExtra("date", dates[index])
            putExtra("desc", descriptions[index])
            putExtra("image", images[index])
        }
        startActivity(intent)
    }
}
