package com.instagram.direct.modularsync.orchestrator;

import com.facebook.messaging.modularsync.models.MessengerMessageModel;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BTH;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C27545Cx7;
import p000X.C45843Ll8;
import p000X.C46115Lqi;
import p000X.C47R;
import p000X.C56559SHq;
import p000X.C56631SMo;
import p000X.C5I4;
import p000X.C5I5;
import p000X.HHO;
import p000X.InterfaceC09350Kg;
import p000X.LrA;
import p000X.OLP;
import p000X.OSF;
import p000X.OYv;
import p000X.QLO;
import p000X.QTL;
import p000X.SZY;
import p000X.U6v;

/* loaded from: classes9.dex */
public final class MDCoreCommandHandler {
    public QLO A00;
    public U6v A01;
    public OYv A02;
    public C27545Cx7 A03;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02fe A[Catch: Exception -> 0x0317, TryCatch #3 {Exception -> 0x0317, blocks: (B:15:0x0043, B:16:0x0049, B:18:0x004f, B:20:0x0059, B:22:0x006c, B:25:0x0081, B:29:0x009e, B:30:0x00b4, B:53:0x0136, B:54:0x0137, B:140:0x02f7, B:58:0x016e, B:59:0x017a, B:71:0x01c3, B:72:0x01c4, B:76:0x01f0, B:77:0x01f8, B:89:0x0230, B:90:0x0231, B:128:0x02d3, B:131:0x02d9, B:132:0x02db, B:93:0x0260, B:95:0x0264, B:97:0x026c, B:98:0x0272, B:112:0x02ab, B:113:0x02ac, B:139:0x02f3, B:143:0x02fe, B:14:0x003f, B:147:0x0313), top: B:158:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f A[Catch: Exception -> 0x0317, TryCatch #3 {Exception -> 0x0317, blocks: (B:15:0x0043, B:16:0x0049, B:18:0x004f, B:20:0x0059, B:22:0x006c, B:25:0x0081, B:29:0x009e, B:30:0x00b4, B:53:0x0136, B:54:0x0137, B:140:0x02f7, B:58:0x016e, B:59:0x017a, B:71:0x01c3, B:72:0x01c4, B:76:0x01f0, B:77:0x01f8, B:89:0x0230, B:90:0x0231, B:128:0x02d3, B:131:0x02d9, B:132:0x02db, B:93:0x0260, B:95:0x0264, B:97:0x026c, B:98:0x0272, B:112:0x02ab, B:113:0x02ac, B:139:0x02f3, B:143:0x02fe, B:14:0x003f, B:147:0x0313), top: B:158:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(List list, InterfaceC09350Kg interfaceC09350Kg, long j) {
        OLP olp;
        int i;
        Iterator it;
        MDCoreCommandHandler mDCoreCommandHandler;
        byte[] bArrA09;
        byte[] bArrA1Z;
        long j2 = j;
        if (interfaceC09350Kg instanceof OLP) {
            olp = (OLP) interfaceC09350Kg;
            int i2 = olp.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                olp.label = i2 - Integer.MIN_VALUE;
            } else {
                olp = new OLP(this, interfaceC09350Kg);
            }
        }
        Object obj = olp.result;
        C0AY c0ay = C0AY.A02;
        try {
        } catch (Exception e) {
            AbstractC93754aD.A1N("MDCoreCommandHandler", "Failed to handle command", 1);
            C18960nH.A0H("MDCoreCommandHandler", "Failed to handle command", e);
            i = 0;
        }
        switch (olp.label) {
            case 0:
                C0AX.A01(obj);
                it = list.iterator();
                i = 1;
                mDCoreCommandHandler = this;
                while (it.hasNext()) {
                    OSF osf = (OSF) it.next();
                    if (osf instanceof LrA) {
                        C24750yX.A0K(osf, "null cannot be cast to non-null type com.facebook.xapp.mdcore.intf.MDCoreUpsertMutationCommand<AppThreadModel of com.instagram.direct.modularsync.orchestrator.MDCoreCommandHandler, AppMessageModel of com.instagram.direct.modularsync.orchestrator.MDCoreCommandHandler>");
                        LrA lrA = (LrA) osf;
                        C46115Lqi c46115Lqi = lrA.A00;
                        BTH bth = lrA.A01;
                        boolean z = lrA.A03;
                        String str = lrA.A02;
                        if (c46115Lqi != null) {
                            C45843Ll8 c45843Ll8 = (C45843Ll8) c46115Lqi.A01;
                            C24750yX.A0G(c45843Ll8, 0);
                            bArrA09 = QTL.A00(c45843Ll8).A09();
                        } else {
                            bArrA09 = null;
                        }
                        if (bth != null) {
                            MessengerMessageModel messengerMessageModel = (MessengerMessageModel) bth.A00;
                            C24750yX.A0G(messengerMessageModel, 0);
                            C5I5 c5i5 = C5I4.A03;
                            C47R[] c47rArr = MessengerMessageModel.A06;
                            bArrA1Z = AbstractC44812L6r.A1Z(c5i5.A01(messengerMessageModel, HHO.A00));
                        } else {
                            bArrA1Z = null;
                        }
                        if (bArrA09 != null && bArrA1Z != null) {
                            C27545Cx7 c27545Cx7 = mDCoreCommandHandler.A03;
                            String str2 = c46115Lqi.A04;
                            String str3 = bth.A02;
                            Object obj2 = c46115Lqi.A01;
                            Object obj3 = bth.A00;
                            String str4 = c46115Lqi.A03;
                            long j3 = c46115Lqi.A00;
                            synchronized (c27545Cx7) {
                                try {
                                    AbstractC93754aD.A1N(str2, str3, 1);
                                    C24750yX.A0G(str4, 5);
                                    if (str == null) {
                                        Iterator itA12 = AnonymousClass001.A12(c27545Cx7.A01);
                                        while (itA12.hasNext()) {
                                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                            String strA0j = AnonymousClass001.A0j(entryA13);
                                            Map map = (Map) entryA13.getValue();
                                            if (map.containsKey(str2)) {
                                                map.put(str2, new C46115Lqi(obj2, str2, strA0j, str4, j3));
                                            }
                                        }
                                    } else {
                                        Map map2 = (Map) c27545Cx7.A01.get(str);
                                        if (map2 != null) {
                                            map2.remove(str2);
                                        }
                                    }
                                    List<Map> listA0y = AbstractC44810L6p.A0y(str2, c27545Cx7.A02);
                                    boolean z2 = false;
                                    if (listA0y != null) {
                                        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0y);
                                        for (Map map3 : listA0y) {
                                            if (map3.containsKey(str3)) {
                                                map3.put(str3, obj3);
                                                z2 = true;
                                            }
                                            arrayListA1R.add(C0Es.A00);
                                        }
                                        if (z2) {
                                            C27545Cx7.A00(c27545Cx7, str2);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            OYv oYv = mDCoreCommandHandler.A02;
                            long time = ((Date) bth.A01).getTime();
                            String str5 = c46115Lqi.A02;
                            Long l = new Long(j2);
                            olp.L$0 = mDCoreCommandHandler;
                            olp.L$1 = it;
                            olp.J$0 = j2;
                            olp.I$0 = i;
                            olp.label = 1;
                            if (oYv.DDb(l, str2, str3, str5, str4, olp, bArrA09, bArrA1Z, j3, time, z) == c0ay) {
                                return c0ay;
                            }
                        } else if (bArrA09 != null) {
                            C27545Cx7 c27545Cx72 = mDCoreCommandHandler.A03;
                            String str6 = c46115Lqi.A04;
                            Object obj4 = c46115Lqi.A01;
                            String str7 = c46115Lqi.A03;
                            long j4 = c46115Lqi.A00;
                            synchronized (c27545Cx72) {
                                try {
                                    AbstractC93754aD.A1L(str6, str7);
                                    if (str == null) {
                                        Iterator itA122 = AnonymousClass001.A12(c27545Cx72.A01);
                                        while (itA122.hasNext()) {
                                            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                            String strA0j2 = AnonymousClass001.A0j(entryA132);
                                            Map map4 = (Map) entryA132.getValue();
                                            if (map4.containsKey(str6)) {
                                                map4.put(str6, new C46115Lqi(obj4, str6, strA0j2, str7, j4));
                                                C27545Cx7.A00(c27545Cx72, str6);
                                            }
                                        }
                                    } else {
                                        Map map5 = (Map) c27545Cx72.A01.get(str);
                                        if (map5 != null) {
                                            map5.remove(str6);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            OYv oYv2 = mDCoreCommandHandler.A02;
                            String str8 = c46115Lqi.A02;
                            Long l2 = new Long(j2);
                            olp.L$0 = mDCoreCommandHandler;
                            olp.L$1 = it;
                            olp.J$0 = j2;
                            olp.I$0 = i;
                            olp.label = 2;
                            if (oYv2.DDa(l2, str6, str8, str7, olp, bArrA09, j4) == c0ay) {
                                return c0ay;
                            }
                        } else {
                            if (bArrA1Z == null) {
                                String strA0x = AbstractC10760Rg.A0x("Failed to serialize app model for thread ", c46115Lqi != null ? c46115Lqi.A04 : null, " and message ", bth != null ? bth.A02 : null);
                                C24750yX.A0I("MDCoreCommandHandler", strA0x);
                                C18960nH.A0E("MDCoreCommandHandler", strA0x);
                                return C18N.A0g();
                            }
                            C27545Cx7 c27545Cx73 = mDCoreCommandHandler.A03;
                            String str9 = bth.A04;
                            String str10 = bth.A02;
                            Object obj5 = bth.A00;
                            synchronized (c27545Cx73) {
                                try {
                                    AbstractC93754aD.A1N(str9, str10, 1);
                                    List<Map> listA0y2 = AbstractC44810L6p.A0y(str9, c27545Cx73.A02);
                                    boolean z3 = false;
                                    if (listA0y2 != null) {
                                        ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA0y2);
                                        for (Map map6 : listA0y2) {
                                            if (map6.containsKey(str10)) {
                                                map6.put(str10, obj5);
                                                z3 = true;
                                            }
                                            arrayListA1R2.add(C0Es.A00);
                                        }
                                        if (z3) {
                                            C27545Cx7.A00(c27545Cx73, str9);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            OYv oYv3 = mDCoreCommandHandler.A02;
                            long time2 = ((Date) bth.A01).getTime();
                            Long l3 = new Long(j2);
                            olp.L$0 = mDCoreCommandHandler;
                            olp.L$1 = it;
                            olp.J$0 = j2;
                            olp.I$0 = i;
                            olp.label = 3;
                            if (oYv3.DDZ(l3, str9, str10, olp, bArrA1Z, time2, z) == c0ay) {
                                return c0ay;
                            }
                        }
                    } else if (osf instanceof C56559SHq) {
                        SZY szy = ((C56559SHq) osf).A00;
                        if (!(szy instanceof C56631SMo)) {
                            throw C18N.A16();
                        }
                        C27545Cx7 c27545Cx74 = mDCoreCommandHandler.A03;
                        String str11 = ((C56631SMo) szy).A00;
                        synchronized (c27545Cx74) {
                            try {
                                C24750yX.A0G(str11, 0);
                                Iterator itA123 = AnonymousClass001.A12(c27545Cx74.A01);
                                boolean z4 = false;
                                while (itA123.hasNext()) {
                                    Map map7 = (Map) C18P.A0g(itA123);
                                    if (map7.containsKey(str11)) {
                                        map7.remove(str11);
                                        z4 = true;
                                    }
                                }
                                boolean z5 = z4 || c27545Cx74.A02.containsKey(str11);
                                c27545Cx74.A02.remove(str11);
                                if (z5) {
                                    C27545Cx7.A00(c27545Cx74, str11);
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                        OYv oYv4 = mDCoreCommandHandler.A02;
                        Long l4 = new Long(j2);
                        olp.L$0 = mDCoreCommandHandler;
                        olp.L$1 = it;
                        olp.J$0 = j2;
                        olp.I$0 = i;
                        olp.label = 5;
                        oYv4.ANh(l4, str11);
                    } else {
                        continue;
                    }
                }
                if (j2 > 0) {
                    OYv oYv5 = mDCoreCommandHandler.A02;
                    olp.L$0 = mDCoreCommandHandler;
                    olp.L$1 = null;
                    olp.I$0 = i;
                    olp.label = 6;
                    if (oYv5.DJ8(olp, j2) == c0ay) {
                        return c0ay;
                    }
                }
                return Boolean.valueOf(AnonymousClass001.A1N(i));
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                i = olp.I$0;
                j2 = olp.J$0;
                it = (Iterator) olp.L$1;
                mDCoreCommandHandler = (MDCoreCommandHandler) olp.L$0;
                C0AX.A01(obj);
                while (it.hasNext()) {
                }
                if (j2 > 0) {
                }
                return Boolean.valueOf(AnonymousClass001.A1N(i));
            case 6:
                i = olp.I$0;
                C0AX.A01(obj);
                return Boolean.valueOf(AnonymousClass001.A1N(i));
            default:
                throw AnonymousClass001.A0N();
        }
    }
}
