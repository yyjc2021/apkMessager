package com.facebook.payments.dcp.xapp.controller.coro;

import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC12100Xa;
import p000X.AbstractC26547CfV;
import p000X.AbstractC42681u7;
import p000X.AbstractC47314Mg2;
import p000X.AbstractC48715NMr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BT1;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PP;
import p000X.C0RG;
import p000X.C104494uz;
import p000X.C104524v2;
import p000X.C155817Qt;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C29008Dky;
import p000X.C29050DmC;
import p000X.C29977E3s;
import p000X.C42811uK;
import p000X.C47949Mr0;
import p000X.C48047Msh;
import p000X.C48935Ndf;
import p000X.C48936Ndg;
import p000X.C4D0;
import p000X.C7TU;
import p000X.EnumC46557MFk;
import p000X.InterfaceC09350Kg;
import p000X.LxQ;
import p000X.LxR;
import p000X.MJX;
import p000X.MOH;
import p000X.NGU;
import p000X.Nv0;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class PurchaseHistoryControllerCoro {
    public List A00;
    public final C104494uz A01;
    public final C104524v2 A02;
    public final InAppPurchasesPrefetchCacheCoro A03;
    public final C4D0 A04;

    public PurchaseHistoryControllerCoro(C104494uz c104494uz, C104524v2 c104524v2, InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro, C4D0 c4d0) {
        C24750yX.A0G(c4d0, 1);
        this.A01 = c104494uz;
        this.A02 = c104524v2;
        this.A04 = c4d0;
        this.A03 = inAppPurchasesPrefetchCacheCoro;
    }

    public static final Object A00(NGU ngu, EnumC46557MFk enumC46557MFk, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        purchaseHistoryControllerCoro.A03(ngu, enumC46557MFk, new C29977E3s(c42811uK, 25), z);
        return c42811uK.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0043 A[LOOP:0: B:51:0x003d->B:53:0x0043, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(NGU ngu, EnumC46557MFk enumC46557MFk, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) throws Throwable {
        C29008Dky c29008Dky;
        C03R c03r;
        if (C29008Dky.A02(22, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 22);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c29008Dky.A01 = this;
            c29008Dky.A02 = ngu;
            c29008Dky.A03 = enumC46557MFk;
            c29008Dky.A04 = function1;
            c29008Dky.A00 = 1;
            objA00 = A00(ngu, enumC46557MFk, this, c29008Dky, false);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c03r = (C03R) c29008Dky.A02;
                function1 = (Function1) c29008Dky.A01;
                C0AX.A01(objA00);
                List list = (List) objA00;
                Iterable<C7TU> iterable = (Iterable) c03r.second;
                ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
                for (C7TU c7tu : iterable) {
                    arrayListA1R.add(new BT1(c7tu.A0A(), c7tu.A02().A01, 15));
                }
                List list2 = (List) c03r.second;
                C24750yX.A0G(list, 1);
                C18O.A1L(arrayListA1R, 2, list2);
                C155817Qt c155817Qt = new C155817Qt();
                c155817Qt.A02 = list;
                c155817Qt.A01 = arrayListA1R;
                c155817Qt.A00 = list2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c155817Qt);
                return C0Es.A00;
            }
            function1 = (Function1) c29008Dky.A04;
            enumC46557MFk = (EnumC46557MFk) c29008Dky.A03;
            ngu = (NGU) c29008Dky.A02;
            C0AX.A01(objA00);
        }
        c03r = (C03R) objA00;
        c29008Dky.A01 = function1;
        c29008Dky.A02 = c03r;
        c29008Dky.A03 = null;
        c29008Dky.A04 = null;
        c29008Dky.A00 = 2;
        Iterable iterable2 = (Iterable) c03r.second;
        ArrayList arrayListA1R2 = AnonymousClass177.A1R(iterable2);
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayListA1R2.add(((C7TU) it.next()).A0A());
        }
        List listA0m = AbstractC12100Xa.A0m(arrayListA1R2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
        C0PP c0pp = new C0PP(C0AV.A02(c29008Dky));
        C29977E3s c29977E3s = new C29977E3s(c0pp, 24);
        C24750yX.A0G(enumC46557MFk, 1);
        if (ngu != null) {
            C47949Mr0 c47949Mr0 = new C47949Mr0(listA0m, c29977E3s);
            C48935Ndf c48935Ndf = new C48935Ndf();
            c48935Ndf.A00 = c47949Mr0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            new LxQ(c48935Ndf, NGU.A00(false), ngu, enumC46557MFk).A02();
        } else {
            c29977E3s.invoke(listA0m);
        }
        objA00 = c0pp.A00();
        if (objA00 == c0ay) {
            return c0ay;
        }
        List list3 = (List) objA00;
        Iterable<C7TU> iterable3 = (Iterable) c03r.second;
        ArrayList arrayListA1R3 = AnonymousClass177.A1R(iterable3);
        while (r9.hasNext()) {
        }
        List list22 = (List) c03r.second;
        C24750yX.A0G(list3, 1);
        C18O.A1L(arrayListA1R3, 2, list22);
        C155817Qt c155817Qt2 = new C155817Qt();
        c155817Qt2.A02 = list3;
        c155817Qt2.A01 = arrayListA1R3;
        c155817Qt2.A00 = list22;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c155817Qt2);
        return C0Es.A00;
    }

    public void A02(NGU ngu, EnumC46557MFk enumC46557MFk, String str, Function1 function1) {
        C24750yX.A0G(enumC46557MFk, 1);
        if (enumC46557MFk != EnumC46557MFk.A02 || this.A01.A03() || !C18N.A1X(C104494uz.A00(), 36314262022529226L)) {
            AbstractC42681u7.A02(null, null, new C29050DmC(ngu, function1, enumC46557MFk, this, str, null, 15), this.A04, 3);
            return;
        }
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        C155817Qt c155817Qt = new C155817Qt();
        c155817Qt.A02 = c17700kr;
        c155817Qt.A01 = c17700kr;
        c155817Qt.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c155817Qt);
    }

    public void A03(NGU ngu, EnumC46557MFk enumC46557MFk, Function1 function1, boolean z) {
        C24750yX.A0G(enumC46557MFk, 1);
        C104524v2 c104524v2 = this.A02;
        AbstractC26547CfV.A00(c104524v2, C0RG.A00, C05A.A0E());
        if (ngu == null) {
            Nv0 nv0 = new Nv0(4);
            Integer num = C0RG.A0C;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put(MJX.A07.value, "");
            AbstractC48715NMr.A01(nv0, linkedHashMapA10);
            AbstractC26547CfV.A00(c104524v2, num, linkedHashMapA10);
            function1.invoke(C18N.A17(nv0, C17700kr.A00));
            return;
        }
        C48047Msh c48047Msh = new C48047Msh(this, function1, z);
        String strA00 = AbstractC47314Mg2.A00(enumC46557MFk);
        MOH moh = new MOH();
        moh.A00 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C48936Ndg c48936Ndg = new C48936Ndg();
        c48936Ndg.A00 = c48047Msh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        new LxR(c48936Ndg, moh, NGU.A00(z), ngu).A02();
    }
}
