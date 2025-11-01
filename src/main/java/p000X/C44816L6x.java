package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxHealthReport;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.util.NotificationScope;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.L6x */
/* loaded from: classes9.dex */
public final class C44816L6x implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f2623$t;
    public final Object A00;
    public final String A01;

    @NeverInline
    public C44816L6x(String str, Object obj, int i) {
        this.f2623$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @NeverInline
    public static NotificationScope A00(C41651s1 c41651s1, Object obj, String str, int i) {
        return c41651s1.A00(new C44816L6x(str, obj, i), str);
    }

    @NeverInline
    public static Object A01(C44816L6x c44816L6x, Map map, int i) {
        AbstractC1070851f.A05(i);
        C06D.A02(map);
        return MailboxFeature.getNonNullNotificationValue(C877146l.A00, map, c44816L6x.A01, 70);
    }

    public static void A02(Object obj, Map map) {
        C44816L6x c44816L6x = (C44816L6x) obj;
        C06D.A02(map);
        L7B l7b = C46265LvH.A00;
        MailboxFeature.getNonNullNotificationValue(l7b, map, c44816L6x.A01, 17);
        String str = (String) AbstractC22356AkH.A0n(l7b, map, 8);
        String str2 = (String) AbstractC22356AkH.A0n(l7b, map, 7);
        String str3 = (String) AbstractC22356AkH.A0n(l7b, map, 6);
        String str4 = (String) AbstractC22356AkH.A0n(l7b, map, 5);
        MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) ((L7O) c44816L6x.A00).A01;
        MU2 mu2 = new MU2();
        mu2.A03 = str;
        mu2.A02 = str2;
        mu2.A01 = str3;
        mu2.A00 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mailboxObservableImpl.setResult(mu2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        Object nonNullNotificationValue;
        Object obj;
        L7B l7b;
        String str;
        int i;
        MailboxObservableImpl mailboxObservableImpl;
        L7B l7b2;
        String str2;
        int i2;
        MailboxObservableImpl mailboxObservableImpl2;
        Object c46273LvP;
        MailboxObservableImpl mailboxObservableImpl3;
        C46749MOd c46749MOd;
        int i3;
        Object objA01;
        Object obj2;
        MailboxObservableImpl mailboxObservableImpl4;
        C1070751e c1070751e;
        C5Q8 c5q8;
        C1070751e c1070751e2;
        C5Q8 c5q82;
        switch (this.f2623$t) {
            case 0:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 1);
                    obj = ((LA5) this.A00).A02;
                    mailboxObservableImpl = (MailboxObservableImpl) obj;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 1:
                C06D.A02(map);
                l7b = C2S9.A00;
                str = this.A01;
                i = 62;
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(l7b, map, str, i);
                obj = ((Ns8) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 2:
                C06D.A02(map);
                l7b = C2S9.A00;
                str = this.A01;
                i = 63;
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(l7b, map, str, i);
                obj = ((Ns8) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 3:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 15);
                mailboxObservableImpl = ((C49651Nsl) this.A00).A01;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 4:
                C06D.A02(map);
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 2);
                MailboxObservableImpl mailboxObservableImpl5 = (MailboxObservableImpl) ((C44875L9p) this.A00).A02;
                c46273LvP = new C46273LvP(cQLResultSet);
                mailboxObservableImpl2 = mailboxObservableImpl5;
                mailboxObservableImpl2.setResult(c46273LvP);
                return;
            case 5:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 72);
                    obj = ((C56228Ryc) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 6:
                if (map != null) {
                    l7b2 = C2S9.A00;
                    str2 = this.A01;
                    i2 = 66;
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(l7b2, map, str2, i2);
                    obj = ((L71) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 7:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 65);
                    mailboxObservableImpl = ((NsQ) this.A00).A01;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 8:
                if (map != null) {
                    l7b2 = C2S9.A00;
                    str2 = this.A01;
                    i2 = 67;
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(l7b2, map, str2, i2);
                    obj = ((L71) this.A00).A01;
                    mailboxObservableImpl = (MailboxObservableImpl) obj;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 9:
                C06D.A02(map);
                L7B l7b3 = C2S9.A00;
                boolean zA1U = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b3, map, this.A01, 17));
                map.get(l7b3.A00(16));
                MailboxObservableImpl mailboxObservableImpl6 = (MailboxObservableImpl) ((C44866L9e) this.A00).A01;
                C46749MOd c46749MOd2 = new C46749MOd();
                c46749MOd2.A00 = zA1U;
                c46749MOd = c46749MOd2;
                mailboxObservableImpl3 = mailboxObservableImpl6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46273LvP = c46749MOd;
                mailboxObservableImpl2 = mailboxObservableImpl3;
                mailboxObservableImpl2.setResult(c46273LvP);
                return;
            case 10:
                C06D.A02(map);
                L7B l7b4 = C2S9.A00;
                MailboxFeature.getNonNullNotificationValue(l7b4, map, this.A01, 17);
                map.get(l7b4.A00(16));
                MailboxObservableImpl mailboxObservableImpl7 = (MailboxObservableImpl) ((C44870L9j) this.A00).A02;
                c46273LvP = new MMZ();
                mailboxObservableImpl2 = mailboxObservableImpl7;
                mailboxObservableImpl2.setResult(c46273LvP);
                return;
            case 11:
                if (map != null) {
                    L7B l7b5 = C2S9.A00;
                    boolean zBooleanValue = ((Boolean) MailboxFeature.getNonNullNotificationValue(l7b5, map, this.A01, 9)).booleanValue();
                    map.get(l7b5.A00(8));
                    MailboxObservableImpl mailboxObservableImpl8 = (MailboxObservableImpl) ((C44866L9e) this.A00).A01;
                    c46273LvP = new C124645tt(zBooleanValue);
                    mailboxObservableImpl2 = mailboxObservableImpl8;
                    mailboxObservableImpl2.setResult(c46273LvP);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 12:
                if (map != null) {
                    L7B l7b6 = C2S9.A00;
                    Number number = (Number) MailboxFeature.getNonNullNotificationValue(l7b6, map, this.A01, 13);
                    map.get(l7b6.A00(12));
                    MailboxObservableImpl mailboxObservableImpl9 = (MailboxObservableImpl) ((C44870L9j) this.A00).A02;
                    c46273LvP = new C22547AnR(number);
                    mailboxObservableImpl2 = mailboxObservableImpl9;
                    mailboxObservableImpl2.setResult(c46273LvP);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 13:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 81);
                    obj = ((L9E) this.A00).A02;
                    mailboxObservableImpl = (MailboxObservableImpl) obj;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 14:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46260LvC.A00, map, this.A01, 0);
                obj = ((C49639Nrz) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 15:
                C06D.A02(map);
                l7b2 = C22C.A00;
                str2 = this.A01;
                i2 = 110;
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(l7b2, map, str2, i2);
                obj = ((L71) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 16:
                C06D.A02(map);
                l7b = CBR.A00;
                str = this.A01;
                i = 1;
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(l7b, map, str, i);
                obj = ((Ns8) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 17:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C140206hE.A00, map, this.A01, 1);
                mailboxObservableImpl = ((C49637Nrx) this.A00).A02;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 18:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46264LvG.A00, map, this.A01, 0);
                obj = ((NsV) this.A00).A01;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 19:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46264LvG.A00, map, this.A01, 75);
                mailboxObservableImpl = ((NsZ) this.A00).A00;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 20:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C479629e.A00, map, this.A01, 3);
                    mailboxObservableImpl = ((L7Q) this.A00).A00;
                    mailboxObservableImpl.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 21:
                C06D.A02(map);
                L7B l7b7 = C46265LvH.A00;
                boolean zA1U2 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b7, map, this.A01, 17));
                Number number2 = (Number) AbstractC22356AkH.A0n(l7b7, map, 33);
                MailboxObservableImpl mailboxObservableImpl10 = (MailboxObservableImpl) ((L7O) this.A00).A01;
                MRP mrp = new MRP();
                mrp.A01 = zA1U2;
                mrp.A00 = number2;
                c46749MOd = mrp;
                mailboxObservableImpl3 = mailboxObservableImpl10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46273LvP = c46749MOd;
                mailboxObservableImpl2 = mailboxObservableImpl3;
                mailboxObservableImpl2.setResult(c46273LvP);
                return;
            case 22:
                C06D.A02(map);
                L7B l7b8 = C46265LvH.A00;
                boolean zA1U3 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b8, map, this.A01, 17));
                List list = (List) AbstractC22356AkH.A0n(l7b8, map, 29);
                MailboxObservableImpl mailboxObservableImpl11 = (MailboxObservableImpl) ((L7O) this.A00).A01;
                MRQ mrq = new MRQ();
                mrq.A01 = zA1U3;
                mrq.A00 = list;
                c46749MOd = mrq;
                mailboxObservableImpl3 = mailboxObservableImpl11;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46273LvP = c46749MOd;
                mailboxObservableImpl2 = mailboxObservableImpl3;
                mailboxObservableImpl2.setResult(c46273LvP);
                return;
            case 23:
                A02(this, map);
                return;
            case 24:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46265LvH.A00, map, this.A01, 17);
                obj = ((NsV) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 25:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C46265LvH.A00, map, this.A01, 17);
                obj = ((Ns7) this.A00).A02;
                mailboxObservableImpl = (MailboxObservableImpl) obj;
                mailboxObservableImpl.setResult(nonNullNotificationValue);
                return;
            case 26:
                C44870L9j c44870L9j = (C44870L9j) this.A00;
                i3 = c44870L9j.A00;
                objA01 = A01(this, map, i3);
                obj2 = c44870L9j.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 27:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                NsE nsE = (NsE) this.A00;
                i3 = nsE.A00;
                objA01 = A01(this, map, i3);
                obj2 = nsE.A03;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 28:
                C49660Nsu c49660Nsu = (C49660Nsu) this.A00;
                i3 = c49660Nsu.A00;
                objA01 = A01(this, map, i3);
                obj2 = c49660Nsu.A03;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 30:
                Ns9 ns9 = (Ns9) this.A00;
                i3 = ns9.A00;
                objA01 = A01(this, map, i3);
                mailboxObservableImpl4 = ns9.A01;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 31:
                C44879L9t c44879L9t = (C44879L9t) this.A00;
                i3 = c44879L9t.A00;
                AbstractC1070851f.A05(i3);
                if (map != null) {
                    L7B l7b9 = C877146l.A00;
                    boolean zBooleanValue2 = ((Boolean) MailboxFeature.getNonNullNotificationValue(l7b9, map, this.A01, 70)).booleanValue();
                    Number number3 = (Number) map.get(l7b9.A00(71));
                    Number number4 = (Number) map.get(l7b9.A00(73));
                    map.get(l7b9.A00(49));
                    C1070751e c1070751e3 = c44879L9t.A01;
                    c5q8 = new C5Q8(number3, number4, zBooleanValue2);
                    c1070751e = c1070751e3;
                    c1070751e.setResult(c5q8);
                    AbstractC1070851f.A04(i3);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 32:
                C49641Nsb c49641Nsb = (C49641Nsb) this.A00;
                i3 = c49641Nsb.A01;
                AbstractC1070851f.A05(i3);
                C06D.A02(map);
                L7B l7b10 = C877146l.A00;
                boolean zA1U4 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b10, map, this.A01, 70));
                String str3 = (String) AbstractC22356AkH.A0n(l7b10, map, 57);
                C1070751e c1070751e4 = c49641Nsb.A02;
                MRR mrr = new MRR();
                mrr.A01 = zA1U4;
                mrr.A00 = str3;
                c5q82 = mrr;
                c1070751e2 = c1070751e4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5q8 = c5q82;
                c1070751e = c1070751e2;
                c1070751e.setResult(c5q8);
                AbstractC1070851f.A04(i3);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                NsH nsH = (NsH) this.A00;
                i3 = nsH.A00;
                objA01 = A01(this, map, i3);
                mailboxObservableImpl4 = nsH.A02;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 34:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 47:
                LAA laa = (LAA) this.A00;
                i3 = laa.A00;
                objA01 = A01(this, map, i3);
                obj2 = laa.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 51:
            case 53:
            case 57:
            default:
                Ns3 ns3 = (Ns3) this.A00;
                i3 = ns3.A00;
                objA01 = A01(this, map, i3);
                obj2 = ns3.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C49660Nsu c49660Nsu2 = (C49660Nsu) this.A00;
                i3 = c49660Nsu2.A00;
                objA01 = A01(this, map, i3);
                obj2 = c49660Nsu2.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                NsW nsW = (NsW) this.A00;
                i3 = nsW.A00;
                objA01 = A01(this, map, i3);
                mailboxObservableImpl4 = nsW.A02;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                L9P l9p = (L9P) this.A00;
                i3 = l9p.A00;
                AbstractC1070851f.A05(i3);
                if (map != null) {
                    objA01 = MailboxFeature.getNonNullNotificationValue(C877146l.A00, map, this.A01, 70);
                    mailboxObservableImpl4 = l9p.A01;
                    mailboxObservableImpl4.setResult(objA01);
                    AbstractC1070851f.A04(i3);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 44:
                NsO nsO = (NsO) this.A00;
                i3 = nsO.A00;
                objA01 = A01(this, map, i3);
                mailboxObservableImpl4 = nsO.A02;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 45:
                NsN nsN = (NsN) this.A00;
                i3 = nsN.A00;
                objA01 = A01(this, map, i3);
                obj2 = nsN.A03;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 46:
                C190828ye c190828ye = (C190828ye) this.A00;
                i3 = c190828ye.A00;
                objA01 = A01(this, map, i3);
                obj2 = c190828ye.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C190828ye c190828ye2 = (C190828ye) this.A00;
                i3 = c190828ye2.A00;
                AbstractC1070851f.A05(i3);
                if (map != null) {
                    objA01 = MailboxFeature.getNonNullNotificationValue(C877146l.A00, map, this.A01, 70);
                    obj2 = c190828ye2.A02;
                    mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                    mailboxObservableImpl4.setResult(objA01);
                    AbstractC1070851f.A04(i3);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 49:
                NsI nsI = (NsI) this.A00;
                i3 = nsI.A00;
                objA01 = A01(this, map, i3);
                mailboxObservableImpl4 = nsI.A01;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 52:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 60:
                Ns2 ns2 = (Ns2) this.A00;
                i3 = ns2.A00;
                objA01 = A01(this, map, i3);
                obj2 = ns2.A03;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 54:
                NsD nsD = (NsD) this.A00;
                i3 = nsD.A00;
                objA01 = A01(this, map, i3);
                obj2 = nsD.A03;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
            case 55:
                LAA laa2 = (LAA) this.A00;
                i3 = laa2.A00;
                AbstractC1070851f.A05(i3);
                if (map != null) {
                    objA01 = MailboxFeature.getNonNullNotificationValue(C877146l.A00, map, this.A01, 70);
                    obj2 = laa2.A02;
                    mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                    mailboxObservableImpl4.setResult(objA01);
                    AbstractC1070851f.A04(i3);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 58:
                NsJ nsJ = (NsJ) this.A00;
                i3 = nsJ.A01;
                AbstractC1070851f.A05(i3);
                C06D.A02(map);
                L7B l7b11 = C877146l.A00;
                MailboxFeature.getNonNullNotificationValue(l7b11, map, this.A01, 70);
                MailboxHealthReport mailboxHealthReport = (MailboxHealthReport) AbstractC22356AkH.A0n(l7b11, map, 0);
                C1070751e c1070751e5 = nsJ.A02;
                MPR mpr = new MPR();
                mpr.A00 = mailboxHealthReport;
                c5q82 = mpr;
                c1070751e2 = c1070751e5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5q8 = c5q82;
                c1070751e = c1070751e2;
                c1070751e.setResult(c5q8);
                AbstractC1070851f.A04(i3);
                return;
            case 59:
                NsM nsM = (NsM) this.A00;
                i3 = nsM.A00;
                objA01 = A01(this, map, i3);
                obj2 = nsM.A02;
                mailboxObservableImpl4 = (MailboxObservableImpl) obj2;
                mailboxObservableImpl4.setResult(objA01);
                AbstractC1070851f.A04(i3);
                return;
        }
    }
}
