package p000X;

import android.media.ResourceBusyException;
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

/* renamed from: X.QzL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54266QzL implements C6N3 {
    public int A00;
    public long A01;
    public Handler A02;
    public Looper A03;
    public C54264QzJ A04;
    public C54264QzJ A05;
    public C54262QzG A06;
    public QzH A07;
    public InterfaceC55600RlN A08;
    public InterfaceC56012RuI A09;
    public InterfaceC55516Rjh A0A;
    public InterfaceC55610RlX A0B;
    public String A0C;
    public HashMap A0D;
    public List A0E;
    public Set A0F;
    public Set A0G;
    public UUID A0H;
    public int[] A0I;
    public C6M5 A0J;
    public volatile HandlerC51353OrW A0K;

    private C54264QzJ A00(C6N2 c6n2, List list, boolean z) {
        AbstractC116205dI.A01(this.A09);
        UUID uuid = this.A0H;
        InterfaceC56012RuI interfaceC56012RuI = this.A09;
        C54262QzG c54262QzG = this.A06;
        QzH qzH = this.A07;
        HashMap map = this.A0D;
        InterfaceC55516Rjh interfaceC55516Rjh = this.A0A;
        Looper looper = this.A03;
        AbstractC116205dI.A01(looper);
        InterfaceC55610RlX interfaceC55610RlX = this.A0B;
        C6M5 c6m5 = this.A0J;
        AbstractC116205dI.A01(c6m5);
        C54264QzJ c54264QzJ = new C54264QzJ();
        c54264QzJ.A0E = uuid;
        c54264QzJ.A04 = c54262QzG;
        c54264QzJ.A05 = qzH;
        c54264QzJ.A09 = interfaceC56012RuI;
        c54264QzJ.A0G = z;
        c54264QzJ.A0F = z;
        AbstractC116205dI.A01(list);
        c54264QzJ.A0D = Collections.unmodifiableList(list);
        c54264QzJ.A0C = map;
        c54264QzJ.A0A = interfaceC55516Rjh;
        c54264QzJ.A02 = new RKP();
        c54264QzJ.A0B = interfaceC55610RlX;
        c54264QzJ.A03 = c6m5;
        c54264QzJ.A00 = 2;
        c54264QzJ.A01 = looper;
        c54264QzJ.A06 = new HandlerC51352OrV(looper, c54264QzJ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54264QzJ.A3n(c6n2);
        c54264QzJ.A3n(null);
        return c54264QzJ;
    }

    private C54264QzJ A01(C6N2 c6n2, List list, boolean z, boolean z2) {
        C54264QzJ c54264QzJA00 = A00(c6n2, list, z);
        C54264QzJ.A00(c54264QzJA00);
        if (c54264QzJA00.A00 == 1) {
            C155117Mh c155117MhAmY = c54264QzJA00.AmY();
            AbstractC116205dI.A01(c155117MhAmY);
            if ((c155117MhAmY.getCause() instanceof ResourceBusyException) && !this.A0F.isEmpty()) {
                C4GG c4ggA0g = AbstractC50864Ofz.A0g(this.A0F);
                while (c4ggA0g.hasNext()) {
                    ((InterfaceC55972RtY) c4ggA0g.next()).Cmj(null);
                }
                c54264QzJA00.Cmj(c6n2);
                c54264QzJA00.Cmj(null);
                c54264QzJA00 = A00(c6n2, list, z);
            }
        }
        C54264QzJ.A00(c54264QzJA00);
        if (c54264QzJA00.A00 == 1) {
            C155117Mh c155117MhAmY2 = c54264QzJA00.AmY();
            AbstractC116205dI.A01(c155117MhAmY2);
            if ((c155117MhAmY2.getCause() instanceof ResourceBusyException) && z2 && !this.A0G.isEmpty()) {
                C4GG c4ggA0g2 = AbstractC50864Ofz.A0g(this.A0G);
                while (c4ggA0g2.hasNext()) {
                    ((C54265QzK) c4ggA0g2.next()).release();
                }
                if (!this.A0F.isEmpty()) {
                    C4GG c4ggA0g3 = AbstractC50864Ofz.A0g(this.A0F);
                    while (c4ggA0g3.hasNext()) {
                        ((InterfaceC55972RtY) c4ggA0g3.next()).Cmj(null);
                    }
                }
                c54264QzJA00.Cmj(c6n2);
                c54264QzJA00.Cmj(null);
                return A00(c6n2, list, z);
            }
        }
        return c54264QzJA00;
    }

    public static InterfaceC55972RtY A02(Looper looper, C132756Mc c132756Mc, C54266QzL c54266QzL, C6N2 c6n2, boolean z) {
        if (c54266QzL.A0K == null) {
            c54266QzL.A0K = new HandlerC51353OrW(looper, c54266QzL);
        }
        DrmInitData drmInitData = c132756Mc.A0T;
        if (drmInitData == null) {
            int iA00 = AbstractC116985ea.A00(c132756Mc.A0b);
            InterfaceC56012RuI interfaceC56012RuI = c54266QzL.A09;
            AbstractC116205dI.A01(interfaceC56012RuI);
            int iAh5 = interfaceC56012RuI.Ah5();
            if (iAh5 != 2 || !C54246Qyy.A03) {
                int[] iArr = c54266QzL.A0I;
                int i = 0;
                while (true) {
                    if (i >= iArr.length) {
                        break;
                    }
                    if (iArr[i] != iA00) {
                        i++;
                    } else if (i != -1 && iAh5 != 1) {
                        C54264QzJ c54264QzJ = c54266QzL.A05;
                        if (c54264QzJ == null) {
                            C54264QzJ c54264QzJA01 = c54266QzL.A01(null, ImmutableList.m410of(), true, z);
                            c54266QzL.A0E.add(c54264QzJA01);
                            c54266QzL.A05 = c54264QzJA01;
                        } else {
                            c54264QzJ.A3n(null);
                        }
                        return c54266QzL.A05;
                    }
                }
            }
            return null;
        }
        UUID uuid = c54266QzL.A0H;
        ArrayList arrayListA03 = A03(drmInitData, uuid, false);
        if (!arrayListA03.isEmpty()) {
            C54264QzJ c54264QzJ2 = c54266QzL.A04;
            if (c54264QzJ2 != null) {
                c54264QzJ2.A3n(c6n2);
                return c54264QzJ2;
            }
            C54264QzJ c54264QzJA012 = c54266QzL.A01(c6n2, arrayListA03, false, z);
            c54266QzL.A04 = c54264QzJA012;
            c54266QzL.A0E.add(c54264QzJA012);
            return c54264QzJA012;
        }
        C52279Pjm c52279Pjm = new C52279Pjm(AnonymousClass001.A0Z(uuid, "Media does not support uuid: ", AnonymousClass001.A0k()));
        AbstractC116545dq.A05("DefaultDrmSessionMgr", "DRM error", c52279Pjm);
        if (c6n2 != null) {
            c6n2.A04(c52279Pjm);
        }
        C155117Mh c155117Mh = new C155117Mh(c52279Pjm);
        c155117Mh.errorCode = 6003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C54263QzI c54263QzI = new C54263QzI();
        c54263QzI.A00 = c155117Mh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54263QzI;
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

    public static void A04(C54266QzL c54266QzL) {
        if (c54266QzL.A09 != null && c54266QzL.A00 == 0 && c54266QzL.A0E.isEmpty() && c54266QzL.A0G.isEmpty()) {
            InterfaceC56012RuI interfaceC56012RuI = c54266QzL.A09;
            AbstractC116205dI.A01(interfaceC56012RuI);
            interfaceC56012RuI.release();
            c54266QzL.A09 = null;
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

    @Override // p000X.C6N3
    public InterfaceC55972RtY A3t(C132756Mc c132756Mc, C6N2 c6n2) {
        A05(false);
        AbstractC116205dI.A06(this.A00 > 0);
        Looper looper = this.A03;
        AbstractC116205dI.A02(looper);
        return A02(looper, c132756Mc, this, c6n2, true);
    }

    @Override // p000X.C6N3
    public int Ah6(C132756Mc c132756Mc) {
        A05(false);
        InterfaceC56012RuI interfaceC56012RuI = this.A09;
        AbstractC116205dI.A01(interfaceC56012RuI);
        int iAh5 = interfaceC56012RuI.Ah5();
        DrmInitData drmInitData = c132756Mc.A0T;
        if (drmInitData == null) {
            int iA00 = AbstractC116985ea.A00(c132756Mc.A0b);
            int[] iArr = this.A0I;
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
        UUID uuid = this.A0H;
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
        return iAh5;
    }

    @Override // p000X.C6N3
    public C6P7 CiA(final C132756Mc c132756Mc, C6N2 c6n2) {
        AbstractC116205dI.A06(C18O.A1T(this.A00));
        AbstractC116205dI.A02(this.A03);
        final C54265QzK c54265QzK = new C54265QzK(this, c6n2);
        Handler handler = c54265QzK.A03.A02;
        AbstractC116205dI.A01(handler);
        handler.post(new Runnable() { // from class: X.RPX
            public static final String __redex_internal_original_name = "DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C54265QzK c54265QzK2 = c54265QzK;
                C132756Mc c132756Mc2 = c132756Mc;
                C54266QzL c54266QzL = c54265QzK2.A03;
                if (c54266QzL.A00 == 0 || c54265QzK2.A01) {
                    return;
                }
                Looper looper = c54266QzL.A03;
                AbstractC116205dI.A01(looper);
                c54265QzK2.A00 = C54266QzL.A02(looper, c132756Mc2, c54266QzL, c54265QzK2.A02, false);
                c54266QzL.A0G.add(c54265QzK2);
            }
        });
        return c54265QzK;
    }

    @Override // p000X.C6N3
    public final void CiR() {
        A05(true);
        int i = this.A00;
        this.A00 = i + 1;
        if (i != 0) {
            return;
        }
        if (this.A09 == null) {
            InterfaceC56012RuI interfaceC56012RuIA3r = this.A08.A3r(this.A0H);
            this.A09 = interfaceC56012RuIA3r;
            interfaceC56012RuIA3r.D1w(new C54267QzM(this));
            if (AbstractC116625dy.A02(EnumC116615dx.A1t)) {
                return;
            }
            String str = this.A0C;
            if (str.isEmpty()) {
                return;
            }
            try {
                this.A09.D3j(str);
                return;
            } catch (Exception unused) {
                AbstractC116545dq.A03("DefaultDrmSessionMgr", "Failed to set securityLevel property for defaultDrmSessionManager");
                return;
            }
        }
        int i2 = 0;
        while (true) {
            List list = this.A0E;
            if (i2 >= list.size()) {
                return;
            }
            ((C54264QzJ) list.get(i2)).A3n(null);
            i2++;
        }
    }

    @Override // p000X.C6N3
    public void D32(Looper looper, C6M5 c6m5) {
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
        this.A0J = c6m5;
    }

    @Override // p000X.C6N3
    public final void release() {
        A05(true);
        int i = this.A00 - 1;
        this.A00 = i;
        if (i == 0) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(this.A0E);
            for (int i2 = 0; i2 < arrayListA0v.size(); i2++) {
                ((C54264QzJ) arrayListA0v.get(i2)).Cmj(null);
            }
            C4GG c4ggA0g = AbstractC50864Ofz.A0g(this.A0G);
            while (c4ggA0g.hasNext()) {
                ((C54265QzK) c4ggA0g.next()).release();
            }
            A04(this);
        }
    }
}
