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

/* loaded from: classes10.dex */
public final class RHD implements InterfaceC55890Rrr {
    public int A00;
    public Looper A01;
    public RKP A02;
    public QQp A03;
    public HandlerC51360Org A04;
    public HandlerC51355OrZ A05;
    public C53544QNj A06;
    public C53413QGe A07;
    public C52134Pci A08;
    public C52496PoO A09;
    public C52497PoP A0A;
    public InterfaceC56010RuE A0B;
    public C52618PqP A0C;
    public Rl1 A0D;
    public HashMap A0E;
    public List A0F;
    public UUID A0G;
    public boolean A0H;
    public boolean A0I;
    public byte[] A0J;
    public byte[] A0K;
    public int A0L;
    public HandlerThread A0M;
    public QIP A0N;

    public static void A00(RHD rhd) {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = rhd.A01;
        if (threadCurrentThread != looper.getThread()) {
            AbstractC116545dq.A06("DefaultDrmSession", AbstractC10760Rg.A0x("DefaultDrmSession accessed on the wrong thread.\nCurrent thread: ", threadCurrentThread.getName(), "\nExpected thread: ", looper.getThread().getName()), AbstractC50863Ofy.A0g());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(RHD rhd, Throwable th, int i) {
        int iA02;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            iA02 = Util.A02(Util.A04(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else if (th instanceof MediaDrmResetException) {
            iA02 = 6006;
        } else if ((th instanceof NotProvisionedException) || QTj.A00(th)) {
            iA02 = 6002;
        } else if (th instanceof DeniedByServerException) {
            iA02 = 6007;
        } else if (th instanceof Pk6) {
            iA02 = 6001;
        } else if (th instanceof Pk0) {
            iA02 = 6003;
        } else if (th instanceof C52301PkF) {
            iA02 = 6008;
        } else if (i != 1) {
            if (i == 2) {
                iA02 = 6004;
            }
        }
        C52134Pci c52134Pci = new C52134Pci(th);
        c52134Pci.errorCode = iA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rhd.A08 = c52134Pci;
        AbstractC116545dq.A05("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            Iterator it = rhd.A02.A01().iterator();
            while (it.hasNext()) {
                ((QRm) it.next()).A04((Exception) th);
            }
        } else {
            if (!(th instanceof Error)) {
                throw AbstractC50863Ofy.A0h("Unexpected Throwable subclass", th);
            }
            if (!QTj.A01(th) && !QTj.A00(th)) {
                throw th;
            }
        }
        if (rhd.A00 != 4) {
            rhd.A00 = 1;
        }
    }

    public static void A02(RHD rhd, boolean z) {
        Pair pairA0W;
        Map mapCkO;
        String strA0c;
        String strA0c2;
        if (rhd.A0H) {
            return;
        }
        byte[] bArr = rhd.A0K;
        byte[] bArr2 = rhd.A0J;
        if (bArr2 == null) {
            rhd.A03(bArr, 1, z);
            return;
        }
        if (rhd.A00 != 4) {
            try {
                rhd.A0B.CsV(bArr, bArr2);
            } catch (Exception | NoSuchMethodError e) {
                A01(rhd, e, 1);
                return;
            }
        }
        if (AbstractC51151Ol2.A04.equals(rhd.A0G)) {
            A00(rhd);
            byte[] bArr3 = rhd.A0K;
            if (bArr3 == null || (mapCkO = rhd.A0B.CkO(bArr3)) == null) {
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
                rhd.A03(bArr, 2, z);
                return;
            } else if (jMin <= 0) {
                A01(rhd, new C52301PkF(), 2);
                return;
            }
        }
        rhd.A00 = 4;
        Iterator it = rhd.A02.A01().iterator();
        while (it.hasNext()) {
            ((QRm) it.next()).A01();
        }
    }

    private void A03(byte[] bArr, int i, boolean z) {
        try {
            C52496PoO c52496PoOAv7 = this.A0B.Av7(this.A0E, this.A0F, bArr, i);
            this.A09 = c52496PoOAv7;
            HandlerC51360Org handlerC51360Org = this.A04;
            AbstractC116205dI.A01(c52496PoOAv7);
            handlerC51360Org.A01(2, c52496PoOAv7, z);
        } catch (Exception | NoSuchMethodError e) {
            if ((e instanceof NotProvisionedException) || QTj.A00(e)) {
                this.A06.A00(this);
            } else {
                A01(this, e, 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(RHD rhd) {
        boolean z;
        int i = rhd.A00;
        if (i != 3) {
            z = i == 4;
        }
        if (z) {
            return true;
        }
        try {
            InterfaceC56010RuE interfaceC56010RuE = rhd.A0B;
            byte[] bArrCg1 = interfaceC56010RuE.Cg1();
            rhd.A0K = bArrCg1;
            interfaceC56010RuE.D37(rhd.A03, bArrCg1);
            rhd.A0N = interfaceC56010RuE.AJv(rhd.A0K);
            rhd.A00 = 3;
            Iterator it = rhd.A02.A01().iterator();
            while (it.hasNext()) {
                ((QRm) it.next()).A03(3);
            }
            AbstractC116205dI.A01(rhd.A0K);
            return true;
        } catch (NotProvisionedException unused) {
            rhd.A06.A00(rhd);
            return false;
        } catch (Exception | NoSuchMethodError e) {
            if (QTj.A00(e)) {
                rhd.A06.A00(rhd);
                return false;
            }
            A01(rhd, e, 1);
            return false;
        }
    }

    public void A05(QRm qRm) {
        int i;
        A00(this);
        int i2 = this.A0L;
        if (i2 < 0) {
            AbstractC116545dq.A03("DefaultDrmSession", AbstractC10760Rg.A0V("Session reference count less than zero: ", i2));
            this.A0L = 0;
        }
        if (qRm != null) {
            this.A02.A02(qRm);
        }
        int i3 = this.A0L + 1;
        this.A0L = i3;
        if (i3 == 1) {
            AbstractC116205dI.A06(this.A00 == 2);
            HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("ExoPlayer:DrmRequestHandler");
            this.A0M = handlerThreadA0V;
            handlerThreadA0V.start();
            this.A04 = new HandlerC51360Org(this.A0M.getLooper(), this);
            if (A04(this)) {
                A02(this, true);
            }
        } else if (qRm != null && (((i = this.A00) == 3 || i == 4) && this.A02.A00(qRm) == 1)) {
            qRm.A03(this.A00);
        }
        RHH rhh = this.A07.A00;
        rhh.A0E.remove(this);
        Handler handler = rhh.A02;
        AbstractC116205dI.A01(handler);
        handler.removeCallbacksAndMessages(this);
    }

    @Override // p000X.InterfaceC55890Rrr
    public final int BFJ() {
        A00(this);
        return this.A00;
    }

    @Override // p000X.InterfaceC55890Rrr
    public boolean ChM() {
        A00(this);
        return this.A0I;
    }

    @Override // p000X.InterfaceC55890Rrr
    public void Cmk(QRm qRm) {
        A00(this);
        int i = this.A0L;
        if (i <= 0) {
            AbstractC116545dq.A03("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.A0L = i2;
        if (i2 == 0) {
            this.A00 = 0;
            this.A05.removeCallbacksAndMessages(null);
            HandlerC51360Org handlerC51360Org = this.A04;
            synchronized (handlerC51360Org) {
                handlerC51360Org.removeCallbacksAndMessages(null);
                handlerC51360Org.A00 = true;
            }
            this.A04 = null;
            this.A0M.quit();
            this.A0M = null;
            this.A0N = null;
            this.A08 = null;
            this.A09 = null;
            this.A0A = null;
            byte[] bArr = this.A0K;
            if (bArr != null) {
                this.A0B.AGe(bArr);
                this.A0K = null;
            }
        }
        if (qRm != null) {
            RKP rkp = this.A02;
            rkp.A03(qRm);
            if (rkp.A00(qRm) == 0) {
                qRm.A02();
            }
        }
        C53413QGe c53413QGe = this.A07;
        int i3 = this.A0L;
        if (i3 == 1) {
            RHH rhh = c53413QGe.A00;
            if (rhh.A00 > 0) {
                long j = rhh.A01;
                rhh.A0E.add(this);
                Handler handler = rhh.A02;
                AbstractC116205dI.A01(handler);
                handler.postAtTime(new Runnable() { // from class: X.ROq
                    public static final String __redex_internal_original_name = "DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A00.Cmk(null);
                    }
                }, this, SystemClock.uptimeMillis() + j);
            }
        } else if (i3 == 0) {
            RHH rhh2 = c53413QGe.A00;
            rhh2.A0D.remove(this);
            if (rhh2.A05 == this) {
                rhh2.A05 = null;
            }
            if (rhh2.A04 == this) {
                rhh2.A04 = null;
            }
            C53544QNj c53544QNj = rhh2.A06;
            Set set = c53544QNj.A01;
            set.remove(this);
            if (c53544QNj.A00 == this) {
                c53544QNj.A00 = null;
                if (!set.isEmpty()) {
                    RHD rhd = (RHD) set.iterator().next();
                    c53544QNj.A00 = rhd;
                    C52497PoP c52497PoPB87 = rhd.A0B.B87();
                    rhd.A0A = c52497PoPB87;
                    HandlerC51360Org handlerC51360Org2 = rhd.A04;
                    AbstractC116205dI.A01(c52497PoPB87);
                    handlerC51360Org2.A01(1, c52497PoPB87, true);
                }
            }
            Handler handler2 = rhh2.A02;
            AbstractC116205dI.A01(handler2);
            handler2.removeCallbacksAndMessages(this);
            rhh2.A0E.remove(this);
        }
        RHH.A04(c53413QGe.A00);
    }
}
