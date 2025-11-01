package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Map;

/* renamed from: X.1gr */
/* loaded from: classes2.dex */
public final class C35931gr {
    public static final Map A02 = C05A.A0D(new C03R("ACTIVENOW", AbstractC35941gs.A00), new C03R("CLOSECONNECTIONS", AbstractC35941gs.A01), new C03R("NOTES", AbstractC35941gs.A05), new C03R("MONTAGE", AbstractC35941gs.A06), new C03R("MEMORIES", AbstractC35941gs.A04), new C03R("UNREADREELS", AbstractC35941gs.A07));
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(66011);

    public final C28051Cd A00(String str) {
        C24750yX.A0G(str, 0);
        C4JC c4jc = (C4JC) A02.get(str);
        if (c4jc == null) {
            return null;
        }
        C29071Hm c29071Hm = (C29071Hm) AbstractC29061Hl.A06(((C19p) this.A01.A00.get()).A02(), 131496);
        String strA01 = c4jc.A01();
        C24750yX.A0C(strA01);
        String strSubstring = strA01.substring(1);
        C24750yX.A0C(strSubstring);
        return c29071Hm.A00(strSubstring);
    }

    public final Boolean A01(String str) {
        boolean z = false;
        C24750yX.A0G(str, 0);
        C28051Cd c28051CdA00 = A00(str);
        if (c28051CdA00 == null) {
            return null;
        }
        String strBGH = ((FbSharedPreferences) this.A00.A00.get()).BGH(c28051CdA00);
        if (C24750yX.areEqual(strBGH, "override-enabled")) {
            z = true;
        } else if (!C24750yX.areEqual(strBGH, "override-disabled")) {
            return null;
        }
        return Boolean.valueOf(z);
    }
}
