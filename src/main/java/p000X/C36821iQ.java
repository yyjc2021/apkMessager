package p000X;

import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionEnd;
import com.facebook.systrace.Systrace;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1iQ */
/* loaded from: classes2.dex */
public class C36821iQ implements C4G2 {
    @Override // p000X.C4G2
    public void CCM(Object obj, Object obj2) {
    }

    @Override // p000X.C4G2
    public void CCl(Object obj, Object obj2) {
        List list;
        C36051h5 c36051h5;
        if (this instanceof C63762uj) {
            C63762uj c63762uj = (C63762uj) this;
            if (c63762uj.f246$t == 0) {
                C36061h6 c36061h6 = (C36061h6) obj2;
                C57072h1 c57072h1 = (C57072h1) c63762uj.A00;
                if (c36061h6 == null || (list = c36061h6.A07) == null) {
                    list = C17700kr.A00;
                }
                c57072h1.A01 = list;
                ((AbstractC63092tJ) c57072h1.A06.A00.get()).A0I(AbstractC10760Rg.A0V("inbox_tray/fetch_cc/end/", c57072h1.A01.size()));
                C1ON.A00().Cjl(new PrefetchCloseConnectionEnd());
                c57072h1.A01.size();
                C69633Gr c69633Gr = c57072h1.A00;
                if (c69633Gr != null) {
                    List list2 = c57072h1.A01;
                    if (list2.isEmpty()) {
                        return;
                    }
                    C35961gv c35961gv = c69633Gr.A00;
                    C1h0 c1h0 = c35961gv.A01;
                    if (c1h0 != null) {
                        c1h0.A00(C35961gv.A00(c35961gv, C35961gv.A01(list2)));
                    }
                    if (!C18N.A1X(C31991Xn.A00(c35961gv.A09.A00), 72340009616215924L) || (c36051h5 = c35961gv.A00) == null) {
                        return;
                    }
                    c36051h5.AEA();
                }
            }
        }
    }

    @Override // p000X.C4G2
    public void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public void CHR(Object obj, Object obj2) {
        C33901cz c33901czA00;
        if (this instanceof C63762uj) {
            C63762uj c63762uj = (C63762uj) this;
            if (1 - c63762uj.f246$t == 0) {
                EK0 ek0 = (EK0) obj2;
                C24750yX.A0G(ek0, 1);
                C3C4 c3c4 = (C3C4) c63762uj.A00;
                C64972wu c64972wu = c3c4.A04;
                if (c64972wu == null) {
                    C2N6.A06(c64972wu);
                    throw C0RU.createAndThrow();
                }
                HashSet hashSet = new HashSet(c64972wu.A02);
                if (!hashSet.contains("activeNowLoaderResult")) {
                    hashSet = C18O.A0s("activeNowLoaderResult", hashSet);
                }
                Integer num = C0RG.A01;
                if (!hashSet.contains("activeNowLoaderState")) {
                    hashSet = C18O.A0s("activeNowLoaderState", hashSet);
                }
                C64972wu c64972wu2 = new C64972wu(ek0, num, hashSet);
                if (!((C46M) c3c4.A03.A00.get()).BZJ()) {
                    HashSet hashSetA0y = C18N.A0y(c64972wu2.A02);
                    if (!hashSetA0y.contains("activeNowLoaderState")) {
                        hashSetA0y = C18O.A0s("activeNowLoaderState", hashSetA0y);
                    }
                    EK0 ek02 = EK0.A02;
                    if (!hashSetA0y.contains("activeNowLoaderResult")) {
                        hashSetA0y = C18O.A0s("activeNowLoaderResult", hashSetA0y);
                    }
                    c64972wu2 = new C64972wu(ek02, num, hashSetA0y);
                }
                c3c4.A04 = c64972wu2;
                C33891cx c33891cx = c3c4.A06.A00;
                C33901cz c33901cz = c33891cx.A0D;
                C34761eg c34761eg = c33891cx.A09;
                if (c34761eg != null) {
                    C478428q c478428q = new C478428q();
                    C34751ef c34751ef = c34761eg.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c34751ef.A02;
                    c1ye.A05("messaging.navigation.home.tabs.secondarydata.TabToolbarSecondaryDataInterfaceSpec", "getSecondaryData");
                    try {
                        if (C34751ef.A01(c34751ef)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.highlightstab.activenow.buttons.loaderstoriestab.ActiveNowLoaderStoriesTabImpl", "getSecondaryData");
                            try {
                                try {
                                    c478428q.A03(c34751ef.A00.A02.A04.A00());
                                    c478428q.A00();
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                        c1ye.A00();
                        c33901czA00 = c478428q.A00();
                    } catch (Throwable th2) {
                        c1ye.A00();
                        throw th2;
                    }
                } else {
                    c33901czA00 = null;
                }
                if (C24750yX.areEqual(c33901cz, c33901czA00)) {
                    return;
                }
                c33891cx.A0D = c33901czA00;
                C33891cx.A0G(c33891cx);
            }
        }
    }
}
