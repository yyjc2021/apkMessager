package p000X;

import android.content.Context;
import com.facebook.voltron.download.scheduledinstaller.OxygenScheduledInstallerJobService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2pG */
/* loaded from: classes2.dex */
public final class C60782pG implements InterfaceC76383fE {
    public final Context A00;
    public final C056302e A01;
    public final C60312oR A02;
    public final C60742pC A03;
    public final C60762pE A04;
    public final String A05;
    public final boolean A06;
    public final C60772pF A07;
    public final ExecutorService A08;

    public C60782pG(Context context, C056302e c056302e, C60772pF c60772pF, C60312oR c60312oR, C60742pC c60742pC, C60762pE c60762pE, String str, ExecutorService executorService, boolean z) {
        C24750yX.A0G(executorService, 2);
        C24750yX.A0G(c056302e, 8);
        C24750yX.A0G(c60772pF, 9);
        this.A00 = context;
        this.A08 = executorService;
        this.A02 = c60312oR;
        this.A03 = c60742pC;
        this.A04 = c60762pE;
        this.A06 = z;
        this.A05 = str;
        this.A01 = c056302e;
        this.A07 = c60772pF;
    }

    @Override // p000X.InterfaceC76383fE
    public void ANQ(C3L3 c3l3) {
        C60742pC c60742pC;
        if (this.A06 && (c60742pC = this.A03) != null) {
            C24750yX.A0G(c3l3, 0);
            c60742pC.A0G.ANR(AnonymousClass001.A0v(c3l3.A02));
        } else {
            C60762pE c60762pE = this.A04;
            if (c60762pE != null) {
                c60762pE.A01(c3l3, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0040  */
    @Override // p000X.InterfaceC76383fE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C60942pY DC3(final C3L3 c3l3) {
        EnumC680538h enumC680538h;
        final ArrayList arrayListA0t;
        Iterator it;
        C60942pY c60942pYA04;
        final C60932pX c60932pX = new C60932pX();
        Set set = c3l3.A02;
        if (set.isEmpty()) {
            C60932pX.A00(c60932pX, new C3JS(null, null, 1));
        } else {
            C60772pF c60772pF = this.A07;
            AbstractC68693Cq abstractC68693Cq = this.A03;
            boolean zA1S = AnonymousClass001.A1S(abstractC68693Cq);
            C60762pE c60762pE = this.A04;
            boolean zA1S2 = AnonymousClass001.A1S(c60762pE);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
            boolean z = c60772pF.A03;
            if (z) {
                boolean z2 = c60772pF.A02;
                if (z2) {
                    arrayListA0t2.add(EnumC680538h.A02);
                    Function1 function1 = c60772pF.A00.A00;
                    C1DO c1do = C1DO.A09;
                    C24750yX.A0D(c1do);
                    if (AnonymousClass001.A1U(function1.invoke(c1do))) {
                        enumC680538h = EnumC680538h.A03;
                        arrayListA0t2.add(enumC680538h);
                    }
                    arrayListA0t = AnonymousClass001.A0t();
                    it = arrayListA0t2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        boolean z3 = zA1S;
                        int iOrdinal = ((EnumC680538h) next).ordinal();
                        if (iOrdinal == 0) {
                            if (!z3) {
                                arrayListA0t.add(next);
                            }
                        } else if (iOrdinal == 1 || iOrdinal == 2) {
                            z3 = zA1S2;
                            if (!z3) {
                            }
                        } else {
                            if (iOrdinal != 3) {
                                throw C18N.A16();
                            }
                            arrayListA0t.add(next);
                        }
                    }
                    if (arrayListA0t.isEmpty()) {
                        int iOrdinal2 = ((EnumC680538h) AbstractC12100Xa.A0U(arrayListA0t)).ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                C24750yX.A0F(c60762pE);
                                c60942pYA04 = c60762pE.A01(c3l3, false);
                            } else if (iOrdinal2 == 3) {
                                abstractC68693Cq = this.A02;
                            } else {
                                if (iOrdinal2 != 2) {
                                    throw C18N.A16();
                                }
                                c60942pYA04 = new C60942pY();
                                OxygenScheduledInstallerJobService.A05.A02(this.A00, this.A01, AbstractC12100Xa.A0m(set));
                                c60942pYA04.A07(new C3JS(null, null, 1));
                            }
                            c60942pYA04.A06(new InterfaceC75983eJ() { // from class: X.3U5
                                @Override // p000X.InterfaceC75983eJ
                                public final void Bwb(C60942pY c60942pY) {
                                    AbstractC68693Cq abstractC68693Cq2;
                                    C3JS c3js;
                                    C24750yX.A0G(c60942pY, 0);
                                    C60782pG c60782pG = this;
                                    C60932pX c60932pX2 = c60932pX;
                                    Object objA04 = c60942pY.A04();
                                    Exception excA03 = c60942pY.A03();
                                    if (excA03 != null) {
                                        c60932pX2.A01(excA03);
                                    } else if (objA04 != null) {
                                        C60932pX.A00(c60932pX2, objA04);
                                    } else {
                                        excA03 = AnonymousClass001.A0T("Unexpected error: null exception");
                                        c60932pX2.A01(excA03);
                                    }
                                    if (c60942pY.A09() && (c3js = (C3JS) c60942pY.A04()) != null && c3js.A00 == 1) {
                                        return;
                                    }
                                    C3L3 c3l32 = c3l3;
                                    List list = arrayListA0t;
                                    int size = list.size();
                                    for (int i = 1; i < size; i++) {
                                        int iOrdinal3 = ((EnumC680538h) list.get(i)).ordinal();
                                        if (iOrdinal3 == 0) {
                                            abstractC68693Cq2 = c60782pG.A03;
                                            if (abstractC68693Cq2 != null) {
                                                abstractC68693Cq2.DC3(c3l32);
                                            }
                                        } else if (iOrdinal3 == 1) {
                                            C60762pE c60762pE2 = c60782pG.A04;
                                            if (c60762pE2 != null) {
                                                c60762pE2.A01(c3l32, false);
                                            }
                                        } else if (iOrdinal3 == 3) {
                                            abstractC68693Cq2 = c60782pG.A02;
                                            abstractC68693Cq2.DC3(c3l32);
                                        } else if (iOrdinal3 != 2) {
                                            throw C18N.A16();
                                        }
                                    }
                                }
                            }, this.A08);
                        } else {
                            C24750yX.A0F(abstractC68693Cq);
                        }
                        c60942pYA04 = abstractC68693Cq.A04(c3l3);
                        c60942pYA04.A06(new InterfaceC75983eJ() { // from class: X.3U5
                            @Override // p000X.InterfaceC75983eJ
                            public final void Bwb(C60942pY c60942pY) {
                                AbstractC68693Cq abstractC68693Cq2;
                                C3JS c3js;
                                C24750yX.A0G(c60942pY, 0);
                                C60782pG c60782pG = this;
                                C60932pX c60932pX2 = c60932pX;
                                Object objA04 = c60942pY.A04();
                                Exception excA03 = c60942pY.A03();
                                if (excA03 != null) {
                                    c60932pX2.A01(excA03);
                                } else if (objA04 != null) {
                                    C60932pX.A00(c60932pX2, objA04);
                                } else {
                                    excA03 = AnonymousClass001.A0T("Unexpected error: null exception");
                                    c60932pX2.A01(excA03);
                                }
                                if (c60942pY.A09() && (c3js = (C3JS) c60942pY.A04()) != null && c3js.A00 == 1) {
                                    return;
                                }
                                C3L3 c3l32 = c3l3;
                                List list = arrayListA0t;
                                int size = list.size();
                                for (int i = 1; i < size; i++) {
                                    int iOrdinal3 = ((EnumC680538h) list.get(i)).ordinal();
                                    if (iOrdinal3 == 0) {
                                        abstractC68693Cq2 = c60782pG.A03;
                                        if (abstractC68693Cq2 != null) {
                                            abstractC68693Cq2.DC3(c3l32);
                                        }
                                    } else if (iOrdinal3 == 1) {
                                        C60762pE c60762pE2 = c60782pG.A04;
                                        if (c60762pE2 != null) {
                                            c60762pE2.A01(c3l32, false);
                                        }
                                    } else if (iOrdinal3 == 3) {
                                        abstractC68693Cq2 = c60782pG.A02;
                                        abstractC68693Cq2.DC3(c3l32);
                                    } else if (iOrdinal3 != 2) {
                                        throw C18N.A16();
                                    }
                                }
                            }
                        }, this.A08);
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("isAppLastInstalledByGP: ");
                        sbA0k.append(this.A06);
                        sbA0k.append(" appInstallerPackageName: ");
                        sbA0k.append(this.A05);
                        sbA0k.append(" googlePlayDownloader: ");
                        sbA0k.append(AnonymousClass001.A1S(abstractC68693Cq));
                        sbA0k.append(" oxygenInstaller: ");
                        sbA0k.append(c60762pE != null);
                        c60932pX.A01(C18O.A0W("VoltronDownloadManagerImpl: No downloader available. ", sbA0k.toString()));
                    }
                } else {
                    arrayListA0t2.add(EnumC680538h.A05);
                    if (z) {
                        Function1 function12 = c60772pF.A01.A00;
                        C1DO c1do2 = C1DO.A09;
                        C24750yX.A0D(c1do2);
                        if (AnonymousClass001.A1U(function12.invoke(c1do2))) {
                            enumC680538h = EnumC680538h.A02;
                            arrayListA0t2.add(enumC680538h);
                        }
                    }
                    arrayListA0t = AnonymousClass001.A0t();
                    it = arrayListA0t2.iterator();
                    while (it.hasNext()) {
                    }
                    if (arrayListA0t.isEmpty()) {
                    }
                }
            }
        }
        return c60932pX.A00;
    }

