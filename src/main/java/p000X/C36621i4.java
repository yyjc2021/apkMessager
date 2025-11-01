package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1i4 */
/* loaded from: classes2.dex */
public final class C36621i4 {
    public final C273418w A00 = C273318u.A00(16672);

    public C61652qu A00(EnumC36231hP enumC36231hP) {
        C36641i6 c36641i6 = (C36641i6) this.A00.A00.get();
        ((C1CI) c36641i6.A00.get()).A09("MessagingContactsRankingStoreHelper must not be called on the main thread");
        return C36641i6.A01(enumC36231hP, c36641i6, null, null);
    }

    public final Exception A01(FbUserSession fbUserSession, C3IA c3ia) {
        C24750yX.A0G(fbUserSession, 0);
        C36641i6 c36641i6 = (C36641i6) C273418w.A0D(this.A00);
        ((C1CI) c36641i6.A00.get()).A09("MessagingContactsRankingStoreHelper must not be called on the main thread");
        SQLiteDatabase sQLiteDatabase = c36641i6.A03.get();
        AbstractC058503g.A01(sQLiteDatabase, -1867063919);
        try {
            try {
                C36641i6.A04(sQLiteDatabase, c3ia);
                sQLiteDatabase.setTransactionSuccessful();
                C36241hQ c36241hQ = (C36241hQ) C1C7.A04(fbUserSession, 67889);
                c36241hQ.A01.remove(c3ia.A01);
                AbstractC058503g.A03(sQLiteDatabase, 1969827969);
                return null;
            } catch (Exception e) {
                C18N.A0I(c36641i6.A01).softReport("MessagingContactsRankingStoreHelper_exception_replacing_contact_scores", e);
                AbstractC058503g.A03(sQLiteDatabase, 998135944);
                return e;
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, 258359662);
            throw th;
        }
    }

    public final String A02(EnumC36231hP enumC36231hP) {
        C36641i6 c36641i6 = (C36641i6) C273418w.A0D(this.A00);
        try {
            return C36641i6.A03(c36641i6.A03.get(), enumC36231hP);
        } catch (Exception e) {
            C18N.A0I(c36641i6.A01).softReport("MessagingContactsRankingStoreHelper_exception_getting_request_id_for_score_type", e);
            return null;
        }
    }
}
