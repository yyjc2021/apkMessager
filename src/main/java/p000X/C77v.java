package p000X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.audio.event.RecordingTimeOut;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.77v */
/* loaded from: classes4.dex */
public final class C77v implements InterfaceC55960RtG {
    public long A00;
    public MediaResource A01;
    public Long A02;
    public String A03;
    public C130836Dn A04;
    public final InterfaceC164877mu A06;
    public final C139016fC A07;
    public final C148256vi A08;
    public final WeakReference A09;
    public final boolean A0D;
    public final int A0E;
    public final FbUserSession A0F;
    public final C113775Vj A0G;
    public final InterfaceC22258Aie A0H;
    public final String A0J;
    public final boolean A0K;
    public final Handler A05 = new Handler(Looper.getMainLooper());
    public final ArrayList A0A = new ArrayList();
    public final AtomicBoolean A0B = new AtomicBoolean();
    public final AtomicBoolean A0C = new AtomicBoolean();
    public final Runnable A0I = new Runnable() { // from class: X.77w
        public static final String __redex_internal_original_name = "AudioPluginSpec$Delegate$updateWaveformRunnable$1";

        @Override // java.lang.Runnable
        public void run() {
            long jLongValue;
            Long lValueOf;
            C137236bs c137236bs;
            InterfaceC22246AiQ interfaceC22246AiQ;
            C77v c77v = this.A00;
            if (c77v.A0B.get()) {
                double dA06 = c77v.A07.A06();
                InterfaceC164877mu interfaceC164877mu = c77v.A06;
                interfaceC164877mu.DJf(dA06);
                C148256vi c148256vi = c77v.A08;
                if (c148256vi != null && (interfaceC22246AiQ = c148256vi.A05) != null) {
                    interfaceC22246AiQ.CcP(dA06);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = c77v.A02;
                if (l != null && (lValueOf = Long.valueOf((jLongValue = (jCurrentTimeMillis - l.longValue()) + c77v.A00))) != null) {
                    if (jLongValue >= AbstractC148206vd.A00 && (c137236bs = (C137236bs) c77v.A09.get()) != null) {
                        AbstractC167517se.A02(c137236bs, RecordingTimeOut.A03);
                    }
                    interfaceC164877mu.DJW(lValueOf.longValue());
                }
                if (c77v.A0D) {
                    c77v.A0A.add(Double.valueOf(dA06));
                }
                c77v.A05.postDelayed(this, 50L);
            }
        }
    };

    public C77v(FbUserSession fbUserSession, C113775Vj c113775Vj, InterfaceC22258Aie interfaceC22258Aie, InterfaceC164877mu interfaceC164877mu, C139016fC c139016fC, C137236bs c137236bs, C148256vi c148256vi, String str, int i, boolean z, boolean z2) {
        this.A0F = fbUserSession;
        this.A0H = interfaceC22258Aie;
        this.A06 = interfaceC164877mu;
        this.A08 = c148256vi;
        this.A07 = c139016fC;
        this.A0G = c113775Vj;
        this.A0J = str;
        this.A0K = z;
        this.A0D = z2;
        this.A0E = i;
        this.A09 = new WeakReference(c137236bs);
    }

    private final void A00() {
        this.A0B.set(false);
        this.A02 = null;
        this.A05.removeCallbacks(this.A0I);
    }

    private final void A01() {
        C137236bs c137236bs;
        if (!this.A0K || (c137236bs = (C137236bs) this.A09.get()) == null) {
            return;
        }
        ((C186188pa) AbstractC272018e.A05(65538)).A00(c137236bs.A00).A05(-1);
    }

    @Override // p000X.InterfaceC55960RtG
    public void COO(Throwable th) {
        C24750yX.A0G(th, 0);
        A00();
        this.A06.AAb(C0RG.A0C);
        InterfaceC22258Aie interfaceC22258Aie = this.A0H;
        if (interfaceC22258Aie != null) {
            interfaceC22258Aie.Bgn(th);
        }
        A01();
    }

    @Override // p000X.InterfaceC55960RtG
    public void COS() {
        this.A0B.set(true);
        this.A06.AAb(C0RG.A01);
        this.A02 = AnonymousClass002.A06();
        this.A05.post(this.A0I);
    }

    @Override // p000X.InterfaceC55960RtG
    public void COT() {
        C137236bs c137236bs;
        String str = this.A03;
        if (str != null && (c137236bs = (C137236bs) this.A09.get()) != null) {
            C139046fF c139046fF = AbstractC148206vd.A04;
            C7Ls c7Ls = new C7Ls();
            c7Ls.A01(str.hashCode());
            AbstractC167517se.A02(c137236bs, new C1514872z(c7Ls));
        }
        MediaResource mediaResource = this.A01;
        if (mediaResource != null) {
            long j = mediaResource.A08;
            InterfaceC22258Aie interfaceC22258Aie = this.A0H;
            if (interfaceC22258Aie != null) {
                interfaceC22258Aie.Bgx(TimeUnit.MILLISECONDS.toSeconds(j));
            }
        }
        this.A0A.clear();
        this.A00 = 0L;
        A01();
        C137236bs c137236bs2 = (C137236bs) this.A09.get();
        if (c137236bs2 != null) {
            this.A06.AAb(C0RG.A0N);
            C130836Dn c130836Dn = this.A04;
            if (c130836Dn != null) {
                AbstractC167517se.A02(c137236bs2, AbstractC1519979g.A00(c130836Dn, this.A0J, null));
            }
        }
    }

    @Override // p000X.InterfaceC55960RtG
    public void COU() {
        C137236bs c137236bs;
        if (this.A0K && (c137236bs = (C137236bs) this.A09.get()) != null) {
            ((C186188pa) AbstractC272018e.A05(65538)).A00(c137236bs.A00).A02();
        }
        this.A0B.set(true);
        this.A06.AAb(C0RG.A00);
        this.A02 = AnonymousClass002.A06();
        this.A05.post(this.A0I);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00f6  */
    @Override // p000X.InterfaceC55960RtG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void COW(MediaResource mediaResource, long j) {
        WaveformData waveformData;
        C130836Dn c130836Dn;
        if (mediaResource == null) {
            this.A06.AAb(C0RG.A0N);
            this.A0A.clear();
            this.A00 = 0L;
            C148256vi c148256vi = this.A08;
            if (c148256vi != null && c148256vi.A01 != null) {
                c148256vi.A03();
            }
            InterfaceC22258Aie interfaceC22258Aie = this.A0H;
            if (interfaceC22258Aie != null) {
                interfaceC22258Aie.Bgk(TimeUnit.MILLISECONDS.toSeconds(j));
            }
            A01();
        } else {
            C137236bs c137236bs = (C137236bs) this.A09.get();
            if (c137236bs == null) {
                return;
            }
            AbstractC167517se.A02(c137236bs, AnonymousClass814.A00(C80L.A03));
            Comparator comparator = MediaResource.A1H;
            C5VS c5vs = new C5VS();
            c5vs.A08(mediaResource);
            if (this.A0D) {
                ArrayList arrayList = this.A0A;
                if (arrayList.isEmpty()) {
                    waveformData = null;
                } else {
                    ImmutableList.m410of();
                    waveformData = new WaveformData(AbstractC1520579m.A02(arrayList, false), (int) (AbstractC1520879p.A00 / 500));
                }
                c5vs.A0a = waveformData;
                this.A01 = new MediaResource(c5vs);
                String strA0j = this.A03;
                if (strA0j == null) {
                    C139046fF c139046fF = AbstractC148206vd.A04;
                    strA0j = AbstractC93744aC.A0j();
                }
                MediaResource mediaResource2 = this.A01;
                if (mediaResource2 != null) {
                    c130836Dn = new C130836Dn();
                    Uri uri = mediaResource2.A0G;
                    C24750yX.A0G(uri, 0);
                    c130836Dn.A01 = uri;
                    c130836Dn.A0A = strA0j;
                    c130836Dn.A00 = mediaResource2.A08;
                    c130836Dn.A02 = mediaResource2.A0a;
                    C139046fF c139046fF2 = AbstractC148206vd.A04;
                    c130836Dn.A03(String.valueOf(AbstractC09130Jc.A00()));
                    C113775Vj c113775Vj = this.A0G;
                    if (c113775Vj != null) {
                        c130836Dn.A09 = c113775Vj.A01(this.A0E);
                    }
                } else {
                    c130836Dn = null;
                }
                this.A04 = c130836Dn;
                C148256vi c148256vi2 = this.A08;
                if (c148256vi2 != null) {
                    FbUserSession fbUserSession = this.A0F;
                    C6BT c6bt = c130836Dn != null ? new C6BT(c130836Dn) : null;
                    C6BA c6ba = C6BA.A01;
                    C24750yX.A0D(c6ba);
                    c148256vi2.A04(fbUserSession, c6ba, c6bt, true);
                }
                if (this.A0C.get()) {
                    this.A06.AAb(C0RG.A0Y);
                }
                MediaResource mediaResource3 = this.A01;
                long j2 = mediaResource3 != null ? mediaResource3.A08 : 0L;
                this.A00 = j2;
                InterfaceC22258Aie interfaceC22258Aie2 = this.A0H;
                if (interfaceC22258Aie2 != null) {
                    interfaceC22258Aie2.Bgy(TimeUnit.MILLISECONDS.toSeconds(j2));
                }
            }
        }
        A00();
    }

    @Override // p000X.InterfaceC55960RtG
    public void COX() {
        this.A06.AAb(C0RG.A0C);
        A00();
    }
}
