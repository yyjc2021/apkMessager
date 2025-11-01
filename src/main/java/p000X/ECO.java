package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.util.NotificationScope;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ECO implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f1596$t;
    public final Object A00;
    public final String A01;

    @NeverInline
    public ECO(String str, Object obj, int i) {
        this.f1596$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @NeverInline
    public static NotificationScope A00(C41651s1 c41651s1, Object obj, String str, int i) {
        return c41651s1.A00(new ECO(str, obj, i), str);
    }

    @NeverInline
    public static Object A01(ECO eco, Map map, int i) {
        AbstractC1070851f.A05(i);
        C06D.A02(map);
        return MailboxFeature.getNonNullNotificationValue(C877146l.A00, map, eco.A01, 70);
    }

    @NeverInline
    public static List A02(ECO eco, Map map, int i) {
        AbstractC1070851f.A05(i);
        C06D.A02(map);
        L7B l7b = C877146l.A00;
        MailboxFeature.getNonNullNotificationValue(l7b, map, eco.A01, 70);
        return (List) map.get(l7b.A00(58));
    }

    public static void A03(Object obj, Map map) {
        ECO eco = (ECO) obj;
        GxW gxW = (GxW) eco.A00;
        int i = gxW.A00;
        AbstractC1070851f.A05(i);
        C06D.A02(map);
        L7B l7b = C877146l.A00;
        boolean zA1U = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b, map, eco.A01, 70));
        Number number = (Number) AbstractC22356AkH.A0n(l7b, map, 71);
        Number number2 = (Number) AbstractC22356AkH.A0n(l7b, map, 73);
        map.get(l7b.A00(49));
        C1070751e c1070751e = gxW.A01;
        FYL fyl = new FYL();
        fyl.A02 = zA1U;
        fyl.A00 = number;
        fyl.A01 = number2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1070751e.setResult(fyl);
        AbstractC1070851f.A04(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        Object nonNullNotificationValue;
        Object obj;
        MailboxObservableImpl mailboxObservableImpl;
        C32682FVy c32682FVy;
        MailboxObservableImpl mailboxObservableImpl2;
        Object c123855sK;
        MailboxObservableImpl mailboxObservableImpl3;
        int i;
        Object objA01;
        Object obj2;
        MailboxObservableImpl mailboxObservableImpl4;
        C1070751e c1070751e;
        Object egt;
        C1070751e c1070751e2;
        C32644FTe c32644FTe;
        switch (this.f1596$t) {
            case 0:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 15);
                obj = ((ENV) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 1:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 59);
                obj = ((C35686Gyj) this.A00).A03;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 2:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 73);
                    obj = ((C62942t2) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 3:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 78);
                mailboxObservableImpl = ((Gx4) this.A00).A01;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 4:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 69);
                    obj = ((C62962t4) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 5:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46261LvD.A00, map, this.A01, 1);
                obj = ((EEI) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 6:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C140206hE.A00, map, this.A01, 3);
                obj = ((GxD) this.A00).A03;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 7:
                C06D.A02(map);
                L7B l7b = C5XP.A00;
                MailboxFeature.getNonNullNotificationValue(l7b, map, this.A01, 10);
                map.get(l7b.A00(9));
                mailboxObservableImpl3 = (MailboxObservableImpl) ((C35643Gws) this.A00).A01;
                c123855sK = new C123855sK();
                mailboxObservableImpl3.setResult(c123855sK);
                return;
            case 8:
                C06D.A02(map);
                L7B l7b2 = C5XP.A00;
                String str = this.A01;
                List list = (List) MailboxFeature.getNonNullNotificationValue(l7b2, map, str, 11);
                String str2 = (String) MailboxFeature.getNonNullNotificationValue(l7b2, map, str, 13);
                MailboxObservableImpl mailboxObservableImpl5 = (MailboxObservableImpl) ((C30265EFs) this.A00).A01;
                C32682FVy c32682FVy2 = new C32682FVy();
                c32682FVy2.A01 = list;
                c32682FVy2.A00 = str2;
                mailboxObservableImpl2 = mailboxObservableImpl5;
                c32682FVy = c32682FVy2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mailboxObservableImpl3 = mailboxObservableImpl2;
                c123855sK = c32682FVy;
                mailboxObservableImpl3.setResult(c123855sK);
                return;
            case 9:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46264LvG.A00, map, this.A01, 73);
                obj = ((GxV) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 10:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C5Y9.A00, map, this.A01, 7);
                obj = ((EGD) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 11:
                C06D.A02(map);
                L7B l7b3 = C46265LvH.A00;
                MailboxFeature.getNonNullNotificationValue(l7b3, map, this.A01, 17);
                Map map2 = (Map) AbstractC22356AkH.A0n(l7b3, map, 28);
                MailboxFutureImpl mailboxFutureImpl = ((C35657Gxg) this.A00).A02;
                C32641FTa c32641FTa = new C32641FTa();
                c32641FTa.A00 = map2;
                mailboxObservableImpl2 = mailboxFutureImpl;
                c32682FVy = c32641FTa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mailboxObservableImpl3 = mailboxObservableImpl2;
                c123855sK = c32682FVy;
                mailboxObservableImpl3.setResult(c123855sK);
                return;
            case 12:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46265LvH.A00, map, this.A01, 17);
                obj = ((GxI) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 13:
                C35684Gyh c35684Gyh = (C35684Gyh) this.A00;
                i = c35684Gyh.A00;
                objA01 = A01(this, map, i);
                obj2 = c35684Gyh.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case 14:
                C35645Gwu c35645Gwu = (C35645Gwu) this.A00;
                i = c35645Gwu.A00;
                objA01 = A01(this, map, i);
                obj2 = c35645Gwu.A03;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case 15:
                A03(this, map);
                return;
            case 16:
                EEU eeu = (EEU) this.A00;
                i = eeu.A00;
                List listA02 = A02(this, map, i);
                C1070751e c1070751e3 = eeu.A03;
                C32644FTe c32644FTe2 = new C32644FTe();
                c32644FTe2.A00 = listA02;
                c32644FTe = c32644FTe2;
                c1070751e2 = c1070751e3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 17:
                C35663Gxm c35663Gxm = (C35663Gxm) this.A00;
                i = c35663Gxm.A00;
                List listA022 = A02(this, map, i);
                C1070751e c1070751e4 = c35663Gxm.A03;
                C32648FTi c32648FTi = new C32648FTi();
                c32648FTi.A00 = listA022;
                c32644FTe = c32648FTi;
                c1070751e2 = c1070751e4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 18:
                EEW eew = (EEW) this.A00;
                i = eew.A00;
                List listA023 = A02(this, map, i);
                C1070751e c1070751e5 = eew.A02;
                C32642FTc c32642FTc = new C32642FTc();
                c32642FTc.A00 = listA023;
                c32644FTe = c32642FTc;
                c1070751e2 = c1070751e5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 19:
                C35664Gxn c35664Gxn = (C35664Gxn) this.A00;
                i = c35664Gxn.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b4 = C877146l.A00;
                boolean zA1U = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b4, map, this.A01, 70));
                List list2 = (List) AbstractC22356AkH.A0n(l7b4, map, 58);
                C1070751e c1070751e6 = c35664Gxn.A02;
                FW6 fw6 = new FW6();
                fw6.A01 = zA1U;
                fw6.A00 = list2;
                c32644FTe = fw6;
                c1070751e2 = c1070751e6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 20:
                C35674Gxx c35674Gxx = (C35674Gxx) this.A00;
                i = c35674Gxx.A00;
                List listA024 = A02(this, map, i);
                C1070751e c1070751e7 = c35674Gxx.A03;
                C32643FTd c32643FTd = new C32643FTd();
                c32643FTd.A00 = listA024;
                c32644FTe = c32643FTd;
                c1070751e2 = c1070751e7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 21:
                C35671Gxu c35671Gxu = (C35671Gxu) this.A00;
                i = c35671Gxu.A00;
                List listA025 = A02(this, map, i);
                C1070751e c1070751e8 = c35671Gxu.A02;
                C32646FTg c32646FTg = new C32646FTg();
                c32646FTg.A00 = listA025;
                c32644FTe = c32646FTg;
                c1070751e2 = c1070751e8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 22:
                C35665Gxo c35665Gxo = (C35665Gxo) this.A00;
                i = c35665Gxo.A00;
                List listA026 = A02(this, map, i);
                C1070751e c1070751e9 = c35665Gxo.A02;
                C32647FTh c32647FTh = new C32647FTh();
                c32647FTh.A00 = listA026;
                c32644FTe = c32647FTh;
                c1070751e2 = c1070751e9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 23:
                EET eet = (EET) this.A00;
                i = eet.A00;
                AbstractC1070851f.A05(i);
                if (map != null) {
                    L7B l7b5 = C877146l.A00;
                    MailboxFeature.getNonNullNotificationValue(l7b5, map, this.A01, 70);
                    List list3 = (List) map.get(l7b5.A00(58));
                    C1070751e c1070751e10 = eet.A03;
                    egt = new EGT(list3);
                    c1070751e = c1070751e10;
                    c1070751e.setResult(egt);
                    AbstractC1070851f.A04(i);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 24:
                C35670Gxt c35670Gxt = (C35670Gxt) this.A00;
                i = c35670Gxt.A00;
                List listA027 = A02(this, map, i);
                C1070751e c1070751e11 = c35670Gxt.A03;
                C32645FTf c32645FTf = new C32645FTf();
                c32645FTf.A00 = listA027;
                c32644FTe = c32645FTf;
                c1070751e2 = c1070751e11;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                C35684Gyh c35684Gyh2 = (C35684Gyh) this.A00;
                i = c35684Gyh2.A00;
                objA01 = A01(this, map, i);
                obj2 = c35684Gyh2.A03;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case 31:
                C35673Gxw c35673Gxw = (C35673Gxw) this.A00;
                i = c35673Gxw.A00;
                objA01 = A01(this, map, i);
                mailboxObservableImpl4 = c35673Gxw.A02;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case 32:
                C35661Gxk c35661Gxk = (C35661Gxk) this.A00;
                i = c35661Gxk.A00;
                objA01 = A01(this, map, i);
                mailboxObservableImpl4 = c35661Gxk.A01;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C35672Gxv c35672Gxv = (C35672Gxv) this.A00;
                i = c35672Gxv.A01;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b6 = C877146l.A00;
                String str3 = (String) AbstractC22356AkH.A0n(l7b6, map, 60);
                String str4 = (String) AbstractC22356AkH.A0n(l7b6, map, 64);
                MailboxFeature.getNonNullNotificationValue(l7b6, map, this.A01, 56);
                C1070751e c1070751e12 = c35672Gxv.A03;
                FW4 fw4 = new FW4();
                fw4.A00 = str3;
                fw4.A01 = str4;
                c32644FTe = fw4;
                c1070751e2 = c1070751e12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 34:
                Gy0 gy0 = (Gy0) this.A00;
                i = gy0.A03;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b7 = C877146l.A00;
                String str5 = (String) AbstractC22356AkH.A0n(l7b7, map, 60);
                String str6 = (String) AbstractC22356AkH.A0n(l7b7, map, 64);
                MailboxFeature.getNonNullNotificationValue(l7b7, map, this.A01, 56);
                C1070751e c1070751e13 = gy0.A06;
                FW5 fw5 = new FW5();
                fw5.A00 = str5;
                fw5.A01 = str6;
                c32644FTe = fw5;
                c1070751e2 = c1070751e13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C35666Gxp c35666Gxp = (C35666Gxp) this.A00;
                i = c35666Gxp.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b8 = C877146l.A00;
                String str7 = (String) AbstractC22356AkH.A0n(l7b8, map, 60);
                String str8 = (String) AbstractC22356AkH.A0n(l7b8, map, 64);
                MailboxFeature.getNonNullNotificationValue(l7b8, map, this.A01, 56);
                C1070751e c1070751e14 = c35666Gxp.A02;
                FW7 fw7 = new FW7();
                fw7.A00 = str7;
                fw7.A01 = str8;
                c32644FTe = fw7;
                c1070751e2 = c1070751e14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 36:
                Gy1 gy1 = (Gy1) this.A00;
                i = gy1.A01;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b9 = C877146l.A00;
                String str9 = (String) AbstractC22356AkH.A0n(l7b9, map, 60);
                String str10 = (String) AbstractC22356AkH.A0n(l7b9, map, 64);
                MailboxFeature.getNonNullNotificationValue(l7b9, map, this.A01, 56);
                C1070751e c1070751e15 = gy1.A03;
                FW8 fw8 = new FW8();
                fw8.A00 = str9;
                fw8.A01 = str10;
                c32644FTe = fw8;
                c1070751e2 = c1070751e15;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C35676Gxz c35676Gxz = (C35676Gxz) this.A00;
                i = c35676Gxz.A01;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b10 = C877146l.A00;
                String str11 = (String) AbstractC22356AkH.A0n(l7b10, map, 60);
                String str12 = (String) AbstractC22356AkH.A0n(l7b10, map, 64);
                MailboxFeature.getNonNullNotificationValue(l7b10, map, this.A01, 56);
                C1070751e c1070751e16 = c35676Gxz.A03;
                FW9 fw9 = new FW9();
                fw9.A00 = str11;
                fw9.A01 = str12;
                c32644FTe = fw9;
                c1070751e2 = c1070751e16;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C35648Gwx c35648Gwx = (C35648Gwx) this.A00;
                i = c35648Gwx.A00;
                objA01 = A01(this, map, i);
                obj2 = c35648Gwx.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Gy2 gy2 = (Gy2) this.A00;
                i = gy2.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                objA01 = MailboxFeature.getNonNullNotificationValue(C1070651d.A00, map, this.A01, 10);
                mailboxObservableImpl4 = gy2.A01;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C35662Gxl c35662Gxl = (C35662Gxl) this.A00;
                i = c35662Gxl.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                objA01 = MailboxFeature.getNonNullNotificationValue(C1070651d.A00, map, this.A01, 5);
                mailboxObservableImpl4 = c35662Gxl.A02;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(F85.A00, map, this.A01, 39);
                obj = ((C30256EFj) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(F85.A00, map, this.A01, 54);
                obj = ((C62962t4) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2TU.A00, map, this.A01, 19);
                obj = ((C35647Gww) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 44:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2TU.A00, map, this.A01, 1);
                obj = ((C35640Gwp) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 45:
                Gy7 gy7 = (Gy7) this.A00;
                i = gy7.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b11 = C37781kC.A00;
                String str13 = (String) MailboxFeature.getNonNullNotificationValue(l7b11, map, this.A01, 1);
                List list4 = (List) AbstractC22356AkH.A0n(l7b11, map, 35);
                C1070751e c1070751e17 = gy7.A03;
                FWD fwd = new FWD();
                fwd.A00 = str13;
                fwd.A01 = list4;
                c32644FTe = fwd;
                c1070751e2 = c1070751e17;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                egt = c32644FTe;
                c1070751e = c1070751e2;
                c1070751e.setResult(egt);
                AbstractC1070851f.A04(i);
                return;
            case 46:
                C30278EGg c30278EGg = (C30278EGg) this.A00;
                i = c30278EGg.A01;
                AbstractC1070851f.A05(i);
                if (map != null) {
                    objA01 = MailboxFeature.getNonNullNotificationValue(C37781kC.A00, map, this.A01, 34);
                    mailboxObservableImpl4 = c30278EGg.A06;
                    mailboxObservableImpl4.setResult(objA01);
                    AbstractC1070851f.A04(i);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 47:
                C35668Gxr c35668Gxr = (C35668Gxr) this.A00;
                i = c35668Gxr.A01;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                objA01 = MailboxFeature.getNonNullNotificationValue(C37781kC.A00, map, this.A01, 45);
                mailboxObservableImpl4 = c35668Gxr.A05;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C06D.A02(map);
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxFeature.getNonNullNotificationValue(F86.A00, map, this.A01, 10);
                mailboxObservableImpl3 = ((GxL) this.A00).A03;
                c123855sK = new C9TJ(cQLResultSet);
                mailboxObservableImpl3.setResult(c123855sK);
                return;
        }
    }
}