    @Override // p000X.InterfaceC76383fE
    public C60942pY DCq(final C60932pX c60932pX, C3L3 c3l3) {
        C60942pY c60942pY = c60932pX.A00;
        c60942pY.A07(1);
        C60742pC c60742pC = this.A03;
        if (c60742pC != null) {
            AbstractC677835r abstractC677835r = c60742pC.A0D;
            if (abstractC677835r != null) {
                abstractC677835r.A0P(c3l3.A02);
            }
            AnonymousClass416 anonymousClass416ANS = c60742pC.A0G.ANS(AnonymousClass001.A0v(c3l3.A02));
            C24750yX.A0C(anonymousClass416ANS);
            Executor executor = c60742pC.A0K;
            anonymousClass416ANS.A03(new InterfaceC163287kC() { // from class: X.3Us
                @Override // p000X.InterfaceC163287kC
                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    C60932pX.A00(c60932pX, 1);
                }
            }, executor);
            anonymousClass416ANS.A0B(new OVU() { // from class: X.3Ur
                @Override // p000X.OVU
                public final void onFailure(Exception exc) {
                    C24750yX.A0G(exc, 0);
                    c60932pX.A01(exc);
                }
            }, executor);
        }
        return c60942pY;
    }

    @Override // p000X.InterfaceC76383fE
    public String getName() {
        StringBuilder sb = new StringBuilder("VoltronDownloadManagerImpl");
        if (this.A03 != null) {
            sb.append(AbstractC10760Rg.A0N("GooglePlay", ':'));
        }
        if (this.A04 != null) {
            sb.append(AbstractC10760Rg.A0N("OxygenInstaller", ':'));
        }
        sb.append(AbstractC10760Rg.A0N(this.A02.A07, ':'));
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
