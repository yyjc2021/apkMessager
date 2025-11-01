package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.credentials.SessionCookie;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.common.util.TriState;
import com.facebook.ipc.model.FacebookUser;
import com.facebook.ipc.model.FacebookUserCoverPhoto;
import com.facebook.katana.model.FacebookSessionInfo;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import java.io.IOException;
import java.util.List;

/* renamed from: X.43D */
/* loaded from: classes3.dex */
public final class C43D implements C45X {
    public final C273418w A04 = C273518x.A00(65648);
    public final C273418w A01 = C273518x.A00(67732);
    public final C273418w A00 = C273518x.A00(65727);
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A05 = C273518x.A00(98421);
    public final C273418w A06 = C273318u.A00(32928);
    public final C273418w A03 = C273518x.A00(32916);

    private final void A00() {
        C48c c48cEdit = ((FbSharedPreferences) this.A02.A00.get()).edit();
        C4JC c4jcA06 = AbstractC29191Ia.A1O.A06("active_session_info");
        C24750yX.A0C(c4jcA06);
        c48cEdit.Co4((C28051Cd) c4jcA06);
        c48cEdit.commit();
        ((C62982t8) this.A03.A00.get()).get().delete("user_values", "name='active_session_info'", null);
    }

    @Override // p000X.C45X
    public String BEC() {
        return "SessionInfoHelper";
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012e  */
    @Override // p000X.C45X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init() {
        String strA0T;
        C0M4 c0m4;
        String str;
        String str2;
        FacebookUserCoverPhoto facebookUserCoverPhoto;
        int iA03 = C0DX.A03(-1145529501);
        C0M4 c0m42 = this.A04.A00;
        if (((C4BJ) c0m42.get()).BYw()) {
            A00();
        } else {
            String strBGH = C273418w.A0B(this.A02).BGH(C18O.A0K(AbstractC29191Ia.A1O, "active_session_info"));
            if (strBGH == null) {
                SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
                sQLiteQueryBuilder.setTables("user_values");
                Cursor cursorQuery = sQLiteQueryBuilder.query(((C62982t8) C273418w.A0D(this.A03)).get(), new String[]{"value"}, "name='active_session_info'", null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        strBGH = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
                    } finally {
                        cursorQuery.close();
                    }
                }
            }
            A00();
            if (strBGH != null) {
                try {
                    C0M4 c0m43 = this.A05.A00;
                    FacebookSessionInfo facebookSessionInfo = (FacebookSessionInfo) ((C47P) c0m43.get()).A0S(strBGH, FacebookSessionInfo.class);
                    if (facebookSessionInfo != null) {
                        if (facebookSessionInfo.userId == -1 || facebookSessionInfo.sessionKey == null || facebookSessionInfo.sessionSecret == null || facebookSessionInfo.oAuthToken == null || facebookSessionInfo.mMyself == null) {
                            C273418w.A06(this.A00).DBI("InvalidSessionOnDisk", AbstractC10760Rg.A0Z("Couldn't resume session from disk because it was invalid.", strBGH));
                        } else {
                            List<SessionCookie> sessionCookies = facebookSessionInfo.getSessionCookies();
                            if (sessionCookies != null) {
                                try {
                                    strA0T = ((C47P) c0m43.get()).A0T(sessionCookies);
                                } catch (IOException e) {
                                    C273418w.A06(this.A00).softReport("AppSession_SerializeSessionInfo", "Unable to serialize session info into string.", e);
                                }
                                String strValueOf = String.valueOf(facebookSessionInfo.userId);
                                AuthenticationResultImpl authenticationResultImpl = new AuthenticationResultImpl(new FacebookCredentials(strValueOf, facebookSessionInfo.oAuthToken, null, null, strA0T, facebookSessionInfo.sessionSecret, facebookSessionInfo.sessionKey, facebookSessionInfo.username, facebookSessionInfo.analyticsClaim, false), TriState.UNSET, strValueOf, facebookSessionInfo.machineID, "", "");
                                FacebookCredentials facebookCredentials = authenticationResultImpl.A00;
                                AnonymousClass497 anonymousClass497 = (AnonymousClass497) c0m42.get();
                                C24750yX.A0F(facebookCredentials);
                                anonymousClass497.Ctf(facebookCredentials, false);
                                c0m4 = this.A01.A00;
                                if (((C59362mL) c0m4.get()).A02() == null) {
                                    ((C59362mL) c0m4.get()).A03(authenticationResultImpl.A04, "SessionInfoHelper", null, null);
                                }
                                C1CP c1cp = new C1CP();
                                c1cp.A04(facebookCredentials.A07);
                                FacebookUser facebookUser = facebookSessionInfo.mMyself;
                                C24750yX.A0C(facebookUser);
                                str = facebookUser.mDisplayName;
                                if (str == null) {
                                    C18960nH.A02(FacebookUser.class, "display name was requested, but is null");
                                    str = "";
                                }
                                c1cp.A0v = str;
                                c1cp.A0w = facebookUser.mFirstName;
                                c1cp.A0y = facebookUser.mLastName;
                                str2 = facebookUser.mImageUrl;
                                if (str2 != null) {
                                    c1cp.A1U = str2;
                                }
                                facebookUserCoverPhoto = facebookUser.mCoverPhoto;
                                if (facebookUserCoverPhoto != null) {
                                    c1cp.A0u = facebookUserCoverPhoto.source;
                                }
                                ((AnonymousClass497) c0m42.get()).Ctk(new User(c1cp));
                            } else {
                                strA0T = null;
                                String strValueOf2 = String.valueOf(facebookSessionInfo.userId);
                                AuthenticationResultImpl authenticationResultImpl2 = new AuthenticationResultImpl(new FacebookCredentials(strValueOf2, facebookSessionInfo.oAuthToken, null, null, strA0T, facebookSessionInfo.sessionSecret, facebookSessionInfo.sessionKey, facebookSessionInfo.username, facebookSessionInfo.analyticsClaim, false), TriState.UNSET, strValueOf2, facebookSessionInfo.machineID, "", "");
                                FacebookCredentials facebookCredentials2 = authenticationResultImpl2.A00;
                                AnonymousClass497 anonymousClass4972 = (AnonymousClass497) c0m42.get();
                                C24750yX.A0F(facebookCredentials2);
                                anonymousClass4972.Ctf(facebookCredentials2, false);
                                c0m4 = this.A01.A00;
                                if (((C59362mL) c0m4.get()).A02() == null) {
                                }
                                C1CP c1cp2 = new C1CP();
                                c1cp2.A04(facebookCredentials2.A07);
                                FacebookUser facebookUser2 = facebookSessionInfo.mMyself;
                                C24750yX.A0C(facebookUser2);
                                str = facebookUser2.mDisplayName;
                                if (str == null) {
                                }
                                c1cp2.A0v = str;
                                c1cp2.A0w = facebookUser2.mFirstName;
                                c1cp2.A0y = facebookUser2.mLastName;
                                str2 = facebookUser2.mImageUrl;
                                if (str2 != null) {
                                }
                                facebookUserCoverPhoto = facebookUser2.mCoverPhoto;
                                if (facebookUserCoverPhoto != null) {
                                }
                                ((AnonymousClass497) c0m42.get()).Ctk(new User(c1cp2));
                            }
                        }
                    }
                } catch (Exception unused) {
                    C273418w.A06(this.A00).DBI("CorruptedSessionOnDisk", AbstractC10760Rg.A0Z("Couldn't resume session from disk because it was corrupt.", strBGH));
                }
            }
        }
        C0DX.A09(-123773056, iA03);
    }
}
