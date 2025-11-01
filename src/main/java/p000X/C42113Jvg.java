package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import com.facebook.inject.FbInjector;
import com.google.common.base.Throwables;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.Jvg */
/* loaded from: classes8.dex */
public final class C42113Jvg implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, AudioManager.OnAudioFocusChangeListener, MediaPlayer.OnErrorListener {
    public Uri A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;
    public float A04;
    public final Context A05 = AbstractC22353AkE.A08(FbInjector.A00());
    public final Handler A06;
    public final C273418w A07;
    public final Runnable A08;
    public final Set A09;
    public final Set A0A;
    public final C0K4 A0B;
    public final Context A0C;

    public C42113Jvg() {
        Context contextA0D = C18N.A0D();
        this.A0C = contextA0D;
        this.A07 = C27791Ba.A00(contextA0D, 131211);
        WeakHashMap weakHashMap = new WeakHashMap();
        if (!weakHashMap.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.A09 = new Rd1(weakHashMap);
        this.A0B = AnonymousClass016.A00(C0RG.A00, new C22377Akd(this, 18));
        WeakHashMap weakHashMap2 = new WeakHashMap();
        if (!weakHashMap2.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.A0A = new Rd1(weakHashMap2);
        this.A01 = C0RG.A0C;
        this.A06 = AnonymousClass001.A09();
        this.A08 = new KSO(this);
    }

    public static MediaPlayer A00(C42113Jvg c42113Jvg) {
        return (MediaPlayer) c42113Jvg.A0B.getValue();
    }

    private final void A01() throws IllegalStateException {
        if (((AudioManager) C273418w.A0D(this.A07)).requestAudioFocus(this, 3, 1) == 1) {
            A04(C0RG.A00);
            MediaPlayer mediaPlayerA00 = A00(this);
            mediaPlayerA00.start();
            A03(this, mediaPlayerA00.getDuration(), mediaPlayerA00.getCurrentPosition());
            Runnable runnable = this.A08;
            runnable.run();
            this.A06.postDelayed(runnable, 200L);
        }
    }

    public static final void A02(Uri uri, InterfaceC44308KuT interfaceC44308KuT, C42113Jvg c42113Jvg) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Integer num;
        Integer num2;
        boolean zA0U = C24750yX.A0U(uri, interfaceC44308KuT);
        if (uri.equals(c42113Jvg.A00) && (num = c42113Jvg.A01) != (num2 = C0RG.A0C)) {
            if (num == C0RG.A00) {
                c42113Jvg.A06();
                return;
            } else if (num != C0RG.A0N) {
                c42113Jvg.A01();
                return;
            } else {
                c42113Jvg.A04(num2);
                A00(c42113Jvg).setOnPreparedListener(null);
                return;
            }
        }
        c42113Jvg.A07();
        c42113Jvg.A0A.clear();
        c42113Jvg.A00 = uri;
        Set set = c42113Jvg.A09;
        set.add(interfaceC44308KuT);
        c42113Jvg.A04(C0RG.A0N);
        try {
            MediaPlayer mediaPlayerA00 = A00(c42113Jvg);
            c42113Jvg.A03 = zA0U;
            mediaPlayerA00.reset();
            Uri uri2 = c42113Jvg.A00;
            if (uri2 != null) {
                try {
                    mediaPlayerA00.setDataSource(c42113Jvg.A05, uri2);
                } catch (IllegalStateException unused) {
                    mediaPlayerA00.reset();
                    Context context = c42113Jvg.A05;
                    Uri uri3 = c42113Jvg.A00;
                    C24750yX.A0F(uri3);
                    mediaPlayerA00.setDataSource(context, uri3);
                }
                mediaPlayerA00.setAudioStreamType(3);
                mediaPlayerA00.setOnPreparedListener(c42113Jvg);
                mediaPlayerA00.setOnCompletionListener(c42113Jvg);
                mediaPlayerA00.setOnErrorListener(c42113Jvg);
                mediaPlayerA00.prepareAsync();
            }
        } catch (Exception e) {
            Object obj = Throwables.jla;
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            stringWriter.toString();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public static final void A03(C42113Jvg c42113Jvg, int i, int i2) {
        float f;
        float fLog = 0.0f;
        if (i > 0 && i2 >= 0 && i2 <= i) {
            if (i2 < 1200) {
                f = i2 * 0.083333336f;
            } else if (i - i2 < 1200) {
                f = 100.0f - ((i2 - (i - 1200)) * 0.083333336f);
            } else {
                fLog = 1.0f;
                if (c42113Jvg.A04 == 1.0f) {
                    return;
                }
            }
            fLog = 1.0f - ((float) (Math.log(100.0f - f) / Math.log(100.0d)));
        }
        c42113Jvg.A04 = fLog;
        MediaPlayer mediaPlayerA00 = A00(c42113Jvg);
        float f2 = c42113Jvg.A04;
        mediaPlayerA00.setVolume(f2, f2);
    }

    private final void A04(Integer num) {
        Uri uri;
        C24750yX.A0G(num, 0);
        this.A01 = num;
        C40768JRn c40768JRn = new C40768JRn();
        c40768JRn.A02 = num;
        for (InterfaceC44308KuT interfaceC44308KuT : this.A09) {
            if (interfaceC44308KuT != null && (uri = this.A00) != null) {
                interfaceC44308KuT.CVB(uri, c40768JRn);
            }
        }
    }

    public final int A05() {
        if (!this.A03) {
            return 0;
        }
        C0K4 c0k4 = this.A0B;
        return Math.max(((MediaPlayer) c0k4.getValue()).getDuration() - ((MediaPlayer) c0k4.getValue()).getCurrentPosition(), 0);
    }

    public final void A06() throws IllegalStateException {
        A04(C0RG.A01);
        A00(this).pause();
        this.A06.removeCallbacks(this.A08);
        ((AudioManager) C273418w.A0D(this.A07)).abandonAudioFocus(this);
    }

    public final void A07() throws IllegalStateException {
        if (this.A02) {
            C0K4 c0k4 = this.A0B;
            ((MediaPlayer) c0k4.getValue()).setOnPreparedListener(null);
            if (((MediaPlayer) c0k4.getValue()).isPlaying()) {
                ((MediaPlayer) c0k4.getValue()).stop();
            }
        }
        this.A06.removeCallbacks(this.A08);
        A04(C0RG.A0C);
        this.A09.clear();
        ((AudioManager) C273418w.A0D(this.A07)).abandonAudioFocus(this);
        this.A00 = null;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) throws IllegalStateException {
        if (i == -3 || i == -2) {
            Integer num = this.A01;
            if (num == C0RG.A00) {
                A06();
                return;
            } else if (num != C0RG.A0N) {
                return;
            }
        } else if (i != -1) {
            if (i == 1 && this.A01 == C0RG.A01) {
                A01();
                return;
            }
            return;
        }
        A07();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
        C24750yX.A0G(mediaPlayer, 0);
        A07();
        Set set = this.A0A;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((MediaPlayer.OnCompletionListener) it.next()).onCompletion(mediaPlayer);
        }
        set.clear();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            it.next();
        }
        A07();
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        this.A03 = true;
        A01();
    }
}
