package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.bondi.lite.staticaction.BookmarkStaticAction$IsUrlSavedCallbackHandler;
import com.facebook.orca.R$drawable.C01892;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N2a {
    public final Context A00;
    public final Intent A01;
    public final Bundle A02;
    public final FbUserSession A03;
    public final IabCommonTrait A04;
    public final NOT A05;
    public final OZQ A06;
    public final C47661Mm7 A07;
    public final InterfaceC50561OYr A08;
    public final InterfaceC50550OYb A09;
    public final String A0A;
    public final C0K4 A0B;
    public final MTM A0C;
    public final Map A0D;

    public N2a(Context context, Intent intent, Bundle bundle, FbUserSession fbUserSession, IabCommonTrait iabCommonTrait, MTM mtm, OZQ ozq, C47661Mm7 c47661Mm7, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, String str) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A00 = context;
        this.A06 = ozq;
        this.A08 = interfaceC50561OYr;
        this.A09 = interfaceC50550OYb;
        this.A01 = intent;
        this.A02 = bundle;
        this.A0A = str;
        this.A07 = c47661Mm7;
        this.A04 = iabCommonTrait;
        this.A0C = mtm;
        this.A05 = NOT.A00();
        this.A0B = AnonymousClass016.A00(C0RG.A0C, new L72(this, 31));
        this.A0D = new EnumMap(EnumC46584MGr.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC44638Kzx A00(FbUserSession fbUserSession, EnumC46584MGr enumC46584MGr) {
        Integer num;
        C49083NgE c49083NgE;
        Object c49087NgJ;
        Ng6 ng6;
        C49079NgA c49079NgA;
        Ng6 ng62;
        C24750yX.A0Q(0, fbUserSession, enumC46584MGr);
        Map map = this.A0D;
        InterfaceC44638Kzx interfaceC44638Kzx = (InterfaceC44638Kzx) map.get(enumC46584MGr);
        if (interfaceC44638Kzx != null) {
            return interfaceC44638Kzx;
        }
        switch (enumC46584MGr.ordinal()) {
            case 0:
                String str = this.A0A;
                C49091NgN c49091NgN = new C49091NgN();
                c49091NgN.A00 = fbUserSession;
                c49091NgN.A02 = C273318u.A00(131975);
                C45041LLj c45041LLj = new C45041LLj();
                c45041LLj.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49091NgN.A01 = c45041LLj;
                c49079NgA = c49091NgN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 1:
                OZQ ozq = this.A06;
                InterfaceC50550OYb interfaceC50550OYb = this.A09;
                Ng6 ng63 = new Ng6();
                ng63.A00 = ozq;
                ng63.A01 = interfaceC50550OYb;
                ng62 = ng63;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ng6 = ng62;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 2:
                OZQ ozq2 = this.A06;
                InterfaceC50561OYr interfaceC50561OYr = this.A08;
                C49076Ng7 c49076Ng7 = new C49076Ng7();
                c49076Ng7.A01 = ozq2;
                c49076Ng7.A02 = interfaceC50561OYr;
                c49076Ng7.A00 = C01892.fb_ic_cross_filled_24;
                c49079NgA = c49076Ng7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 3:
                OZQ ozq3 = this.A06;
                InterfaceC50550OYb interfaceC50550OYb2 = this.A09;
                C49077Ng8 c49077Ng8 = new C49077Ng8();
                c49077Ng8.A00 = ozq3;
                c49077Ng8.A01 = interfaceC50550OYb2;
                ng62 = c49077Ng8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ng6 = ng62;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 4:
                InterfaceC50561OYr interfaceC50561OYr2 = this.A08;
                C49071Ng1 c49071Ng1 = new C49071Ng1();
                c49071Ng1.A00 = interfaceC50561OYr2;
                c49079NgA = c49071Ng1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 5:
            case 6:
                String str2 = this.A0A;
                boolean z = enumC46584MGr == EnumC46584MGr.A0B;
                C49073Ng3 c49073Ng3 = new C49073Ng3();
                c49073Ng3.A00 = str2;
                c49073Ng3.A01 = z;
                c49083NgE = c49073Ng3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49083NgE;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 7:
                FbUserSession fbUserSession2 = this.A03;
                OZQ ozq4 = this.A06;
                InterfaceC50550OYb interfaceC50550OYb3 = this.A09;
                NOT not = this.A05;
                Intent intent = this.A01;
                String stringExtra = intent.getStringExtra("click_id");
                boolean booleanExtra = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", false);
                String stringExtra2 = intent.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS");
                C49084NgF c49084NgF = new C49084NgF();
                c49084NgF.A00 = fbUserSession2;
                c49084NgF.A02 = ozq4;
                c49084NgF.A03 = interfaceC50550OYb3;
                c49084NgF.A01 = not;
                c49084NgF.A05 = stringExtra;
                c49084NgF.A07 = booleanExtra;
                c49084NgF.A06 = stringExtra2;
                c49084NgF.A04 = C273518x.A00(99466);
                ng62 = c49084NgF;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ng6 = ng62;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 8:
                OZQ ozq5 = this.A06;
                InterfaceC50550OYb interfaceC50550OYb4 = this.A09;
                C49074Ng4 c49074Ng4 = new C49074Ng4();
                c49074Ng4.A00 = ozq5;
                c49074Ng4.A01 = interfaceC50550OYb4;
                c49079NgA = c49074Ng4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 9:
                c49087NgJ = new C49092NgO();
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 10:
                String str3 = this.A0A;
                String strA0k = C18O.A0k(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36883912123418088L);
                Integer[] numArrA00 = C0RG.A00(2);
                int length = numArrA00.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        num = numArrA00[i];
                        if (!(1 - num.intValue() != 0 ? "ICON_WITH_NUMBER" : "ICON_STACKED").equals(strA0k)) {
                            i++;
                        }
                    } else {
                        num = C0RG.A00;
                    }
                }
                OZQ ozq6 = this.A06;
                NOT not2 = this.A05;
                Bundle bundle = this.A02;
                LLK llk = (LLK) this.A08;
                LAp lAp = new LAp(llk, 2);
                String strA0Q = llk.A0Q();
                if (strA0Q != null) {
                    boolean z2 = strA0Q.isEmpty() ? false : true;
                    C49090NgM c49090NgM = new C49090NgM();
                    c49090NgM.A05 = str3;
                    c49090NgM.A04 = num;
                    c49090NgM.A02 = ozq6;
                    c49090NgM.A01 = not2;
                    c49090NgM.A00 = bundle;
                    c49090NgM.A07 = lAp;
                    c49090NgM.A08 = z2;
                    c49090NgM.A06 = AnonymousClass001.A0w();
                    c49090NgM.A03 = new C49103NgZ(19791876, 0);
                    c49079NgA = c49090NgM;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c49087NgJ = c49079NgA;
                    ng6 = (InterfaceC44638Kzx) c49087NgJ;
                }
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 11:
                String str4 = this.A0A;
                OZQ ozq7 = this.A06;
                InterfaceC50550OYb interfaceC50550OYb5 = this.A09;
                NOT not3 = this.A05;
                Bundle bundle2 = this.A02;
                IabCommonTrait iabCommonTrait = this.A04;
                Context context = this.A00;
                C49085NgG c49085NgG = new C49085NgG();
                c49085NgG.A02 = fbUserSession;
                c49085NgG.A08 = str4;
                c49085NgG.A05 = ozq7;
                c49085NgG.A06 = interfaceC50550OYb5;
                c49085NgG.A04 = not3;
                c49085NgG.A01 = bundle2;
                c49085NgG.A03 = iabCommonTrait;
                c49085NgG.A00 = context;
                c49085NgG.A07 = C273518x.A00(99466);
                c49079NgA = c49085NgG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 12:
                OZQ ozq8 = this.A06;
                InterfaceC50550OYb interfaceC50550OYb6 = this.A09;
                NOT not4 = this.A05;
                InterfaceC50561OYr interfaceC50561OYr3 = this.A08;
                Bundle bundle3 = this.A02;
                C49089NgL c49089NgL = new C49089NgL();
                c49089NgL.A05 = interfaceC50550OYb6;
                c49089NgL.A03 = ozq8;
                c49089NgL.A04 = interfaceC50561OYr3;
                c49089NgL.A02 = not4;
                c49089NgL.A00 = bundle3;
                c49089NgL.A01 = new BookmarkStaticAction$IsUrlSavedCallbackHandler(c49089NgL);
                c49089NgL.A06 = AnonymousClass001.A0x();
                c49079NgA = c49089NgL;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 13:
                OZQ ozq9 = this.A06;
                NOT not5 = this.A05;
                Bundle bundle4 = this.A02;
                C49081NgC c49081NgC = new C49081NgC();
                c49081NgC.A02 = ozq9;
                c49081NgC.A01 = not5;
                c49081NgC.A00 = bundle4;
                Map mapA0x = C18O.A0x("action", "OPEN_SAVED_LINKS");
                C24750yX.A0K(mapA0x, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
                c49081NgC.A03 = C07260Aa.A02(mapA0x);
                c49079NgA = c49081NgC;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 14:
            case 15:
                String str5 = this.A0A;
                C48333MzT c48333MzT = (C48333MzT) this.A0B.getValue();
                InterfaceC50550OYb interfaceC50550OYb7 = this.A09;
                NOT not6 = this.A05;
                boolean zA1W = C18O.A1W(enumC46584MGr, EnumC46584MGr.A0G);
                Bundle bundle5 = this.A02;
                Context context2 = this.A00;
                C24750yX.A0G(c48333MzT, 2);
                C49083NgE c49083NgE2 = new C49083NgE();
                c49083NgE2.A05 = str5;
                c49083NgE2.A03 = c48333MzT;
                c49083NgE2.A04 = interfaceC50550OYb7;
                c49083NgE2.A02 = not6;
                c49083NgE2.A06 = zA1W;
                c49083NgE2.A01 = bundle5;
                c49083NgE2.A00 = context2;
                c49083NgE = c49083NgE2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49083NgE;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 16:
                c49087NgJ = new C49087NgJ();
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 17:
                OZQ ozq10 = this.A06;
                InterfaceC50550OYb interfaceC50550OYb8 = this.A09;
                C49072Ng2 c49072Ng2 = new C49072Ng2();
                c49072Ng2.A00 = ozq10;
                c49072Ng2.A01 = interfaceC50550OYb8;
                c49079NgA = c49072Ng2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 18:
                IabCommonTrait iabCommonTrait2 = this.A04;
                OZQ ozq11 = this.A06;
                InterfaceC50561OYr interfaceC50561OYr4 = this.A08;
                InterfaceC50550OYb interfaceC50550OYb9 = this.A09;
                List list = AbstractC48714NMp.A00;
                NOT not7 = this.A05;
                Bundle bundle6 = this.A02;
                Context context3 = this.A00;
                Intent intent2 = this.A01;
                context3.getPackageManager().resolveActivity(intent2, 65536);
                String stringExtra3 = intent2.getStringExtra("click_id");
                boolean booleanExtra2 = intent2.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", false);
                String stringExtra4 = intent2.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS");
                String stringExtra5 = intent2.getStringExtra("BrowserLiteIntent.OPEN_WITH_URL");
                String stringExtra6 = intent2.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_APP_SURFACE");
                String stringExtra7 = intent2.getStringExtra("extra_app_name");
                NgI ngI = new NgI();
                ngI.A05 = interfaceC50561OYr4;
                ngI.A06 = interfaceC50550OYb9;
                ngI.A03 = not7;
                ngI.A00 = bundle6;
                ngI.A04 = ozq11;
                ngI.A0C = stringExtra4;
                ngI.A0D = booleanExtra2;
                ngI.A0B = stringExtra3;
                ngI.A08 = stringExtra5;
                ngI.A0A = stringExtra6;
                ngI.A09 = stringExtra7;
                ngI.A01 = fbUserSession;
                ngI.A02 = iabCommonTrait2;
                ngI.A07 = C273518x.A00(99466);
                c49079NgA = ngI;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 19:
                OZQ ozq12 = this.A06;
                InterfaceC50561OYr interfaceC50561OYr5 = this.A08;
                InterfaceC50550OYb interfaceC50550OYb10 = this.A09;
                NOT not8 = this.A05;
                Bundle bundle7 = this.A02;
                C49082NgD c49082NgD = new C49082NgD();
                c49082NgD.A02 = ozq12;
                c49082NgD.A03 = interfaceC50561OYr5;
                c49082NgD.A04 = interfaceC50550OYb10;
                c49082NgD.A01 = not8;
                c49082NgD.A00 = bundle7;
                c49079NgA = c49082NgD;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 20:
                OZQ ozq13 = this.A06;
                InterfaceC50561OYr interfaceC50561OYr6 = this.A08;
                C49080NgB c49080NgB = new C49080NgB();
                c49080NgB.A00 = ozq13;
                c49080NgB.A01 = interfaceC50561OYr6;
                c49080NgB.A02 = C0RG.A00;
                c49079NgA = c49080NgB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 21:
                OZQ ozq14 = this.A06;
                InterfaceC50550OYb interfaceC50550OYb11 = this.A09;
                C49075Ng5 c49075Ng5 = new C49075Ng5();
                c49075Ng5.A00 = ozq14;
                c49075Ng5.A01 = interfaceC50550OYb11;
                c49079NgA = c49075Ng5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 22:
                OZQ ozq15 = this.A06;
                NOT not9 = this.A05;
                Bundle bundle8 = this.A02;
                C49078Ng9 c49078Ng9 = new C49078Ng9();
                c49078Ng9.A02 = ozq15;
                c49078Ng9.A01 = not9;
                c49078Ng9.A00 = bundle8;
                c49079NgA = c49078Ng9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            case 23:
                C47661Mm7 c47661Mm7 = this.A07;
                String str6 = this.A0A;
                C49079NgA c49079NgA2 = new C49079NgA();
                c49079NgA2.A00 = c47661Mm7;
                c49079NgA2.A01 = str6;
                c49079NgA = c49079NgA2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49087NgJ = c49079NgA;
                ng6 = (InterfaceC44638Kzx) c49087NgJ;
                map.put(enumC46584MGr, ng6);
                return ng6;
            default:
                throw C18N.A16();
        }
    }

    public final ArrayList A01(FbUserSession fbUserSession, List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(fbUserSession);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA19.add(A00(fbUserSession, (EnumC46584MGr) it.next()));
        }
        return arrayListA19;
    }
}
