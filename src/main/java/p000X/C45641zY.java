package p000X;

import android.content.Context;
import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.1zY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45641zY {
    public final C42281tR A00;
    public final Context A01;
    public final C45631zX A02;
    public final C45651zZ A03;
    public final C45621zW A04;
    public final C45611zV A05;

    public C45641zY(Context context, C45631zX c45631zX, C45621zW c45621zW, C42281tR c42281tR, C45611zV c45611zV) {
        C24750yX.A0G(c45611zV, 2);
        C24750yX.A0G(c42281tR, 3);
        C24750yX.A0G(c45621zW, 4);
        C24750yX.A0G(c45631zX, 5);
        this.A01 = context;
        this.A05 = c45611zV;
        this.A00 = c42281tR;
        this.A04 = c45621zW;
        this.A02 = c45631zX;
        this.A03 = (C45651zZ) C272118f.A01(67777);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C2GJ c2gj, FbUserSession fbUserSession, C45641zY c45641zY, C42301tT c42301tT) {
        C46690MLu c46690MLu;
        int columnIndex;
        String strA0i = C18P.A0i();
        C45651zZ c45651zZ = c45641zY.A03;
        Integer num = C0RG.A0Y;
        C45651zZ.A02(c45651zZ, num, num, strA0i, "from_click", c45651zZ.A02);
        C138826ep c138826ep = C138816eo.A05;
        Context context = c45641zY.A01;
        if (c138826ep.A01(context, fbUserSession)) {
            C42281tR c42281tR = c45641zY.A00;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
            if (mobileConfigUnsafeContext.Ac4(72342552233124720L)) {
                C0K4 c0k4 = c42281tR.A00;
                if (((C3BQ) c0k4.getValue()).A02.A01(34) && mobileConfigUnsafeContext.Ac4(72342552234042235L)) {
                    C24750yX.A0G(C0RG.A03, 1);
                    C3BQ c3bq = (C3BQ) c0k4.getValue();
                    C31758Es5 c31758Es5 = new C31758Es5();
                    c31758Es5.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (c3bq.A02.A01(34)) {
                        try {
                            Cursor cursorA01 = C09J.A01(c3bq.A00.getContentResolver(), c3bq.A01, String.valueOf(false), null, new String[]{"experiment12"}, null, -1015001616);
                            if (cursorA01 != null) {
                                try {
                                    if (!cursorA01.moveToNext() || (columnIndex = cursorA01.getColumnIndex("parameters")) == -1) {
                                        cursorA01.close();
                                    } else {
                                        String string = cursorA01.getString(columnIndex);
                                        cursorA01.close();
                                        if (string != null && string.length() != 0) {
                                            try {
                                                Object objA00 = C5IA.A00(OPh.A00, C5I4.A03).A00(string, HHK.A00);
                                                if (objA00 != 0) {
                                                    c31758Es5 = objA00;
                                                }
                                            } catch (IllegalArgumentException e) {
                                                c46690MLu = new C46690MLu(AbstractC10760Rg.A0Z("Failed to parse JSON response: ", string), e);
                                                c46690MLu.reason = 2;
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                            Boolean bool = c31758Es5.A00;
                            if (C18O.A1Y(bool, true) || bool == null) {
                            }
                        } catch (Throwable th) {
                            c46690MLu = new C46690MLu("Remote AppManager exception", th);
                            c46690MLu.reason = 0;
                        }
                    } else {
                        c46690MLu = new C46690MLu("AppManager does not support cross-universe experimentation");
                        c46690MLu.reason = 1;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c46690MLu;
                }
                C3SH c3sh = new C3SH();
                c3sh.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c138826ep.A00(context, C18N.A0G(), fbUserSession, c3sh).A00(fbUserSession, new C34415GQg(MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, c2gj.name(), "fb_button", ((C4C0) c42301tT).A00.A01, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "m4a_fb_button", "", ""))) {
                    c45651zZ.A06();
                    return;
                }
            }
        }
        C45621zW c45621zW = c45641zY.A04;
        C42271tO c42271tO = ((C4C0) c42301tT).A00;
        if (c42271tO.A00 > 0) {
            ((EDC) C273418w.A0D(c45621zW.A01)).A01(c2gj, C2GH.FB_ENTRY_POINT, c42271tO);
        }
        C3F1.A00.A00(context, fbUserSession, c45641zY.A02, c45641zY.A00, c45641zY.A05, c42301tT, num, strA0i);
    }

    public final C45911zz A01(C42301tT c42301tT) {
        C42301tT c42301tT2 = c42301tT;
        C24750yX.A0G(c42301tT, 1);
        Context context = this.A01;
        String string = context.getString(2132022452);
        if (string == null) {
            C2N6.A07(string, "contentDescription");
            throw C0RU.createAndThrow();
        }
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0J;
        C45901zy c45901zyA00 = AbstractC45891zx.A00(((C45761zk) C272118f.A01(16710)).A0B(enumC34131dQ, EnumC45771zl.SIZE_32, ((MigColorScheme) AbstractC272018e.A08(context, null, 66203)).B7P()), 22, -1, Integer.MIN_VALUE, Integer.MIN_VALUE);
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229383522970L) && !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229384112799L)) {
            c42301tT2 = null;
        }
        return new C45911zz(null, null, c45901zyA00, null, c42301tT2, null, string, "FacebookButton");
    }

    public final void A02(C2GJ c2gj, C42301tT c42301tT) {
        C24750yX.A0G(c42301tT, 1);
        C45621zW c45621zW = this.A04;
        ((C2GA) c45621zW.A00.A00.get()).A01(c2gj, C2GH.FB_ENTRY_POINT, ((C4C0) c42301tT).A00);
    }
}
