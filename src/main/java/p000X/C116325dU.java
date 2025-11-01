package p000X;

import android.os.Handler;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: X.5dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116325dU implements InterfaceC165007nB {
    public final C115605cA A00;
    public final AbstractC50944OhQ A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C116325dU(Handler handler, C115605cA c115605cA, InterfaceC165517o7 interfaceC165517o7, File file, ArrayList arrayList, int i, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.A05 = z6;
        this.A04 = z4;
        this.A03 = z5;
        this.A00 = c115605cA;
        if (c115605cA != null) {
            c115605cA.A00.markerPoint("video_simple_cache_init_start");
        }
        this.A01 = z6 ? new C50959Ohf(c115605cA, interfaceC165517o7, new C50951OhX(file), file, arrayList, j, z, z2, z7, z8, z9, z10) : new C116335dV(handler, c115605cA, interfaceC165517o7, file, arrayList, i, j, z, z2, z3);
        C115605cA c115605cA2 = this.A00;
        if (c115605cA2 != null) {
            c115605cA2.A00.markerPoint("video_simple_cache_init_end");
        }
        this.A02 = z5 ? this.A01 : this;
    }

    public static void A00(AbstractC50944OhQ abstractC50944OhQ, C116825eJ c116825eJ, String str) {
        int i;
        String str2;
        C52537Pp5 c52537Pp5;
        abstractC50944OhQ.A0A(c116825eJ);
        for (InterfaceC165517o7 interfaceC165517o7 : abstractC50944OhQ.A02) {
            if (interfaceC165517o7 instanceof RDU) {
                RDU rdu = (RDU) interfaceC165517o7;
                C24750yX.A0G(c116825eJ, 1);
                C02M.A05("CacheInstrumentationListener.onSpanRemoved", 2050171686);
                try {
                    if (rdu.A01 == null || (str2 = c116825eJ.A06) == null) {
                        i = -1398654308;
                    } else {
                        String str3 = XplatRemoteAsset.UNKNOWN;
                        String strName = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        QNH qnh = rdu.A00;
                        if (qnh != null) {
                            synchronized (qnh) {
                                c52537Pp5 = (C52537Pp5) qnh.A00.get((C116825eJ) qnh.A01.floor(c116825eJ));
                            }
                        } else {
                            c52537Pp5 = null;
                        }
                        if (c52537Pp5 != null) {
                            C139526g2 c139526g2 = c52537Pp5.A00;
                            str3 = c139526g2.A04;
                            if (str3 == null) {
                                str3 = "";
                            }
                            strName = c139526g2.A00.name();
                        }
                        C7Z1 c7z1 = rdu.A01;
                        if (c7z1 != null) {
                            String str4 = rdu.A02;
                            if (str4 == null) {
                                str4 = "";
                            }
                            c7z1.A04.add(new C54708RJn(EnumC52179Pek.SPAN_REMOVED, str4, str3, strName, str2, str, c116825eJ.A04, c116825eJ.A03, 0L, 0L));
                        }
                        i = -674005742;
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(-929169828);
                    throw th;
                }
            }
        }
    }

    public long A01(String str) {
        long jA06;
        if (this.A03) {
            return this.A01.A06(str);
        }
        synchronized (this.A02) {
            jA06 = this.A01.A06(str);
        }
        return jA06;
    }

    public C116825eJ A02(Integer num, String str, long j) {
        C116825eJ c116825eJDCa;
        if (this.A03) {
            return this.A01.DCa(num, str, j, -1L);
        }
        synchronized (this.A02) {
            c116825eJDCa = this.A01.DCa(num, str, j, -1L);
        }
        return c116825eJDCa;
    }

    public C116825eJ A03(Integer num, String str, long j) {
        C116825eJ c116825eJDCb;
        if (this.A03) {
            return this.A01.DCb(num, str, j, -1L);
        }
        synchronized (this.A02) {
            c116825eJDCb = this.A01.DCb(num, str, j, -1L);
        }
        return c116825eJDCb;
    }

    public void A04() {
        if (this.A05) {
            Iterator it = AvA().iterator();
            while (it.hasNext()) {
                this.A01.CpW(AnonymousClass001.A0h(it));
            }
        } else {
            this.A01.A01.clear();
        }
        this.A01.A04.clear();
    }

    public void A05(InterfaceC165517o7 interfaceC165517o7) {
        if (this.A03) {
            this.A01.A09(interfaceC165517o7);
            return;
        }
        synchronized (this.A02) {
            this.A01.A09(interfaceC165517o7);
        }
    }

    public void A06(C116825eJ c116825eJ, String str) {
        synchronized (this.A02) {
            AbstractC50944OhQ abstractC50944OhQ = this.A01;
            abstractC50944OhQ.Cpa(c116825eJ);
            A00(abstractC50944OhQ, c116825eJ, str);
        }
    }

    public void A07(String str, long j) {
        if (this.A03) {
            this.A01.A0B(str, j);
            return;
        }
        synchronized (this.A02) {
            this.A01.A0B(str, j);
        }
    }

    @Override // p000X.InterfaceC165007nB
    public NavigableSet A6T(InterfaceC164547mM interfaceC164547mM, String str) {
        NavigableSet navigableSetA6T;
        synchronized (this.A02) {
            navigableSetA6T = this.A01.A6T(interfaceC164547mM, str);
        }
        return navigableSetA6T;
    }

    @Override // p000X.InterfaceC165007nB
    public void A6V(String str) {
        if (this.A03) {
            this.A01.A6V(str);
            return;
        }
        synchronized (this.A02) {
            this.A01.A6V(str);
        }
    }

    @Override // p000X.InterfaceC165007nB
    public void A94(C53857QhR c53857QhR, String str) {
        if (this.A03) {
            this.A01.A94(c53857QhR, str);
            return;
        }
        synchronized (this.A02) {
            this.A01.A94(c53857QhR, str);
        }
    }

    @Override // p000X.InterfaceC165007nB
    public void AH0(File file, long j) {
        synchronized (this.A02) {
            this.A01.AH0(file, j);
        }
    }

    @Override // p000X.InterfaceC165007nB
    public long Ad7() {
        long jAd7;
        if (this.A03) {
            return this.A01.Ad7();
        }
        synchronized (this.A02) {
            jAd7 = this.A01.Ad7();
        }
        return jAd7;
    }

    @Override // p000X.InterfaceC165007nB
    public NavigableSet AdC(String str) {
        NavigableSet navigableSetAdC;
        synchronized (this.A02) {
            navigableSetAdC = this.A01.AdC(str);
        }
        return navigableSetAdC;
    }

    @Override // p000X.InterfaceC165007nB
    public InterfaceC55562RkV AgK(String str) {
        InterfaceC55562RkV interfaceC55562RkVAgK;
        synchronized (this.A02) {
            interfaceC55562RkVAgK = this.A01.AgK(str);
        }
        return interfaceC55562RkVAgK;
    }

    @Override // p000X.InterfaceC165007nB
    public Set AvA() {
        Set setAvA;
        synchronized (this.A02) {
            setAvA = this.A01.AvA();
        }
        return setAvA;
    }

    @Override // p000X.InterfaceC165007nB
    public boolean BVk(String str, long j, long j2) {
        boolean zBVk;
        if (this.A03) {
            return this.A01.BVk(str, j, j2);
        }
        synchronized (this.A02) {
            zBVk = this.A01.BVk(str, j, j2);
        }
        return zBVk;
    }

    @Override // p000X.InterfaceC165007nB
    public boolean BVm(String str, long j, long j2) {
        return this.A01.BVm(str, j, j2);
    }

    @Override // p000X.InterfaceC165007nB
    public boolean BYs(String str) {
        boolean zBYs;
        if (this.A03) {
            return this.A01.BYs(str);
        }
        synchronized (this.A02) {
            zBYs = this.A01.BYs(str);
        }
        return zBYs;
    }

    @Override // p000X.InterfaceC165007nB
    public void Cmp(C116825eJ c116825eJ) {
        synchronized (this.A02) {
            this.A01.Cmp(c116825eJ);
        }
    }

    @Override // p000X.InterfaceC165007nB
    public void Cp0(InterfaceC164547mM interfaceC164547mM, String str) {
        if (this.A03) {
            this.A01.Cp0(interfaceC164547mM, str);
            return;
        }
        synchronized (this.A02) {
            this.A01.Cp0(interfaceC164547mM, str);
        }
    }

    @Override // p000X.InterfaceC165007nB
    public void CpW(String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165007nB
    public void Cpa(C116825eJ c116825eJ) {
        if (this.A03) {
            A06(c116825eJ, "not_provided");
            return;
        }
        synchronized (this.A02) {
            A06(c116825eJ, "not_provided");
        }
    }

    @Override // p000X.InterfaceC165007nB
    public File DC8(String str, long j, long j2) {
        File fileDC8;
        if (this.A03) {
            File fileDC82 = this.A01.DC8(str, j, j2);
            if (fileDC82 != null) {
                return fileDC82;
            }
            C0OO.A00(fileDC82);
            throw C0RU.createAndThrow();
        }
        synchronized (this.A02) {
            fileDC8 = this.A01.DC8(str, j, j2);
            C0OO.A00(fileDC8);
        }
        return fileDC8;
    }

    @Override // p000X.InterfaceC165007nB
    public C116825eJ DCa(Integer num, String str, long j, long j2) {
        C116825eJ c116825eJDCa;
        if (this.A04 || this.A03) {
            return this.A01.DCa(num, str, j, j2);
        }
        synchronized (this.A02) {
            c116825eJDCa = this.A01.DCa(num, str, j, j2);
        }
        return c116825eJDCa;
    }

    @Override // p000X.InterfaceC165007nB
    public C116825eJ DCb(Integer num, String str, long j, long j2) {
        C116825eJ c116825eJDCb;
        if (this.A03) {
            return this.A01.DCb(num, str, j, j2);
        }
        synchronized (this.A02) {
            c116825eJDCb = this.A01.DCb(num, str, j, j2);
        }
        return c116825eJDCb;
    }
}
