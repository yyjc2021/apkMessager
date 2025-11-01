package com.facebook.quickpromotion.sdk.controllers;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandSurfaceTriggerCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC126935yV;
import p000X.AbstractC16250gj;
import p000X.AbstractC165627oS;
import p000X.AbstractC22356AkH;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BTO;
import p000X.C05A;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C119145jF;
import p000X.C119195jf;
import p000X.C121415nj;
import p000X.C121605o2;
import p000X.C17700kr;
import p000X.C22797Arp;
import p000X.C23Z;
import p000X.C24750yX;
import p000X.C27317CsX;
import p000X.C28995Dkl;
import p000X.C28997Dkn;
import p000X.C2C4;
import p000X.C47347Mgb;
import p000X.C50194OGc;
import p000X.C69723Hb;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50469OUg;
import p000X.MPM;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class QPSdkOnDemandSurfaceController extends C119145jF {
    public final String A00;
    public final C47347Mgb A01;
    public final C27317CsX A02;
    public final String A03;
    public final HashMap A04;
    public final C08Q A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QPSdkOnDemandSurfaceController(C47347Mgb c47347Mgb, C27317CsX c27317CsX, String str, Function0 function0, C08Q c08q) {
        super(function0);
        C24750yX.A0G(c47347Mgb, 4);
        this.A03 = str;
        this.A02 = c27317CsX;
        this.A01 = c47347Mgb;
        this.A05 = c08q;
        this.A04 = AnonymousClass001.A0w();
        this.A00 = AbstractC10760Rg.A0n("onDemandCache/", "N/A", str, '/');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017e  */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.5jF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(QPSdkOnDemandSurfaceController qPSdkOnDemandSurfaceController, C121415nj c121415nj, MPM mpm, InterfaceC50469OUg interfaceC50469OUg, Object obj, Set set, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        ?? A1S;
        StringBuilder sbA0k;
        QPSdkOnDemandSurfaceController qPSdkOnDemandSurfaceController2;
        QPSdkOnDemandSurfaceController qPSdkOnDemandSurfaceController3 = qPSdkOnDemandSurfaceController;
        if (C28995Dkl.A00(44, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(qPSdkOnDemandSurfaceController3, interfaceC09350Kg, 44);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Set setA0y = AbstractC12100Xa.A0y(set, c121415nj.A0I);
            if (set.isEmpty()) {
                A1S = C17700kr.A00;
            } else {
                synchronized (qPSdkOnDemandSurfaceController3) {
                    A1S = AnonymousClass177.A1S(setA0y);
                    Iterator it = setA0y.iterator();
                    while (it.hasNext()) {
                        BTO bto = new BTO(it.next(), qPSdkOnDemandSurfaceController3.A03, interfaceC50469OUg.BL8());
                        HashMap map = qPSdkOnDemandSurfaceController3.A04;
                        Object obj2 = map.get(bto);
                        if (obj2 == null) {
                            C08Q c08q = qPSdkOnDemandSurfaceController3.A05;
                            C27317CsX c27317CsX = qPSdkOnDemandSurfaceController3.A02;
                            InterstitialTrigger interstitialTrigger = (InterstitialTrigger) bto.A00;
                            C24750yX.A0G(interstitialTrigger, 0);
                            String strA0A = C23Z.A0A(interstitialTrigger.A00);
                            String str = bto.A01;
                            if (str == null || str.length() == 0) {
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(qPSdkOnDemandSurfaceController3.A00);
                                sbA0k.append('/');
                                sbA0k.append(strA0A);
                            } else {
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(qPSdkOnDemandSurfaceController3.A00);
                                sbA0k.append('/');
                                sbA0k.append(strA0A);
                                sbA0k.append('/');
                                sbA0k.append(str);
                            }
                            obj2 = (OnDemandSurfaceTriggerCache) c08q.invoke(bto, interfaceC50469OUg, c27317CsX, sbA0k.toString());
                            map.put(bto, obj2);
                        }
                        A1S.add((OnDemandSurfaceTriggerCache) obj2);
                    }
                }
            }
            ArrayList arrayListA1S = AnonymousClass177.A1S(A1S);
            for (OnDemandSurfaceTriggerCache onDemandSurfaceTriggerCache : A1S) {
                boolean z = c121415nj.A0L;
                int iA0A = AbstractC165627oS.A0A(mpm, interfaceC50469OUg, 1);
                C2C4 c2c4 = new C2C4();
                synchronized (onDemandSurfaceTriggerCache) {
                    Integer num = onDemandSurfaceTriggerCache.A01;
                    if (num != C0RG.A0C) {
                        Integer num2 = C0RG.A01;
                        if (num == num2) {
                            onDemandSurfaceTriggerCache.A04.add(c2c4);
                        } else {
                            onDemandSurfaceTriggerCache.A01 = num2;
                            onDemandSurfaceTriggerCache.A04.add(c2c4);
                            AbstractC42681u7.A02(null, null, new C22797Arp(onDemandSurfaceTriggerCache, mpm, obj, interfaceC50469OUg, null, 4, z), mpm.A00, iA0A);
                        }
                    } else if (onDemandSurfaceTriggerCache.A02) {
                        onDemandSurfaceTriggerCache.A04.add(c2c4);
                    } else if (OnDemandSurfaceTriggerCache.A02(onDemandSurfaceTriggerCache, z)) {
                        onDemandSurfaceTriggerCache.A02 = true;
                        onDemandSurfaceTriggerCache.A04.add(c2c4);
                        AbstractC42681u7.A02(null, null, new C22797Arp(onDemandSurfaceTriggerCache, mpm, obj, interfaceC50469OUg, null, 5, z), mpm.A00, iA0A);
                    } else {
                        c2c4.A0U(onDemandSurfaceTriggerCache.A00);
                    }
                }
                arrayListA1S.add(c2c4);
            }
            c28995Dkl.A01 = qPSdkOnDemandSurfaceController3;
            c28995Dkl.A00 = 1;
            objA00 = AbstractC126935yV.A00(arrayListA1S, c28995Dkl);
            qPSdkOnDemandSurfaceController2 = qPSdkOnDemandSurfaceController3;
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ?? r7 = (C119145jF) c28995Dkl.A01;
            C0AX.A01(objA00);
            qPSdkOnDemandSurfaceController2 = r7;
        }
        ArrayList arrayListA1T = AnonymousClass177.A1T((Iterable) objA00);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1T);
        Iterator it2 = arrayListA1T.iterator();
        while (it2.hasNext()) {
            C119195jf c119195jf = (C119195jf) it2.next();
            AbstractC22356AkH.A1V(c119195jf.A00._promotionId, c119195jf, arrayListA1S2);
        }
        return C50194OGc.A00(AnonymousClass177.A1T(AbstractC16250gj.A1H(C05A.A08(arrayListA1S2).values(), ((C119145jF) qPSdkOnDemandSurfaceController2).A00)), 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(C121415nj c121415nj, MPM mpm, InterfaceC50469OUg interfaceC50469OUg, Object obj, Set set, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        C119145jF c119145jF;
        C69723Hb c69723Hb;
        if (C28997Dkn.A00(11, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 11);
            }
        }
        Object objA01 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = c121415nj;
            c28997Dkn.A00 = 1;
            objA01 = A01(this, c121415nj, mpm, interfaceC50469OUg, obj, set, c28997Dkn);
            if (objA01 == c0ay) {
                return c0ay;
            }
            c119145jF = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c121415nj = (C121415nj) c28997Dkn.A02;
            c119145jF = (C119145jF) c28997Dkn.A01;
            C0AX.A01(objA01);
        }
        List list = (List) objA01;
        boolean zA1X = AbstractC165627oS.A1X(1, list, c121415nj);
        Integer numA00 = c121415nj.A0G.A00(c121415nj.A0I);
        long j = c121415nj.A03;
        if (j > 0 && numA00 != null && (c69723Hb = (C69723Hb) c119145jF.A02.get(numA00)) != null && c121415nj.A00 - c69723Hb.A00 < j) {
            return new C121605o2(c69723Hb.A01, true);
        }
        C119195jf c119195jf = C119145jF.A00(c119145jF, c121415nj, list).A00;
        if (numA00 != null) {
            if (c119195jf == null) {
                c119145jF.A02.remove(numA00);
            } else {
                Map map = c119145jF.A02;
                long j2 = c121415nj.A00;
                C69723Hb c69723Hb2 = new C69723Hb();
                c69723Hb2.A01 = c119195jf;
                c69723Hb2.A00 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(numA00, c69723Hb2);
            }
        }
        return new C121605o2(c119195jf, zA1X);
    }
}
