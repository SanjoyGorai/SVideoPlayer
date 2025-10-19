package san.joy.video.gorai.activities

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Looper
import san.joy.video.gorai.R
import san.joy.video.gorai.databinding.ActivitySpalashBinding

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    lateinit var binding: ActivitySpalashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySpalashBinding.inflate(layoutInflater)
        setContentView(binding.root)



    }
}