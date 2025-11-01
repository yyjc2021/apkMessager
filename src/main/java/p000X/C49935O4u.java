package p000X;

import android.content.Intent;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.auth.credentials.DBLLocalAuthCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.nativepagereply.notification.directreply.PageMessageNotificationDirectReplyIntentHandler;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49935O4u implements C4LW {

    /* renamed from: $t */
    public final int f3003$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C49935O4u(Object obj, Object obj2, String str, String str2, String str3, int i) {
        this.f3003$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
        this.A04 = str2;
        this.A03 = str3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f3003$t != 0) {
            C24750yX.A0G(th, 0);
            C18960nH.A0H("PageMessageNotificationDirectReplyIntentHandler", "Fetch new access token failed", th);
            PageMessageNotificationDirectReplyIntentHandler pageMessageNotificationDirectReplyIntentHandler = (PageMessageNotificationDirectReplyIntentHandler) this.A01;
            String str = this.A02;
            Intent intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(62));
            intentA08.putExtra("action", str);
            intentA08.putExtra(AbstractC76793hO.A00(183), false);
            ((C49Y) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A06)).Cur(intentA08);
            return;
        }
        C24750yX.A0G(th, 0);
        NFx nFx = (NFx) C273418w.A0D(((C48367N0k) this.A01).A00);
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        String str2 = this.A04;
        String str3 = this.A03;
        String message = th.getMessage();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, String.valueOf(str3));
        AbstractC93744aC.A1P("isSuccess", false, linkedHashMapA10);
        if (message == null) {
            message = "";
        }
        linkedHashMapA10.put("errorMessage", message);
        NFx.A00(fbUserSession, nFx, C0RG.A02, str2, linkedHashMapA10);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object obj2;
        HT4 ht4;
        TreeJNI treeJNIA0L;
        if (this.f3003$t != 0) {
            PageMessageNotificationDirectReplyIntentHandler pageMessageNotificationDirectReplyIntentHandler = (PageMessageNotificationDirectReplyIntentHandler) this.A01;
            String str = this.A03;
            String str2 = this.A04;
            String str3 = this.A02;
            Intent intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(62));
            intentA08.putExtra("page_id", str);
            intentA08.putExtra("sender_id", str2);
            intentA08.putExtra("action", str3);
            intentA08.putExtra("retry", true);
            ((C49Y) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A06)).Cur(intentA08);
            return;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        C48367N0k c48367N0k = (C48367N0k) this.A01;
        ViewerContext viewerContextA0C = AbstractC44813L6s.A0C(c48367N0k.A04);
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        String str4 = this.A02;
        if (!C24750yX.areEqual(viewerContextA0C, ViewerContext.A01) && abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null && (ht4 = (HT4) obj2) != null && ht4.A0L(-1135362976, C45509Lf6.class, 544257656) != null && (treeJNIA0L = ht4.A0L(-1135362976, C45509Lf6.class, 544257656)) != null && treeJNIA0L.getBooleanValue(847815027)) {
            int iAtr = C273418w.A0B(c48367N0k.A03).Atr(C1YC.A0J, 3);
            DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister = (DeviceBasedLoginSessionPersister) C273418w.A0D(c48367N0k.A02);
            String str5 = viewerContextA0C.mUserId;
            String str6 = viewerContextA0C.mAuthToken;
            String str7 = viewerContextA0C.mSessionCookiesString;
            String str8 = viewerContextA0C.mSessionSecret;
            String str9 = viewerContextA0C.mSessionKey;
            String str10 = viewerContextA0C.mUsername;
            String str11 = viewerContextA0C.A00;
            DBLLocalAuthCredentials dBLLocalAuthCredentials = new DBLLocalAuthCredentials();
            dBLLocalAuthCredentials.uid = str5;
            dBLLocalAuthCredentials.accessToken = str6;
            dBLLocalAuthCredentials.sessionCookieString = str7;
            dBLLocalAuthCredentials.secret = str8;
            dBLLocalAuthCredentials.sessionKey = str9;
            dBLLocalAuthCredentials.username = str10;
            dBLLocalAuthCredentials.machineId = str4;
            dBLLocalAuthCredentials.confirmationStatus = iAtr;
            dBLLocalAuthCredentials.analyticsClaim = str11;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA00 = C18M.A00(1203);
            ((C103824tL) deviceBasedLoginSessionPersister.A04.get()).A01(((InterfaceC76423fI) deviceBasedLoginSessionPersister.A03.get()).Csg(dBLLocalAuthCredentials.uid), dBLLocalAuthCredentials);
            C06F c06fA0E = C18O.A0E((C056302e) deviceBasedLoginSessionPersister.A08.get(), AbstractC10760Rg.A0k(strA00, "_", dBLLocalAuthCredentials.uid));
            c06fA0E.A06();
            try {
                c06fA0E.A0A("credentials", ((C47P) deviceBasedLoginSessionPersister.A09.get()).A0T(dBLLocalAuthCredentials));
                c06fA0E.A09("persisted_ts", C18P.A0D(deviceBasedLoginSessionPersister.A02));
                c06fA0E.A0D();
            } catch (IOException e) {
                C18N.A0I(deviceBasedLoginSessionPersister.A05).softReport(C18M.A00(702), "Unable to save localauth credentials", e);
            }
        }
        NFx nFx = (NFx) C273418w.A0D(c48367N0k.A00);
        String str12 = this.A04;
        String str13 = this.A03;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, String.valueOf(str13));
        AbstractC93744aC.A1P("isSuccess", true, linkedHashMapA10);
        linkedHashMapA10.put("errorMessage", "");
        NFx.A00(fbUserSession, nFx, C0RG.A02, str12, linkedHashMapA10);
    }
}
