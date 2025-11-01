package com.instagram.direct.modularsync.subscriptionservice.impl;

import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC16250gj;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BTR;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C27545Cx7;
import p000X.C28998Dko;
import p000X.C45843Ll8;
import p000X.C46071LpY;
import p000X.C46115Lqi;
import p000X.InterfaceC09350Kg;
import p000X.QLO;
import p000X.U6v;

/* loaded from: classes6.dex */
public final class MDCoreLoadThreadFromNetworkUtil {
    public MessengerMsysDbNetworkFetcher A00;
    public QLO A01;
    public U6v A02;
    public C27545Cx7 A03;

    private final C03R A00(C46071LpY c46071LpY, Function1 function1, boolean z) {
        String str = c46071LpY.A03;
        String str2 = c46071LpY.A01;
        C45843Ll8 c45843Ll8A00 = this.A01.A00(c46071LpY.A05);
        if (c45843Ll8A00 == null) {
            return C18N.A17(null, new BTR((String) null, (Object) null, 26));
        }
        List list = c46071LpY.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("getData");
        }
        Map mapA08 = C05A.A08(arrayListA0t);
        Map mapA0x = C18O.A0x(str, new BTR((String) null, C18N.A0g(), 26));
        if (!mapA08.isEmpty() || z) {
            C27545Cx7 c27545Cx7 = this.A03;
            List listA07 = C24750yX.A07(C18N.A17(new C46115Lqi(c45843Ll8A00, str, str2, c46071LpY.A02, c46071LpY.A00), mapA08));
            synchronized (c27545Cx7) {
                C24750yX.A0G(str2, 1);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA07);
                Iterator it2 = listA07.iterator();
                while (it2.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(it2);
                    C46115Lqi c46115Lqi = (C46115Lqi) c03rA12.first;
                    Map map = (Map) c03rA12.second;
                    String str3 = c46115Lqi.A04;
                    String str4 = c46115Lqi.A03;
                    if (str4 == null) {
                        str4 = "";
                    }
                    Map map2 = c27545Cx7.A01;
                    Object objA10 = map2.get(str2);
                    if (objA10 == null) {
                        objA10 = C18N.A10();
                        map2.put(str2, objA10);
                    }
                    ((Map) objA10).put(str3, new C46115Lqi(c46115Lqi.A01, str3, str2, str4, c46115Lqi.A00));
                    c27545Cx7.A02.put(str3, AbstractC16250gj.A1E(map != null ? new LinkedHashMap(map) : C18N.A10()));
                    AbstractC22352AkD.A1X(arrayListA1R);
                }
                Iterator itA12 = AnonymousClass001.A12(mapA0x);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    c27545Cx7.A03.put(AnonymousClass001.A0j(entryA13), (BTR) entryA13.getValue());
                }
            }
        }
        if (function1 != null) {
            function1.invoke(c45843Ll8A00);
        }
        return C18N.A17(c45843Ll8A00, new BTR((String) null, (Object) null, 26));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C28998Dko c28998Dko;
        MDCoreLoadThreadFromNetworkUtil mDCoreLoadThreadFromNetworkUtil;
        boolean z = false;
        if (C28998Dko.A00(7, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(this, interfaceC09350Kg, 7);
            }
        }
        Object obj = c28998Dko.A03;
        int i2 = c28998Dko.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C24750yX.A0I("MDCoreLoadThreadFromNetworkUtil", "Loading thread by participants from server.");
            c28998Dko.A01 = this;
            c28998Dko.A02 = function1;
            c28998Dko.A04 = false;
            c28998Dko.A00 = 1;
            obj = null;
            mDCoreLoadThreadFromNetworkUtil = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            z = c28998Dko.A04;
            function1 = (Function1) c28998Dko.A02;
            mDCoreLoadThreadFromNetworkUtil = (MDCoreLoadThreadFromNetworkUtil) c28998Dko.A01;
            C0AX.A01(obj);
        }
        C46071LpY c46071LpY = (C46071LpY) obj;
        if (c46071LpY == null) {
            return C18N.A17(null, new BTR((String) null, (Object) null, 26));
        }
        c28998Dko.A01 = null;
        c28998Dko.A02 = null;
        c28998Dko.A00 = 2;
        return mDCoreLoadThreadFromNetworkUtil.A00(c46071LpY, function1, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C28998Dko c28998Dko;
        MDCoreLoadThreadFromNetworkUtil mDCoreLoadThreadFromNetworkUtil;
        boolean z = false;
        if (C28998Dko.A00(8, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(this, interfaceC09350Kg, 8);
            }
        }
        Object objA02 = c28998Dko.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28998Dko.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            C24750yX.A0I("MDCoreLoadThreadFromNetworkUtil", "Loading thread by thread ID from server.");
            MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = this.A00;
            c28998Dko.A01 = this;
            c28998Dko.A02 = function1;
            c28998Dko.A04 = false;
            c28998Dko.A00 = 1;
            objA02 = messengerMsysDbNetworkFetcher.A02(null, c28998Dko);
            if (objA02 == c0ay) {
                return c0ay;
            }
            mDCoreLoadThreadFromNetworkUtil = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                return objA02;
            }
            z = c28998Dko.A04;
            function1 = (Function1) c28998Dko.A02;
            mDCoreLoadThreadFromNetworkUtil = (MDCoreLoadThreadFromNetworkUtil) c28998Dko.A01;
            C0AX.A01(objA02);
        }
        C46071LpY c46071LpY = (C46071LpY) objA02;
        if (c46071LpY == null) {
            return C18N.A17(null, new BTR((String) null, (Object) null, 26));
        }
        c28998Dko.A01 = null;
        c28998Dko.A02 = null;
        c28998Dko.A00 = 2;
        return mDCoreLoadThreadFromNetworkUtil.A00(c46071LpY, function1, z);
    }
}
