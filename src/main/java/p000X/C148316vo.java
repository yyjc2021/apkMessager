package p000X;

import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.HashSet;

/* renamed from: X.6vo */
/* loaded from: classes4.dex */
public final class C148316vo {
    public final C273418w A00;
    public final C1Ae A01;

    public C148316vo(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = C273318u.A03(c1Ae.A00.A00, 98313);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0067 A[PHI: r13
      0x0067: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String) binds: [B:38:0x0065, B:36:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(AbstractC187598s8 abstractC187598s8) {
        String strA02;
        Name name;
        C0M4 c0m4 = this.A00.A00;
        String str = (String) AbstractC272018e.A09(((C6D6) c0m4.get()).A00.A00.A00, 66270);
        if (str == null) {
            C18960nH.A0G("CanonicalMessageFieldsAdder", "ViewerContextUserId is null");
            return false;
        }
        User user = (User) AbstractC272018e.A09(((C6D6) c0m4.get()).A00.A00.A00, 66265);
        if (user == null) {
            C18960nH.A0G("CanonicalMessageFieldsAdder", AbstractC10760Rg.A0k("ViewerContextUserId=", str, " is not in UserCache"));
        }
        String str2 = "";
        abstractC187598s8.A03("");
        abstractC187598s8.A0G = true;
        HashSet hashSet = new HashSet();
        if (user == null || (name = user.A0a) == null || (strA02 = name.A02()) == null) {
            strA02 = "";
            if (user != null) {
                String strA06 = user.A06();
                if (strA06 != null) {
                    str2 = strA06;
                }
            }
        }
        abstractC187598s8.A02(new C5W0(null, null, null, null, null, null, null, str, strA02, null, str2, null, hashSet, 0L, 0L, 0L));
        return true;
    }
}
