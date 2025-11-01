package p000X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8Lm */
/* loaded from: classes5.dex */
public final class C176398Lm {
    public static AudioAttributesCompat A0J;
    public C185568o1 A00;
    public Runnable A01;
    public final Handler A02;
    public final InterfaceC22218Ahv A03;
    public final C176438Lq A04;
    public final C176418Lo A05;
    public final InterfaceC22276Aiw A06;
    public final C176388Ll A07;
    public final Queue A08;
    public final Function0 A09;
    public final Context A0A;
    public final AudioManager A0B;
    public final AbstractC201729hk A0C;
    public final InterfaceC22203Ahb A0D;
    public final C176378Lk A0E;
    public final InterfaceC09530Lf A0F;
    public final Function0 A0G;
    public final Function2 A0H;
    public final C4D0 A0I;

    static {
        C5v9 c5v9 = new C5v9();
        AudioAttributes.Builder builder = c5v9.A00;
        builder.setUsage(6);
        builder.setContentType(4);
        AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.A00 = audioAttributesImplApi26A00;
        A0J = audioAttributesCompat;
    }

    public C176398Lm(Context context, AudioManager audioManager, AbstractC201729hk abstractC201729hk, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv, InterfaceC22276Aiw interfaceC22276Aiw, C176388Ll c176388Ll, C176378Lk c176378Lk, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(audioManager, 2);
        C24750yX.A0G(c176388Ll, 5);
        C24750yX.A0G(interfaceC22218Ahv, 6);
        C24750yX.A0G(abstractC201729hk, 8);
        C24750yX.A0G(interfaceC09530Lf, 9);
        this.A0A = context;
        this.A0B = audioManager;
        this.A0E = c176378Lk;
        this.A06 = interfaceC22276Aiw;
        this.A07 = c176388Ll;
        this.A03 = interfaceC22218Ahv;
        this.A0C = abstractC201729hk;
        this.A0F = interfaceC09530Lf;
        C43081up c43081upA02 = AbstractC42831uN.A02(new C42451tj(null).plus(interfaceC09530Lf));
        this.A0I = c43081upA02;
        InterfaceC22203Ahb interfaceC22203Ahb = new InterfaceC22203Ahb() { // from class: X.8Ln
            @Override // p000X.InterfaceC22203Ahb
            public synchronized void C7G() {
                C176398Lm.A04(this.A00);
            }

            @Override // p000X.InterfaceC22203Ahb
            public synchronized void CDc() {
                C176398Lm c176398Lm = this.A00;
                c176398Lm.A07();
                c176398Lm.A07.A00();
            }

            @Override // p000X.InterfaceC22203Ahb
            public void CPi() {
                C176398Lm c176398Lm = this.A00;
                AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                c176398Lm.A07.A00();
            }

            @Override // p000X.InterfaceC22203Ahb
            public synchronized void CbR() {
                C176398Lm c176398Lm = this.A00;
                AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                C176438Lq c176438Lq = c176398Lm.A04;
                MediaPlayer mediaPlayer = c176438Lq.A00;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    c176438Lq.A04.AMZ("RingtoneMediaPlayer", "MediaPlayer paused", C18N.A1Z());
                    MediaPlayer mediaPlayer2 = c176438Lq.A00;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.pause();
                    }
                }
            }
        };
        this.A0D = interfaceC22203Ahb;
        this.A0H = new C186598qI(this, 1);
        this.A09 = new C186638qM(this, 34);
        this.A0G = new C186638qM(this, 33);
        this.A08 = new LinkedList();
        this.A05 = new C176418Lo(audioManager, interfaceC22175Ah3, interfaceC22218Ahv, interfaceC22203Ahb);
        this.A02 = new Handler(Looper.getMainLooper());
        this.A04 = new C176438Lq(context, audioManager, abstractC201729hk, interfaceC22218Ahv, c43081upA02);
    }

    public static final String A00(C185568o1 c185568o1, C176398Lm c176398Lm) {
        Uri uri = c185568o1.A01;
        String lastPathSegment = uri != null ? uri.getLastPathSegment() : c176398Lm.A0A.getResources().getResourceEntryName(c185568o1.A00);
        if (lastPathSegment == null) {
            c176398Lm.A03.AMZ("RtcAudioHandler", "Resource name for tone could not be found.", C18N.A1Z());
        }
        return lastPathSegment;
    }

    private final void A01() throws IllegalArgumentException {
        int threadPriority;
        InterfaceC22218Ahv interfaceC22218Ahv = this.A03;
        interfaceC22218Ahv.AMZ("RtcAudioHandler", "Preparing Media Player for tone", new Object[0]);
        A05(false, true);
        C176438Lq c176438Lq = this.A04;
        C176418Lo c176418Lo = this.A05;
        if (c176418Lo.A02 == null && c176418Lo.A01 == null) {
            c176418Lo.A06.AMZ("RtcAudioFocusHandler", "requesting audio focus for tones", new Object[0]);
            SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
            C5v9 c5v9 = new C5v9();
            AudioAttributes.Builder builder = c5v9.A00;
            builder.setUsage(2);
            builder.setContentType(1);
            AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
            AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
            audioAttributesCompat.A00 = audioAttributesImplApi26A00;
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = c176418Lo.A03;
            C125345vD c125345vD = new C125345vD(2);
            c125345vD.A01(onAudioFocusChangeListener);
            c125345vD.A03 = audioAttributesCompat;
            C125335vC c125335vCA00 = c125345vD.A00();
            C176418Lo.A00(c125335vCA00, c176418Lo);
            c176418Lo.A01 = c125335vCA00;
        } else {
            c176418Lo.A06.AMZ("RtcAudioFocusHandler", "ignoring request for audio focus for tones", new Object[0]);
        }
        interfaceC22218Ahv.AMZ("RtcAudioHandler", "request audio focus on the Main thread", new Object[0]);
        AbstractC201729hk abstractC201729hk = c176438Lq.A03;
        if (abstractC201729hk.A00()) {
            threadPriority = Process.getThreadPriority(Process.myTid());
            AbstractC13400bm.A00(-19, -297904334);
            Process.getThreadPriority(Process.myTid());
        } else {
            threadPriority = 0;
        }
        if (c176438Lq.A00 == null) {
            c176438Lq.A00 = new MediaPlayer();
        }
        if (abstractC201729hk.A00()) {
            AbstractC13400bm.A00(threadPriority, -1174083104);
        }
    }

    private final void A02(C185568o1 c185568o1) throws IllegalStateException, Resources.NotFoundException, IOException, SecurityException, IllegalArgumentException {
        int threadPriority;
        boolean zA1X;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        C176438Lq c176438Lq = this.A04;
        MediaPlayer mediaPlayer3 = c176438Lq.A00;
        if (mediaPlayer3 == null) {
            throw AnonymousClass001.A0O();
        }
        mediaPlayer3.setAudioStreamType(0);
        Function2 function2 = this.A0H;
        C24750yX.A0G(function2, 0);
        MediaPlayer mediaPlayer4 = c176438Lq.A00;
        if (mediaPlayer4 != null) {
            mediaPlayer4.setOnErrorListener(new A76(function2));
        }
        float fCun = this.A06.Cun(c185568o1);
        if (fCun != -1.0f && (mediaPlayer2 = c176438Lq.A00) != null) {
            mediaPlayer2.setVolume(fCun, fCun);
        }
        String strA00 = A00(c185568o1, this);
        if (strA00 != null) {
            try {
                this.A03.AMZ("RtcAudioHandler", "Setting up MediaPlayer for tone: %s at volume: %.2f", strA00, Float.valueOf(fCun));
            } catch (Exception e) {
                InterfaceC22218Ahv interfaceC22218Ahv = this.A03;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Error setting up media player, exception: ");
                sbA0k.append(e);
                sbA0k.append(", stack: ");
                interfaceC22218Ahv.AS7("RtcAudioHandler", AnonymousClass001.A0e(AbstractC22810u3.A00(e), sbA0k), e, new Object[0]);
                if (strA00 != null) {
                    interfaceC22218Ahv.AMa(e, strA00);
                }
                A0A(e.toString());
                return;
            }
        }
        this.A00 = c185568o1;
        Function0 function0 = this.A09;
        C191228zL c191228zL = new C191228zL(this, 42);
        C24750yX.A0G(function0, 1);
        AbstractC201729hk abstractC201729hk = c176438Lq.A03;
        if (abstractC201729hk.A00()) {
            threadPriority = Process.getThreadPriority(Process.myTid());
            AbstractC13400bm.A00(-19, -909680342);
            Process.getThreadPriority(Process.myTid());
        } else {
            threadPriority = 0;
        }
        if (abstractC201729hk instanceof C174238Bq) {
            C1BN.A0A();
            zA1X = C18N.A1X(C1CO.A08(), 36324698791106369L);
        } else {
            zA1X = false;
        }
        if (zA1X) {
            try {
                MediaPlayer mediaPlayer5 = c176438Lq.A00;
                if (mediaPlayer5 != null && mediaPlayer5.isPlaying() && (mediaPlayer = c176438Lq.A00) != null) {
                    mediaPlayer.stop();
                }
                MediaPlayer mediaPlayer6 = c176438Lq.A00;
                if (mediaPlayer6 != null) {
                    mediaPlayer6.reset();
                }
            } catch (IllegalStateException e2) {
                c176438Lq.A04.AS7("RingtoneMediaPlayer", "Error finishing media player setup", e2, new Object[0]);
            }
        }
        Uri uri = c185568o1.A01;
        if (uri != null) {
            MediaPlayer mediaPlayer7 = c176438Lq.A00;
            if (mediaPlayer7 != null) {
                mediaPlayer7.setDataSource(c176438Lq.A02, uri);
            }
        } else {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = c176438Lq.A02.getResources().openRawResourceFd(c185568o1.A00);
            MediaPlayer mediaPlayer8 = c176438Lq.A00;
            if (mediaPlayer8 != null) {
                mediaPlayer8.setDataSource(assetFileDescriptorOpenRawResourceFd);
            }
            assetFileDescriptorOpenRawResourceFd.close();
        }
        MediaPlayer mediaPlayer9 = c176438Lq.A00;
        if (mediaPlayer9 != null) {
            mediaPlayer9.setOnPreparedListener(new A77(function0));
        }
        try {
            c176438Lq.A04.AMZ("RingtoneMediaPlayer", "Preparing MediaPlayer", new Object[0]);
            MediaPlayer mediaPlayer10 = c176438Lq.A00;
            if (mediaPlayer10 != null) {
                mediaPlayer10.prepareAsync();
            }
        } catch (IOException e3) {
            c176438Lq.A04.AS7("RingtoneMediaPlayer", "Error finishing media player setup", e3, new Object[0]);
            c191228zL.invoke();
            QuickPerformanceLogger quickPerformanceLogger = C8Qp.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerEnd(805185511, (short) 87);
            }
            C8Qp.A00 = null;
        }
        if (abstractC201729hk.A00()) {
            AbstractC13400bm.A00(threadPriority, -1023970930);
        }
    }

    private final void A03(C185568o1 c185568o1, Function0 function0) throws IllegalStateException, Resources.NotFoundException, IOException, SecurityException, IllegalArgumentException {
        this.A03.AMZ("RtcAudioHandler", "Start Tone on Main Thread", new Object[0]);
        A01();
        C176438Lq c176438Lq = this.A04;
        if (c176438Lq.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(function0, 0);
        MediaPlayer mediaPlayer = c176438Lq.A00;
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(new A75(function0));
        }
        A02(c185568o1);
    }

    public static final void A04(C176398Lm c176398Lm) {
        String resourceName;
        C185568o1 c185568o1 = c176398Lm.A00;
        if (c185568o1 != null) {
            C176438Lq c176438Lq = c176398Lm.A04;
            MediaPlayer mediaPlayer = c176438Lq.A00;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                c176438Lq.A04.AMZ("RingtoneMediaPlayer", "MediaPlayer starting", new Object[0]);
                Context context = c176438Lq.A02;
                Uri uri = c185568o1.A01;
                if (uri == null || (resourceName = uri.toString()) == null) {
                    try {
                        resourceName = context.getResources().getResourceName(c185568o1.A00);
                        C24750yX.A0F(resourceName);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "Unknown";
                    }
                }
                QuickPerformanceLogger quickPerformanceLogger = C8Qp.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerAnnotate(805185511, "LastToneName", resourceName);
                }
                QuickPerformanceLogger quickPerformanceLogger2 = C8Qp.A00;
                if (quickPerformanceLogger2 != null) {
                    quickPerformanceLogger2.markerAnnotate(805185511, "PlayerName", "MediaPlayer");
                }
                MediaPlayer mediaPlayer2 = c176438Lq.A00;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.start();
                }
                QuickPerformanceLogger quickPerformanceLogger3 = C8Qp.A00;
                if (quickPerformanceLogger3 != null) {
                    quickPerformanceLogger3.markerEnd(805185511, (short) 2);
                }
                C8Qp.A00 = null;
            }
        }
    }

    private final void A05(boolean z, boolean z2) throws IllegalArgumentException {
        int threadPriority;
        int threadPriority2;
        Runnable runnable = this.A01;
        if (runnable != null) {
            this.A02.removeCallbacks(runnable);
            this.A01 = null;
        }
        this.A03.AMZ("RtcAudioHandler", "MediaPlayer stopping", new Object[0]);
        C176418Lo c176418Lo = this.A05;
        c176418Lo.A02();
        if (!z2) {
            C176438Lq c176438Lq = this.A04;
            AbstractC201729hk abstractC201729hk = c176438Lq.A03;
            if (abstractC201729hk.A00()) {
                threadPriority2 = Process.getThreadPriority(Process.myTid());
                AbstractC13400bm.A00(-19, 692001299);
                Process.getThreadPriority(Process.myTid());
            } else {
                threadPriority2 = 0;
            }
            MediaPlayer mediaPlayer = c176438Lq.A00;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            c176438Lq.A00 = null;
            if (abstractC201729hk.A00()) {
                AbstractC13400bm.A00(threadPriority2, -226305008);
            }
        }
        C176438Lq c176438Lq2 = this.A04;
        AbstractC201729hk abstractC201729hk2 = c176438Lq2.A03;
        if (abstractC201729hk2.A00()) {
            threadPriority = Process.getThreadPriority(Process.myTid());
            AbstractC13400bm.A00(-19, -1182110237);
            Process.getThreadPriority(Process.myTid());
        } else {
            threadPriority = 0;
        }
        MediaPlayer mediaPlayer2 = c176438Lq2.A00;
        if (mediaPlayer2 != null) {
            mediaPlayer2.reset();
        }
        if (abstractC201729hk2.A00()) {
            AbstractC13400bm.A00(threadPriority, 1265025263);
        }
        C125335vC c125335vC = c176418Lo.A00;
        if (c125335vC != null) {
            c176418Lo.A06.AMZ("RtcAudioFocusHandler", "releasing audio focus for ringtone", new Object[0]);
            c176418Lo.A04.A00(c125335vC);
        }
        c176418Lo.A00 = null;
        InterfaceC880948m interfaceC880948m = c176438Lq2.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.BUu(new C187868si(c176438Lq2, 10));
        }
        if (z) {
            this.A08.clear();
            if (z2) {
                c176438Lq2.A00 = null;
            }
        }
    }

    public final synchronized void A06() {
        C176418Lo c176418Lo = this.A05;
        c176418Lo.A02();
        c176418Lo.A01();
        Runnable runnable = this.A01;
        if (runnable != null) {
            this.A02.removeCallbacks(runnable);
            this.A01 = null;
        }
    }

    public final synchronized void A07() {
        A0A("");
    }

    public final synchronized void A08(C185568o1 c185568o1, Function0 function0) {
        C24750yX.A0I(c185568o1, function0);
        if (c185568o1.A05) {
            throw AnonymousClass001.A0L("Only supports non-looping tones");
        }
        String strA00 = A00(c185568o1, this);
        if (strA00 != null) {
            this.A03.AMZ("RtcAudioHandler", "Request play %s RtcTone with callback", strA00);
        }
        if (!AbstractC165637oT.A1V()) {
            throw AnonymousClass001.A0P("Must be ran on the UI thread!");
        }
        A03(c185568o1, function0);
    }

    public final synchronized void A09(C185568o1 c185568o1, boolean z) {
        C24750yX.A0G(c185568o1, 0);
        String strA00 = A00(c185568o1, this);
        if (strA00 != null) {
            this.A03.AMZ("RtcAudioHandler", "Request play %s RtcTone", strA00);
        }
        if (!AbstractC165637oT.A1V()) {
            throw AnonymousClass001.A0P("Must be ran on the UI thread!");
        }
        if (z) {
            this.A08.clear();
        }
        if (c185568o1.A05) {
            this.A03.AMZ("RtcAudioHandler", "Start Tone Looping on Main Thread", new Object[0]);
            A01();
            C176438Lq c176438Lq = this.A04;
            MediaPlayer mediaPlayer = c176438Lq.A00;
            if (mediaPlayer == null) {
                throw AnonymousClass001.A0O();
            }
            mediaPlayer.setLooping(true);
            Function0 function0 = this.A09;
            C24750yX.A0G(function0, 0);
            MediaPlayer mediaPlayer2 = c176438Lq.A00;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setOnCompletionListener(new A75(function0));
            }
            A02(c185568o1);
        } else {
            A03(c185568o1, this.A0G);
        }
    }

    public final synchronized void A0A(String str) {
        C24750yX.A0G(str, 0);
        this.A03.AMZ("RtcAudioHandler", AbstractC10760Rg.A0Z("Calling Stop on the Main thread, reason: ", str), new Object[0]);
        A05(true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00e4 A[Catch: all -> 0x0181, TryCatch #0 {, blocks: (B:70:0x0003, B:72:0x001c, B:80:0x0049, B:82:0x0063, B:84:0x0072, B:86:0x008d, B:88:0x0093, B:90:0x00a9, B:91:0x00b5, B:93:0x00bb, B:96:0x00c8, B:98:0x00ce, B:103:0x00d9, B:105:0x00e4, B:107:0x00f3, B:109:0x0100, B:111:0x0104, B:112:0x010c, B:118:0x0131, B:120:0x0139, B:122:0x013d, B:124:0x0175, B:123:0x015e, B:113:0x0117, B:115:0x011b, B:116:0x0123, B:75:0x0026), top: B:130:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00f3 A[Catch: all -> 0x0181, TryCatch #0 {, blocks: (B:70:0x0003, B:72:0x001c, B:80:0x0049, B:82:0x0063, B:84:0x0072, B:86:0x008d, B:88:0x0093, B:90:0x00a9, B:91:0x00b5, B:93:0x00bb, B:96:0x00c8, B:98:0x00ce, B:103:0x00d9, B:105:0x00e4, B:107:0x00f3, B:109:0x0100, B:111:0x0104, B:112:0x010c, B:118:0x0131, B:120:0x0139, B:122:0x013d, B:124:0x0175, B:123:0x015e, B:113:0x0117, B:115:0x011b, B:116:0x0123, B:75:0x0026), top: B:130:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x011b A[Catch: all -> 0x0181, TryCatch #0 {, blocks: (B:70:0x0003, B:72:0x001c, B:80:0x0049, B:82:0x0063, B:84:0x0072, B:86:0x008d, B:88:0x0093, B:90:0x00a9, B:91:0x00b5, B:93:0x00bb, B:96:0x00c8, B:98:0x00ce, B:103:0x00d9, B:105:0x00e4, B:107:0x00f3, B:109:0x0100, B:111:0x0104, B:112:0x010c, B:118:0x0131, B:120:0x0139, B:122:0x013d, B:124:0x0175, B:123:0x015e, B:113:0x0117, B:115:0x011b, B:116:0x0123, B:75:0x0026), top: B:130:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0131 A[Catch: all -> 0x0181, TryCatch #0 {, blocks: (B:70:0x0003, B:72:0x001c, B:80:0x0049, B:82:0x0063, B:84:0x0072, B:86:0x008d, B:88:0x0093, B:90:0x00a9, B:91:0x00b5, B:93:0x00bb, B:96:0x00c8, B:98:0x00ce, B:103:0x00d9, B:105:0x00e4, B:107:0x00f3, B:109:0x0100, B:111:0x0104, B:112:0x010c, B:118:0x0131, B:120:0x0139, B:122:0x013d, B:124:0x0175, B:123:0x015e, B:113:0x0117, B:115:0x011b, B:116:0x0123, B:75:0x0026), top: B:130:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A0B(String str, String str2, boolean z) {
        QuickPerformanceLogger quickPerformanceLogger;
        C185568o1 c185568o1;
        String path;
        C176378Lk c176378Lk = (C176378Lk) this.A06;
        if (c176378Lk.Cun(((C8o0) c176378Lk.A04.A00.get()).A06) != 0.0f) {
            C176378Lk c176378Lk2 = this.A0E;
            Context context = this.A0A;
            String strBGH = str2 == null ? null : C273418w.A0B(c176378Lk2.A02).BGH(C18O.A0K(AbstractC103204s7.A04.A06(str2), ECE.A00(96)));
            boolean z2 = strBGH != null;
            C0M4 c0m4 = c176378Lk2.A03.A00;
            c0m4.get();
            FbUserSession fbUserSession = c176378Lk2.A01;
            String strValueOf = String.valueOf(z2);
            boolean zEquals = str.equals("missing_call_id");
            if (!zEquals) {
                ((C191158zE) C1C7.A02(null, fbUserSession, 67478)).A05(str, 32, strValueOf);
            }
            if (strBGH == null) {
                Resources resources = c176378Lk2.A00.getResources();
                C24750yX.A0C(resources);
                C0M4 c0m42 = c176378Lk2.A02.A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m42.get();
                C28051Cd c28051Cd = AbstractC103204s7.A0F;
                String strBGH2 = fbSharedPreferences.BGH(c28051Cd);
                if (strBGH2 != null && strBGH2.length() != 0) {
                    C0M4 c0m43 = c176378Lk2.A04.A00;
                    Uri uri = ((C8o0) c0m43.get()).A06.A01;
                    C8o0 c8o0 = (C8o0) c0m43.get();
                    if (uri == null) {
                        path = AbstractC185588o4.A00(resources, c8o0.A06.A00).toString();
                    } else {
                        Uri uri2 = c8o0.A06.A01;
                        path = uri2 != null ? uri2.getPath() : null;
                    }
                    if (!strBGH2.equals(path) && (strBGH = ((FbSharedPreferences) c0m42.get()).BGH(c28051Cd)) != null) {
                    }
                }
                c0m4.get();
                String strValueOf2 = String.valueOf(z);
                if (!zEquals) {
                    ((C191158zE) C1C7.A02(null, fbUserSession, 67478)).A05(str, 33, strValueOf2);
                }
                if (strBGH != null) {
                    Uri uriA04 = C0C4.A04(strBGH);
                    C24750yX.A0C(uriA04);
                    if (AbstractC78843lT.A00(context, uriA04) != null) {
                        QuickPerformanceLogger quickPerformanceLogger2 = C8Qp.A00;
                        if (quickPerformanceLogger2 != null) {
                            quickPerformanceLogger2.markerAnnotate(805185511, "isCustomTone", true);
                        }
                        c185568o1 = new C185568o1(uriA04, 1.0f, 1.0f, 1.0f, true);
                    }
                    if (!z) {
                        C176418Lo c176418Lo = this.A05;
                        if (c176418Lo.A02 == null && c176418Lo.A01 == null) {
                            c176418Lo.A06.AMZ("RtcAudioFocusHandler", "requesting audio focus for ringtone", new Object[0]);
                            AudioAttributesCompat audioAttributesCompat = A0J;
                            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = c176418Lo.A03;
                            C125345vD c125345vD = new C125345vD(2);
                            c125345vD.A01(onAudioFocusChangeListener);
                            c125345vD.A03 = audioAttributesCompat;
                            C125335vC c125335vCA00 = c125345vD.A00();
                            C176418Lo.A00(c125335vCA00, c176418Lo);
                            c176418Lo.A00 = c125335vCA00;
                        } else {
                            c176418Lo.A06.AMZ("RtcAudioFocusHandler", "ignoring request for audio focus for ringtone", new Object[0]);
                        }
                    }
                    C176438Lq c176438Lq = this.A04;
                    c176438Lq.A01 = AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C186478q6(c176438Lq, c185568o1, null, 11), c176438Lq.A06);
                }
                quickPerformanceLogger = C8Qp.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerAnnotate(805185511, "isCustomTone", false);
                }
                c185568o1 = ((C8o0) c176378Lk2.A04.A00.get()).A06;
                if (!z) {
                }
                C176438Lq c176438Lq2 = this.A04;
                c176438Lq2.A01 = AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C186478q6(c176438Lq2, c185568o1, null, 11), c176438Lq2.A06);
            }
            boolean z3 = z2 ? false : true;
            c0m4.get();
            String strValueOf22 = String.valueOf(z3);
            if (!zEquals) {
            }
            if (strBGH != null) {
            }
            quickPerformanceLogger = C8Qp.A00;
            if (quickPerformanceLogger != null) {
            }
            c185568o1 = ((C8o0) c176378Lk2.A04.A00.get()).A06;
            if (!z) {
            }
            C176438Lq c176438Lq22 = this.A04;
            c176438Lq22.A01 = AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C186478q6(c176438Lq22, c185568o1, null, 11), c176438Lq22.A06);
        }
    }

    public final synchronized void A0C(C185568o1... c185568o1Arr) {
        int length = ((C185568o1[]) Arrays.copyOf(c185568o1Arr, 2)).length - 1;
        for (int i = 0; i < length; i++) {
            Object[] objArr = new Object[0];
            if (!(!r5[i].A05)) {
                throw C18O.A0T("Looping tones cannot be played sequentially except as the last tone", objArr);
            }
        }
        this.A08.add(c185568o1Arr[1]);
        A09(c185568o1Arr[0], false);
    }

    public final synchronized boolean A0D(C185568o1 c185568o1) {
        return c185568o1.equals(this.A00);
    }
}
