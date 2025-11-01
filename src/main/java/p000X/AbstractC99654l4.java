package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.4l4 */
/* loaded from: classes4.dex */
public abstract class AbstractC99654l4 {
    public static final String A00(AnonymousClass473 anonymousClass473, String str, String str2) {
        C24750yX.A0G(anonymousClass473, 0);
        C24750yX.A0G(str, 1);
        String strBGH = ((FbSharedPreferences) C272118f.A01(65663)).BGH(((C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496)).A00(str));
        return strBGH == null ? str2 : strBGH;
    }

    public static final void A01(AnonymousClass473 anonymousClass473, String str, int i) {
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C29071Hm c29071Hm = (C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496);
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.Ck8(c29071Hm.A00(str), i);
        c48cEdit.commit();
    }

    public static final void A02(AnonymousClass473 anonymousClass473, String str, String str2) {
        C24750yX.A0G(anonymousClass473, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C29071Hm c29071Hm = (C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496);
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.CkF(c29071Hm.A00(str), str2);
        c48cEdit.commit();
    }

    public static final void A03(AnonymousClass473 anonymousClass473, String str, boolean z) {
        C24750yX.A0I(anonymousClass473, str);
        C18N.A1I(C18P.A0W().edit(), ((C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496)).A00(str), z);
    }

    public static final void A04(String str, AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        C24750yX.A0G(str, 1);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C29071Hm c29071Hm = (C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496);
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.Co4(c29071Hm.A00(str));
        c48cEdit.commit();
    }

    public static final boolean A05(AnonymousClass473 anonymousClass473, String str) {
        return C18P.A0W().Ac7(((C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496)).A00(str), C24750yX.A0U(anonymousClass473, str));
    }
}
