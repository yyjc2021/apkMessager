package p000X;

import android.net.Uri;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.util.NotificationScope;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rys */
/* loaded from: classes11.dex */
public final class C56243Rys implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f3261$t;
    public final Object A00;
    public final String A01;

    @NeverInline
    public C56243Rys(String str, Object obj, int i) {
        this.f3261$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @NeverInline
    public static NotificationScope A00(C41651s1 c41651s1, Object obj, String str, int i) {
        return c41651s1.A00(new C56243Rys(str, obj, i), str);
    }

    public static void A01(Object obj, Map map) {
        C56243Rys c56243Rys = (C56243Rys) obj;
        C06D.A02(map);
        L7B l7b = C1290766h.A00;
        boolean zA1U = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b, map, c56243Rys.A01, 15));
        Uri uri = (Uri) AbstractC22356AkH.A0n(l7b, map, 16);
        map.get(l7b.A00(14));
        map.get(l7b.A00(13));
        Number number = (Number) AbstractC22356AkH.A0n(l7b, map, 12);
        MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) ((C22493AmX) c56243Rys.A00).A02;
        Sg9 sg9 = new Sg9();
        sg9.A02 = zA1U;
        sg9.A00 = uri;
        sg9.A01 = number;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mailboxObservableImpl.setResult(sg9);
    }

    public static void A02(Object obj, Map map) {
        C56243Rys c56243Rys = (C56243Rys) obj;
        C06D.A02(map);
        L7B l7b = C1290766h.A00;
        boolean zA1U = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b, map, c56243Rys.A01, 7));
        Number number = (Number) AbstractC22356AkH.A0n(l7b, map, 5);
        String str = (String) AbstractC22356AkH.A0n(l7b, map, 6);
        String str2 = (String) AbstractC22356AkH.A0n(l7b, map, 8);
        MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) ((C59114TiR) c56243Rys.A00).A01;
        C52583Ppq c52583Ppq = new C52583Ppq();
        c52583Ppq.A03 = zA1U;
        c52583Ppq.A00 = number;
        c52583Ppq.A01 = str;
        c52583Ppq.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mailboxObservableImpl.setResult(c52583Ppq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        MailboxObservableImpl mailboxObservableImpl;
        Object c99384kb;
        MailboxObservableImpl mailboxObservableImpl2;
        Sg6 sg6;
        Object nonNullNotificationValue;
        Object obj;
        MailboxObservableImpl mailboxObservableImpl3;
        switch (this.f3261$t) {
            case 0:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C1XD.A00, map, this.A01, 21);
                obj = ((C56235Ryj) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 1:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C1XD.A00, map, this.A01, 24);
                mailboxObservableImpl3 = ((C58993TgQ) this.A00).A01;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 2:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C1XD.A00, map, this.A01, 1);
                obj = ((C56235Ryj) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 3:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C99364kY.A00, map, this.A01, 0);
                obj = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 4:
                C06D.A02(map);
                L7B l7b = C99364kY.A00;
                String str = this.A01;
                boolean zA1U = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b, map, str, 17));
                boolean zA1U2 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b, map, str, 19));
                Number number = (Number) MailboxFeature.getNonNullNotificationValue(l7b, map, str, 18);
                MailboxObservableImpl mailboxObservableImpl4 = (MailboxObservableImpl) ((C56257Rz9) this.A00).A01;
                Sg6 sg62 = new Sg6();
                sg62.A01 = zA1U;
                sg62.A02 = zA1U2;
                sg62.A00 = number;
                sg6 = sg62;
                mailboxObservableImpl2 = mailboxObservableImpl4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c99384kb = sg6;
                mailboxObservableImpl = mailboxObservableImpl2;
                mailboxObservableImpl.setResult(c99384kb);
                return;
            case 5:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C99364kY.A00, map, this.A01, 4);
                obj = ((C56253Rz5) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 6:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C99364kY.A00, map, this.A01, 2);
                obj = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 7:
                C06D.A02(map);
                L7B l7b2 = C99364kY.A00;
                String str2 = this.A01;
                boolean zA1U3 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b2, map, str2, 21));
                boolean zA1U4 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b2, map, str2, 23));
                Number number2 = (Number) MailboxFeature.getNonNullNotificationValue(l7b2, map, str2, 22);
                MailboxObservableImpl mailboxObservableImpl5 = (MailboxObservableImpl) ((C56257Rz9) this.A00).A01;
                Sg7 sg7 = new Sg7();
                sg7.A01 = zA1U3;
                sg7.A02 = zA1U4;
                sg7.A00 = number2;
                sg6 = sg7;
                mailboxObservableImpl2 = mailboxObservableImpl5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c99384kb = sg6;
                mailboxObservableImpl = mailboxObservableImpl2;
                mailboxObservableImpl.setResult(c99384kb);
                return;
            case 8:
                if (map != null) {
                    L7B l7b3 = C99364kY.A00;
                    String str3 = this.A01;
                    boolean zBooleanValue = ((Boolean) MailboxFeature.getNonNullNotificationValue(l7b3, map, str3, 9)).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) MailboxFeature.getNonNullNotificationValue(l7b3, map, str3, 7)).booleanValue();
                    Number number3 = (Number) MailboxFeature.getNonNullNotificationValue(l7b3, map, str3, 6);
                    MailboxObservableImpl mailboxObservableImpl6 = (MailboxObservableImpl) ((C56234Ryi) this.A00).A01;
                    c99384kb = new C99384kb(number3, zBooleanValue, zBooleanValue2);
                    mailboxObservableImpl = mailboxObservableImpl6;
                    mailboxObservableImpl.setResult(c99384kb);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 9:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C99364kY.A00, map, this.A01, 27);
                obj = ((C56253Rz5) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 10:
                A01(this, map);
                return;
            case 11:
                A02(this, map);
                return;
            case 12:
                C06D.A02(map);
                L7B l7b4 = C1290766h.A00;
                String str4 = this.A01;
                boolean zA1U5 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b4, map, str4, 11));
                String str5 = (String) AbstractC22356AkH.A0n(l7b4, map, 9);
                Number number4 = (Number) MailboxFeature.getNonNullNotificationValue(l7b4, map, str4, 10);
                MailboxObservableImpl mailboxObservableImpl7 = (MailboxObservableImpl) ((DTO) this.A00).A03;
                Sg8 sg8 = new Sg8();
                sg8.A02 = zA1U5;
                sg8.A01 = str5;
                sg8.A00 = number4;
                sg6 = sg8;
                mailboxObservableImpl2 = mailboxObservableImpl7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c99384kb = sg6;
                mailboxObservableImpl = mailboxObservableImpl2;
                mailboxObservableImpl.setResult(c99384kb);
                return;
            case 13:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C50G.A00, map, this.A01, 2);
                obj = ((C56257Rz9) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 14:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C50G.A00, map, this.A01, 3);
                    obj = ((C56270RzM) this.A00).A01;
                    mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                    mailboxObservableImpl3.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 15:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(CBS.A00, map, this.A01, 1);
                obj = ((C56323S0r) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 16:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 121);
                mailboxObservableImpl3 = ((C58996TgT) this.A00).A02;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 17:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 2);
                obj = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 18:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 119);
                obj = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 19:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 83);
                obj = ((C56241Ryq) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 20:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 41);
                mailboxObservableImpl3 = ((C59043ThI) this.A00).A01;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 21:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 45);
                obj = ((C56235Ryj) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 22:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 106);
                obj = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 23:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 109);
                obj = ((C56234Ryi) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 24:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 42);
                obj = ((C56253Rz5) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 25:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 44);
                obj = ((C56228Ryc) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 26:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 43);
                obj = ((Th8) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 27:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 112);
                obj = ((S0X) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 28:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 70);
                obj = ((C56235Ryj) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 29:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 76);
                obj = ((C56253Rz5) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 30:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 99);
                obj = ((C56232Ryg) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 31:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 72);
                obj = ((C56235Ryj) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 32:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 68);
                obj = ((C56272RzO) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 105);
                obj = ((C56235Ryj) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 34:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 111);
                mailboxObservableImpl3 = ((C59089Ti2) this.A00).A01;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 103);
                obj = ((C56235Ryj) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 36:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 41);
                mailboxObservableImpl3 = ((C59099TiC) this.A00).A01;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, 35);
                    obj = ((C56235Ryj) this.A00).A02;
                    mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                    mailboxObservableImpl3.setResult(nonNullNotificationValue);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C56577SIr.A00, map, this.A01, 0);
                mailboxObservableImpl3 = ((C59094Ti7) this.A00).A05;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C06D.A02(map);
                L7B l7b5 = C56579SIt.A00;
                Uri uri = (Uri) AbstractC22356AkH.A0n(l7b5, map, 6);
                MsysError msysError = (MsysError) AbstractC22356AkH.A0n(l7b5, map, 3);
                Number number5 = (Number) MailboxFeature.getNonNullNotificationValue(l7b5, map, this.A01, 5);
                MailboxFutureImpl mailboxFutureImpl = ((C56312S0g) this.A00).A05;
                SgF sgF = new SgF();
                sgF.A00 = uri;
                sgF.A01 = msysError;
                sgF.A02 = number5;
                sg6 = sgF;
                mailboxObservableImpl2 = mailboxFutureImpl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c99384kb = sg6;
                mailboxObservableImpl = mailboxObservableImpl2;
                mailboxObservableImpl.setResult(c99384kb);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C06D.A02(map);
                L7B l7b6 = C56579SIt.A00;
                boolean zA1U6 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b6, map, this.A01, 2));
                MsysError msysError2 = (MsysError) AbstractC22356AkH.A0n(l7b6, map, 0);
                MailboxObservableImpl mailboxObservableImpl8 = (MailboxObservableImpl) ((S0X) this.A00).A01;
                Sf4 sf4 = new Sf4();
                sf4.A01 = zA1U6;
                sf4.A00 = msysError2;
                sg6 = sf4;
                mailboxObservableImpl2 = mailboxObservableImpl8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c99384kb = sg6;
                mailboxObservableImpl = mailboxObservableImpl2;
                mailboxObservableImpl.setResult(c99384kb);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C56580SIu.A00, map, this.A01, 3);
                obj = ((C59056ThV) this.A00).A01;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C56317S0l c56317S0l = (C56317S0l) this.A00;
                int i = c56317S0l.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                ((MailboxObservableImpl) c56317S0l.A03).setResult(MailboxFeature.getNonNullNotificationValue(C877146l.A00, map, this.A01, 70));
                AbstractC1070851f.A04(i);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C5LI.A00, map, this.A01, 5);
                obj = ((C56253Rz5) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            case 44:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C5LI.A00, map, this.A01, 0);
                obj = ((DTB) this.A00).A02;
                mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
            default:
                C06D.A02(map);
                nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C5LI.A00, map, this.A01, 7);
                mailboxObservableImpl3 = ((C59059ThY) this.A00).A00;
                mailboxObservableImpl3.setResult(nonNullNotificationValue);
                return;
        }
    }
}
