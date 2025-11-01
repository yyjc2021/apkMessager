package p000X;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.util.Util;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.QzJ */
/* loaded from: classes10.dex */
public final class C54264QzJ implements InterfaceC55972RtY {
    public int A00;
    public Looper A01;
    public RKP A02;
    public C6M5 A03;
    public InterfaceC55513Rje A04;
    public InterfaceC55514Rjf A05;
    public HandlerC51352OrV A06;
    public C52356Plt A07;
    public C52428Pn9 A08;
    public InterfaceC56012RuI A09;
    public InterfaceC55516Rjh A0A;
    public InterfaceC55610RlX A0B;
    public HashMap A0C;
    public List A0D;
    public UUID A0E;
    public boolean A0F;
    public boolean A0G;
    public byte[] A0H;
    public byte[] A0I;
    public int A0J;
    public HandlerThread A0K;
    public InterfaceC55509Rja A0L;
    public HandlerC51357Orb A0M;
    public C155117Mh A0N;

    public static void A00(C54264QzJ c54264QzJ) {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = c54264QzJ.A01;
        if (threadCurrentThread != looper.getThread()) {
            AbstractC116545dq.A06("DefaultDrmSession", AbstractC10760Rg.A0x("DefaultDrmSession accessed on the wrong thread.\nCurrent thread: ", threadCurrentThread.getName(), "\nExpected thread: ", looper.getThread().getName()), AbstractC50863Ofy.A0g());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C54264QzJ c54264QzJ, Exception exc, int i) {
        int iA02;
        if (exc instanceof MediaDrm.MediaDrmStateException) {
            iA02 = Util.A02(Util.A04(((MediaDrm.MediaDrmStateException) exc).getDiagnosticInfo()));
        } else if (!(exc instanceof MediaDrmResetException)) {
            iA02 = 6002;
            if (!(exc instanceof NotProvisionedException)) {
                if (exc instanceof DeniedByServerException) {
                    iA02 = 6007;
                } else if (exc instanceof C52304PkI) {
                    iA02 = 6001;
                } else if (exc instanceof C52279Pjm) {
                    iA02 = 6003;
                } else if (exc instanceof C52296PkA) {
                    iA02 = 6008;
                } else if (i == 1) {
                    iA02 = 6006;
                } else if (i == 2) {
                    iA02 = 6004;
                }
            }
        }
        C155117Mh c155117Mh = new C155117Mh(exc);
        c155117Mh.errorCode = iA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54264QzJ.A0N = c155117Mh;
        AbstractC116545dq.A05("DefaultDrmSession", "DRM session error", exc);
        Iterator it = c54264QzJ.A02.A01().iterator();
        while (it.hasNext()) {
            ((C6N2) it.next()).A04(exc);
        }
        if (c54264QzJ.A00 != 4) {
            c54264QzJ.A00 = 1;
        }
    }

    public static void A02(C54264QzJ c54264QzJ, Exception exc, boolean z) {
        if (!(exc instanceof NotProvisionedException)) {
            A01(c54264QzJ, exc, AbstractC165627oS.A00(z ? 1 : 0));
            return;
        }
        C54262QzG c54262QzG = (C54262QzG) c54264QzJ.A04;
        c54262QzG.A01.add(c54264QzJ);
        if (c54262QzG.A00 == null) {
            c54262QzG.A00 = c54264QzJ;
            c54264QzJ.A06();
        }
    }

    public static void A03(C54264QzJ c54264QzJ, boolean z) {
        Pair pairA0W;
        Map mapCkO;
        String strA0c;
        String strA0c2;
        if (c54264QzJ.A0F) {
            return;
        }
        byte[] bArr = c54264QzJ.A0I;
        byte[] bArr2 = c54264QzJ.A0H;
        if (bArr2 == null) {
            c54264QzJ.A04(bArr, 1, z);
            return;
        }
        if (c54264QzJ.A00 != 4) {
            try {
                c54264QzJ.A09.CsV(bArr, bArr2);
            } catch (Exception e) {
                A01(c54264QzJ, e, 1);
                return;
            }
        }
        if (AbstractC51151Ol2.A04.equals(c54264QzJ.A0E)) {
            A00(c54264QzJ);
            byte[] bArr3 = c54264QzJ.A0I;
            if (bArr3 == null || (mapCkO = c54264QzJ.A09.CkO(bArr3)) == null) {
                pairA0W = null;
            } else {
                try {
                    strA0c2 = AnonymousClass001.A0c("LicenseDurationRemaining", mapCkO);
                } catch (NumberFormatException unused) {
                }
                long j = strA0c2 != null ? Long.parseLong(strA0c2) : -9223372036854775807L;
                Long lValueOf = Long.valueOf(j);
                try {
                    strA0c = AnonymousClass001.A0c("PlaybackDurationRemaining", mapCkO);
                } catch (NumberFormatException unused2) {
                }
                long j2 = strA0c != null ? Long.parseLong(strA0c) : -9223372036854775807L;
                pairA0W = AbstractC50864Ofz.A0W(lValueOf, j2);
            }
            AbstractC116205dI.A01(pairA0W);
            long jMin = Math.min(AnonymousClass001.A07(pairA0W.first), AnonymousClass001.A07(pairA0W.second));
            if (jMin <= 60) {
                AbstractC116545dq.A01(AbstractC10760Rg.A0W("Offline license has expired or will expire soon. Remaining seconds: ", jMin));
                c54264QzJ.A04(bArr, 2, z);
                return;
            } else if (jMin <= 0) {
                A01(c54264QzJ, new C52296PkA(), 2);
                return;
            }
        }
        c54264QzJ.A00 = 4;
        Iterator it = c54264QzJ.A02.A01().iterator();
        while (it.hasNext()) {
            ((C6N2) it.next()).A01();
        }
    }

    private void A04(byte[] bArr, int i, boolean z) {
        try {
            C52356Plt c52356PltAv6 = this.A09.Av6(this.A0C, this.A0D, bArr, i);
            this.A07 = c52356PltAv6;
            HandlerC51357Orb handlerC51357Orb = this.A0M;
            AbstractC116205dI.A01(c52356PltAv6);
            C6O1.A03.getAndIncrement();
            SystemClock.elapsedRealtime();
            C52515Poi c52515Poi = new C52515Poi();
            c52515Poi.A02 = z;
            c52515Poi.A01 = c52356PltAv6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC93734aB.A1I(handlerC51357Orb, c52515Poi, 1);
        } catch (Exception e) {
            A02(this, e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C54264QzJ c54264QzJ) {
        boolean z;
        int i = c54264QzJ.A00;
        if (i != 3) {
            z = i == 4;
        }
        if (z) {
            return true;
        }
        try {
            InterfaceC56012RuI interfaceC56012RuI = c54264QzJ.A09;
            byte[] bArrCg1 = interfaceC56012RuI.Cg1();
            c54264QzJ.A0I = bArrCg1;
            interfaceC56012RuI.D36(c54264QzJ.A03, bArrCg1);
            c54264QzJ.A0L = interfaceC56012RuI.AJu(c54264QzJ.A0I);
            c54264QzJ.A00 = 3;
            Iterator it = c54264QzJ.A02.A01().iterator();
            while (it.hasNext()) {
                ((C6N2) it.next()).A03(3);
            }
            AbstractC116205dI.A01(c54264QzJ.A0I);
            return true;
        } catch (NotProvisionedException unused) {
            C54262QzG c54262QzG = (C54262QzG) c54264QzJ.A04;
            c54262QzG.A01.add(c54264QzJ);
            if (c54262QzG.A00 != null) {
                return false;
            }
            c54262QzG.A00 = c54264QzJ;
            c54264QzJ.A06();
            return false;
        } catch (Exception e) {
            A01(c54264QzJ, e, 1);
            return false;
        }
    }

    private void A06() {
        C52428Pn9 c52428Pn9B86 = this.A09.B86();
        this.A08 = c52428Pn9B86;
        HandlerC51357Orb handlerC51357Orb = this.A0M;
        AbstractC116205dI.A01(c52428Pn9B86);
        C6O1.A03.getAndIncrement();
        SystemClock.elapsedRealtime();
        C52515Poi c52515Poi = new C52515Poi();
        c52515Poi.A02 = true;
        c52515Poi.A01 = c52428Pn9B86;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC93734aB.A1I(handlerC51357Orb, c52515Poi, 0);
    }

    @Override // p000X.InterfaceC55972RtY
    public void A3n(C6N2 c6n2) {
        int i;
        A00(this);
        int i2 = this.A0J;
        if (i2 < 0) {
            AbstractC116545dq.A03("DefaultDrmSession", AbstractC10760Rg.A0V("Session reference count less than zero: ", i2));
            this.A0J = 0;
        }
        if (c6n2 != null) {
            this.A02.A02(c6n2);
        }
        int i3 = this.A0J + 1;
        this.A0J = i3;
        if (i3 == 1) {
            AbstractC116205dI.A06(this.A00 == 2);
            HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("ExoPlayer:DrmRequestHandler");
            this.A0K = handlerThreadA0V;
            handlerThreadA0V.start();
            this.A0M = new HandlerC51357Orb(this.A0K.getLooper(), this);
            if (A05(this)) {
                A03(this, true);
            }
        } else if (c6n2 != null && (((i = this.A00) == 3 || i == 4) && this.A02.A00(c6n2) == 1)) {
            c6n2.A03(this.A00);
        }
        C54266QzL c54266QzL = ((QzH) this.A05).A00;
        c54266QzL.A0F.remove(this);
        Handler handler = c54266QzL.A02;
        AbstractC116205dI.A01(handler);
        handler.removeCallbacksAndMessages(this);
    }

    @Override // p000X.InterfaceC55972RtY
    public final InterfaceC55509Rja Ah4() {
        A00(this);
        return this.A0L;
    }

    @Override // p000X.InterfaceC55972RtY
    public final C155117Mh AmY() {
        A00(this);
        if (this.A00 == 1) {
            return this.A0N;
        }
        return null;
    }

    @Override // p000X.InterfaceC55972RtY
    public final UUID BBy() {
        A00(this);
        return this.A0E;
    }

    @Override // p000X.InterfaceC55972RtY
    public final int BFJ() {
        A00(this);
        return this.A00;
    }

    @Override // p000X.InterfaceC55972RtY
    public boolean ChM() {
        A00(this);
        return this.A0G;
    }

    @Override // p000X.InterfaceC55972RtY
    public void Cmj(C6N2 c6n2) {
        A00(this);
        int i = this.A0J;
        if (i <= 0) {
            AbstractC116545dq.A03("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.A0J = i2;
        if (i2 == 0) {
            this.A00 = 0;
            this.A06.removeCallbacksAndMessages(null);
            HandlerC51357Orb handlerC51357Orb = this.A0M;
            synchronized (handlerC51357Orb) {
                handlerC51357Orb.removeCallbacksAndMessages(null);
                handlerC51357Orb.A00 = true;
            }
            this.A0M = null;
            this.A0K.quit();
            this.A0K = null;
            this.A0L = null;
            this.A0N = null;
            this.A07 = null;
            this.A08 = null;
            byte[] bArr = this.A0I;
            if (bArr != null) {
                this.A09.AGe(bArr);
                this.A0I = null;
            }
        }
        if (c6n2 != null) {
            RKP rkp = this.A02;
            rkp.A03(c6n2);
            if (rkp.A00(c6n2) == 0) {
                c6n2.A02();
            }
        }
        InterfaceC55514Rjf interfaceC55514Rjf = this.A05;
        int i3 = this.A0J;
        QzH qzH = (QzH) interfaceC55514Rjf;
        if (i3 == 1) {
            C54266QzL c54266QzL = qzH.A00;
            if (c54266QzL.A00 > 0) {
                long j = c54266QzL.A01;
                c54266QzL.A0F.add(this);
                Handler handler = c54266QzL.A02;
                AbstractC116205dI.A01(handler);
                handler.postAtTime(new Runnable() { // from class: X.RLG
                    public static final String __redex_internal_original_name = "DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A00.Cmj(null);
                    }
                }, this, SystemClock.uptimeMillis() + j);
            }
        } else if (i3 == 0) {
            C54266QzL c54266QzL2 = qzH.A00;
            c54266QzL2.A0E.remove(this);
            if (c54266QzL2.A05 == this) {
                c54266QzL2.A05 = null;
            }
            if (c54266QzL2.A04 == this) {
                c54266QzL2.A04 = null;
            }
            C54262QzG c54262QzG = c54266QzL2.A06;
            Set set = c54262QzG.A01;
            set.remove(this);
            if (c54262QzG.A00 == this) {
                c54262QzG.A00 = null;
                if (!set.isEmpty()) {
                    C54264QzJ c54264QzJ = (C54264QzJ) set.iterator().next();
                    c54262QzG.A00 = c54264QzJ;
                    c54264QzJ.A06();
                }
            }
            Handler handler2 = c54266QzL2.A02;
            AbstractC116205dI.A01(handler2);
            handler2.removeCallbacksAndMessages(this);
            c54266QzL2.A0F.remove(this);
        }
        C54266QzL.A04(qzH.A00);
    }

    @Override // p000X.InterfaceC55972RtY
    public boolean Crk(String str) {
        A00(this);
        InterfaceC56012RuI interfaceC56012RuI = this.A09;
        byte[] bArr = this.A0I;
        AbstractC116205dI.A02(bArr);
        return interfaceC56012RuI.Crl(str, bArr);
    }
}
