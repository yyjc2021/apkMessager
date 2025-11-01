package p000X;

import android.media.MediaDrm;
import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.DrmInitData;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHH implements InterfaceC56091Rvg {
    public int A00;
    public long A01;
    public Handler A02;
    public Looper A03;
    public RHD A04;
    public RHD A05;
    public C53544QNj A06;
    public C53413QGe A07;
    public InterfaceC56010RuE A08;
    public C53279QAg A09;
    public C52618PqP A0A;
    public Rl1 A0B;
    public HashMap A0C;
    public List A0D;
    public Set A0E;
    public Set A0F;
    public UUID A0G;
    public boolean A0H;
    public boolean A0I;
    public byte[] A0J;
    public int[] A0K;
    public QQp A0L;
    public volatile HandlerC51356Ora A0M;

    private RHD A00(QRm qRm, List list, boolean z) {
        List listUnmodifiableList;
        AbstractC116205dI.A01(this.A08);
        boolean z2 = this.A0I | z;
        UUID uuid = this.A0G;
        InterfaceC56010RuE interfaceC56010RuE = this.A08;
        C53544QNj c53544QNj = this.A06;
        C53413QGe c53413QGe = this.A07;
        byte[] bArr = this.A0J;
        HashMap map = this.A0C;
        C52618PqP c52618PqP = this.A0A;
        Looper looper = this.A03;
        AbstractC116205dI.A01(looper);
        Rl1 rl1 = this.A0B;
        QQp qQp = this.A0L;
        AbstractC116205dI.A01(qQp);
        RHD rhd = new RHD();
        rhd.A0G = uuid;
        rhd.A06 = c53544QNj;
        rhd.A07 = c53413QGe;
        rhd.A0B = interfaceC56010RuE;
        rhd.A0I = z2;
        rhd.A0H = z;
        if (bArr != null) {
            rhd.A0J = bArr;
            listUnmodifiableList = null;
        } else {
            AbstractC116205dI.A01(list);
            listUnmodifiableList = Collections.unmodifiableList(list);
        }
        rhd.A0F = listUnmodifiableList;
        rhd.A0E = map;
        rhd.A0C = c52618PqP;
        rhd.A02 = new RKP();
        rhd.A0D = rl1;
        rhd.A03 = qQp;
        rhd.A00 = 2;
        rhd.A01 = looper;
        rhd.A05 = new HandlerC51355OrZ(looper, rhd);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rhd.A05(qRm);
        rhd.A05(null);
        return rhd;
    }

    private RHD A01(QRm qRm, List list, boolean z, boolean z2) {
        RHD rhdA00 = A00(qRm, list, z);
        if (A06(rhdA00) && !this.A0E.isEmpty()) {
            C4GG c4ggA0g = AbstractC50864Ofz.A0g(this.A0E);
            while (c4ggA0g.hasNext()) {
                ((InterfaceC55890Rrr) c4ggA0g.next()).Cmk(null);
            }
            rhdA00.Cmk(qRm);
            rhdA00.Cmk(null);
            rhdA00 = A00(qRm, list, z);
        }
        if (!A06(rhdA00) || !z2 || this.A0F.isEmpty()) {
            return rhdA00;
        }
        C4GG c4ggA0g2 = AbstractC50864Ofz.A0g(this.A0F);
        while (c4ggA0g2.hasNext()) {
            ((RHF) c4ggA0g2.next()).release();
        }
        if (!this.A0E.isEmpty()) {
            C4GG c4ggA0g3 = AbstractC50864Ofz.A0g(this.A0E);
            while (c4ggA0g3.hasNext()) {
                ((InterfaceC55890Rrr) c4ggA0g3.next()).Cmk(null);
            }
        }
        rhdA00.Cmk(qRm);
        rhdA00.Cmk(null);
        return A00(qRm, list, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x009f, code lost:
    
        if (r1 == null) goto L99;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC55890Rrr A02(Looper looper, C132756Mc c132756Mc, RHH rhh, QRm qRm, boolean z) {
        if (rhh.A0M == null) {
            rhh.A0M = new HandlerC51356Ora(looper, rhh);
        }
        DrmInitData drmInitData = c132756Mc.A0T;
        if (drmInitData == null) {
            int iA00 = AbstractC116985ea.A00(c132756Mc.A0b);
            InterfaceC56010RuE interfaceC56010RuE = rhh.A08;
            AbstractC116205dI.A01(interfaceC56010RuE);
            int iAh5 = interfaceC56010RuE.Ah5();
            if (iAh5 != 2 || !QIP.A02) {
                int[] iArr = rhh.A0K;
                int i = 0;
                while (true) {
                    if (i >= iArr.length) {
                        break;
                    }
                    if (iArr[i] != iA00) {
                        i++;
                    } else if (i != -1 && iAh5 != 1) {
                        RHD rhd = rhh.A05;
                        if (rhd == null) {
                            RHD rhdA01 = rhh.A01(null, ImmutableList.m410of(), true, z);
                            rhh.A0D.add(rhdA01);
                            rhh.A05 = rhdA01;
                        } else {
                            rhd.A05(null);
                        }
                        return rhh.A05;
                    }
                }
            }
            return null;
        }
        ArrayList arrayListA03 = null;
        if (rhh.A0J == null) {
            AbstractC116205dI.A01(drmInitData);
            UUID uuid = rhh.A0G;
            arrayListA03 = A03(drmInitData, uuid, false);
            if (arrayListA03.isEmpty()) {
                Pk0 pk0 = new Pk0(AnonymousClass001.A0Z(uuid, "Media does not support uuid: ", AnonymousClass001.A0k()));
                AbstractC116545dq.A05("DefaultDrmSessionMgr", "DRM error", pk0);
                if (qRm != null) {
                    qRm.A04(pk0);
                }
                C52134Pci c52134Pci = new C52134Pci(pk0);
                c52134Pci.errorCode = 6003;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                RHC rhc = new RHC();
                rhc.A00 = c52134Pci;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return rhc;
            }
        }
        boolean z2 = rhh.A0H;
        if (z2) {
            for (RHD rhd2 : rhh.A0D) {
                if (AbstractC57752iI.A00(rhd2.A0F, arrayListA03)) {
                    rhd2.A05(qRm);
                    return rhd2;
                }
            }
            RHD rhdA012 = rhh.A01(qRm, arrayListA03, false, z);
            if (!z2) {
                rhh.A04 = rhdA012;
            }
            rhh.A0D.add(rhdA012);
            return rhdA012;
        }
        rhd2 = rhh.A04;
    }

    public static ArrayList A03(DrmInitData drmInitData, UUID uuid, boolean z) {
        int i = drmInitData.A00;
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        for (int i2 = 0; i2 < i; i2++) {
            DrmInitData.SchemeData schemeData = drmInitData.A02[i2];
            if ((schemeData.A00(uuid) || (AbstractC51151Ol2.A00.equals(uuid) && schemeData.A00(AbstractC51151Ol2.A01))) && (schemeData.A03 != null || z)) {
                arrayListA0u.add(schemeData);
            }
        }
        return arrayListA0u;
    }

    public static void A04(RHH rhh) {
        if (rhh.A08 != null && rhh.A00 == 0 && rhh.A0D.isEmpty() && rhh.A0F.isEmpty()) {
            InterfaceC56010RuE interfaceC56010RuE = rhh.A08;
            AbstractC116205dI.A01(interfaceC56010RuE);
            interfaceC56010RuE.release();
            rhh.A08 = null;
        }
    }

    private void A05(boolean z) {
        if (z && this.A03 == null) {
            AbstractC116545dq.A06("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", AbstractC50863Ofy.A0g());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.A03;
        AbstractC116205dI.A01(looper);
        if (threadCurrentThread != looper.getThread()) {
            AbstractC116545dq.A06("DefaultDrmSessionMgr", AbstractC10760Rg.A0x("DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: ", threadCurrentThread.getName(), "\nExpected thread: ", this.A03.getThread().getName()), AbstractC50863Ofy.A0g());
        }
    }

    public static boolean A06(InterfaceC55890Rrr interfaceC55890Rrr) {
        if (interfaceC55890Rrr.BFJ() == 1) {
            RHD rhd = (RHD) interfaceC55890Rrr;
            RHD.A00(rhd);
            C52134Pci c52134Pci = rhd.A00 == 1 ? rhd.A08 : null;
            AbstractC116205dI.A01(c52134Pci);
            Throwable cause = c52134Pci.getCause();
            if ((cause instanceof ResourceBusyException) || QTj.A01(cause)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC56091Rvg
    public InterfaceC55890Rrr A3u(C132756Mc c132756Mc, QRm qRm) {
        A05(false);
        AbstractC116205dI.A06(this.A00 > 0);
        Looper looper = this.A03;
        AbstractC116205dI.A02(looper);
        return A02(looper, c132756Mc, this, qRm, true);
    }

    @Override // p000X.InterfaceC56091Rvg
    public int Ah6(C132756Mc c132756Mc) {
        A05(false);
        InterfaceC56010RuE interfaceC56010RuE = this.A08;
        AbstractC116205dI.A01(interfaceC56010RuE);
        int iAh5 = interfaceC56010RuE.Ah5();
        DrmInitData drmInitData = c132756Mc.A0T;
        if (drmInitData == null) {
            int iA00 = AbstractC116985ea.A00(c132756Mc.A0b);
            int[] iArr = this.A0K;
            int i = 0;
            while (true) {
                if (i >= iArr.length) {
                    break;
                }
                if (iArr[i] != iA00) {
                    i++;
                } else if (i != -1) {
                }
            }
            return 0;
        }
        if (this.A0J == null) {
            UUID uuid = this.A0G;
            if (A03(drmInitData, uuid, true).isEmpty()) {
                if (drmInitData.A00 == 1 && drmInitData.A02[0].A00(AbstractC51151Ol2.A01)) {
                    AbstractC116545dq.A04("DefaultDrmSessionMgr", AnonymousClass001.A0Z(uuid, "DrmInitData only contains common PSSH SchemeData. Assuming support for: ", AnonymousClass001.A0k()));
                }
                return 1;
            }
            String str = drmInitData.A01;
            if (str != null && !"cenc".equals(str) && !"cbcs".equals(str) && ("cbc1".equals(str) || "cens".equals(str))) {
                return 1;
            }
        }
        return iAh5;
    }

    @Override // p000X.InterfaceC56091Rvg
    public InterfaceC56072RvM CiB(final C132756Mc c132756Mc, QRm qRm) {
        AbstractC116205dI.A06(C18O.A1T(this.A00));
        AbstractC116205dI.A02(this.A03);
        final RHF rhf = new RHF(this, qRm);
        Handler handler = rhf.A03.A02;
        AbstractC116205dI.A01(handler);
        handler.post(new Runnable() { // from class: X.RSS
            public static final String __redex_internal_original_name = "DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                RHF rhf2 = rhf;
                C132756Mc c132756Mc2 = c132756Mc;
                RHH rhh = rhf2.A03;
                if (rhh.A00 == 0 || rhf2.A01) {
                    return;
                }
                Looper looper = rhh.A03;
                AbstractC116205dI.A01(looper);
                rhf2.A00 = RHH.A02(looper, c132756Mc2, rhh, rhf2.A02, false);
                rhh.A0F.add(rhf2);
            }
        });
        return rhf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC56091Rvg
    public final void CiR() throws Pk6 {
        int i;
        Pk6 pk6;
        RHJ rhj;
        A05(true);
        int i2 = this.A00;
        this.A00 = i2 + 1;
        if (i2 != 0) {
            return;
        }
        if (this.A08 == null) {
            UUID uuid = this.A0G;
            try {
                try {
                    RHK rhk = new RHK();
                    AbstractC116205dI.A01(uuid);
                    AbstractC116205dI.A07(!AbstractC51151Ol2.A01.equals(uuid), "Use C.CLEARKEY_UUID instead");
                    rhk.A02 = uuid;
                    MediaDrm mediaDrm = new MediaDrm(uuid);
                    rhk.A01 = mediaDrm;
                    rhk.A00 = 1;
                    if (AbstractC51151Ol2.A04.equals(uuid) && "ASUS_Z00AD".equals(Build.MODEL)) {
                        mediaDrm.setPropertyString("securityLevel", "L3");
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    rhj = rhk;
                } catch (UnsupportedSchemeException e) {
                    i = 1;
                    pk6 = new Pk6(e);
                    pk6.reason = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw pk6;
                } catch (Exception e2) {
                    i = 2;
                    pk6 = new Pk6(e2);
                    pk6.reason = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw pk6;
                }
            } catch (Pk6 unused) {
                AbstractC116545dq.A03("FrameworkMediaDrm", AbstractC50865Og0.A0u(uuid, "Failed to instantiate a FrameworkMediaDrm for uuid: ", AnonymousClass001.A0k()));
                rhj = new RHJ();
            }
            this.A08 = rhj;
            rhj.D1x(new C53412QGd(this));
            return;
        }
        int i3 = 0;
        while (true) {
            List list = this.A0D;
            if (i3 >= list.size()) {
                return;
            }
            ((RHD) list.get(i3)).A05(null);
            i3++;
        }
    }

    @Override // p000X.InterfaceC56091Rvg
    public void D33(Looper looper, QQp qQp) {
        synchronized (this) {
            Looper looper2 = this.A03;
            if (looper2 == null) {
                this.A03 = looper;
                this.A02 = new Handler(looper);
            } else {
                AbstractC116205dI.A06(C18O.A1W(looper2, looper));
                AbstractC116205dI.A01(this.A02);
            }
        }
        this.A0L = qQp;
    }

    @Override // p000X.InterfaceC56091Rvg
    public final void release() {
        A05(true);
        int i = this.A00 - 1;
        this.A00 = i;
        if (i == 0) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(this.A0D);
            for (int i2 = 0; i2 < arrayListA0v.size(); i2++) {
                ((RHD) arrayListA0v.get(i2)).Cmk(null);
            }
            C4GG c4ggA0g = AbstractC50864Ofz.A0g(this.A0F);
            while (c4ggA0g.hasNext()) {
                ((RHF) c4ggA0g.next()).release();
            }
            A04(this);
        }
    }
}
