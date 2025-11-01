package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserIdentifier;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GK1 {
    public final C273418w A01 = C273318u.A00(99449);
    public final C273418w A02 = ECG.A0L();
    public final C273418w A00 = AbstractC22354AkF.A0G();

    private final String A00(Context context) {
        if (!C18N.A1X(C273418w.A09(this.A02), 36323869862482703L)) {
            return "";
        }
        Resources resources = context.getResources();
        return AbstractC10760Rg.A0M(resources != null ? AbstractC93744aC.A0l(resources, AbstractC22360AkL.A0q(context), 2132030921) : null, ' ');
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0120 A[PHI: r1
      0x0120: PHI (r1v12 boolean) = (r1v6 boolean), (r1v13 boolean) binds: [B:68:0x0090, B:66:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Context context, FbUserSession fbUserSession, User user, String str) {
        String strA0e;
        boolean z;
        String str2;
        String strA00 = str;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(context, user);
        UserIdentifier userIdentifier = user.A0l;
        UserFbidIdentifier userFbidIdentifier = userIdentifier instanceof UserFbidIdentifier ? (UserFbidIdentifier) userIdentifier : null;
        String str3 = userFbidIdentifier != null ? userFbidIdentifier.A00 : null;
        if (str3 == null) {
            str3 = "";
        }
        boolean zA0B = user.A0B();
        if (!zA0B || AbstractC22357AkI.A0P(this.A00).A1T(str3)) {
            strA0e = null;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("https://");
            C0M4 c0m4 = this.A02.A00;
            sbA0k.append(C18O.A0k(C1CO.A09(c0m4), 36886819815687869L));
            sbA0k.append('/');
            sbA0k.append(user.A17);
            strA0e = AnonymousClass001.A0e(C18N.A1X(C1CO.A09(c0m4), 36323869862417166L) ? "?is_ai=1" : "", sbA0k);
        }
        String str4 = user.A17;
        C2N6.A07(str4, "sharedContactId");
        if (str == null) {
            strA00 = ((C34117G7p) C273418w.A0D(this.A01)).A00(user);
        }
        String strA0z = AbstractC22353AkE.A0z(user);
        String strA06 = user.A06();
        if (zA0B) {
            z = true;
            if (!user.A04) {
                z = false;
                str2 = !zA0B ? null : user.A1K;
            }
        }
        String strA002 = A00(context);
        ContactShareModel contactShareModel = new ContactShareModel();
        contactShareModel.A00 = str2;
        contactShareModel.A01 = strA00;
        contactShareModel.A02 = strA0z;
        contactShareModel.A07 = zA0B;
        contactShareModel.A08 = z;
        contactShareModel.A03 = strA002;
        contactShareModel.A04 = strA06;
        contactShareModel.A05 = strA0e;
        C2N6.A07(str4, "sharedContactId");
        contactShareModel.A06 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("contact_share");
        String strA0Z = strA0e != null ? AbstractC10760Rg.A0Z(A00(context), strA0e) : null;
        ContactShareIntentModel contactShareIntentModel = new ContactShareIntentModel();
        contactShareIntentModel.A01 = contactShareModel;
        contactShareIntentModel.A00 = navigationTriggerA03;
        contactShareIntentModel.A02 = strA0Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("ShareType", "ShareType.contactShareType");
        intentA03.putExtra("extra_share_model", contactShareIntentModel);
        if (zA0B) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A02);
            C1BN.A09();
            intentA03.putExtra("extra_share_to_facebook_options_config", C18N.A1X(C1CO.A08(), 36323869862155019L));
            intentA03.putExtra("extra_sharable_link_options_config", C18N.A1X(C1CO.A09(c0m4A0I), 36323869862220556L));
        }
        AbstractC10200Or.A09(context, ((C32911Fee) AbstractC272018e.A07(context, 100013)).A00(context, intentA03, fbUserSession, false));
    }
}
