package p000X;

import android.app.Application;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import androidx.lifecycle.ViewModel;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Axx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23146Axx extends ViewModel {
    public Application A00;
    public MediaPlayer A01;
    public Handler A02;
    public AnonymousClass473 A03;
    public CZI A04;
    public Runnable A05;
    public String A06;
    public AtomicBoolean A07;
    public C0WC A08;
    public C0WC A09;
    public C0WF A0A;
    public C0WF A0B;
    public C0WF A0C;

    public static final void A00(C23146Axx c23146Axx) throws IllegalStateException {
        try {
            MediaPlayer mediaPlayer = c23146Axx.A01;
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
        } catch (IllegalStateException unused) {
        }
        c23146Axx.A02.removeCallbacks(c23146Axx.A05);
    }

    public static final void A01(C23146Axx c23146Axx) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String str;
        if (AbstractC22359AkK.A1b(c23146Axx.A0A)) {
            try {
                MediaPlayer mediaPlayer = c23146Axx.A01;
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
            } catch (IllegalStateException unused) {
            }
            CZI czi = c23146Axx.A04;
            if (czi == null || (str = czi.A05) == null) {
                return;
            }
            Uri uri = Uri.parse(str);
            try {
                MediaPlayer mediaPlayer2 = c23146Axx.A01;
                mediaPlayer2.reset();
                mediaPlayer2.setDataSource(c23146Axx.A00, uri);
                mediaPlayer2.setOnPreparedListener(new DDQ(c23146Axx, 1));
                mediaPlayer2.prepareAsync();
            } catch (Exception unused2) {
            }
        }
    }
}
