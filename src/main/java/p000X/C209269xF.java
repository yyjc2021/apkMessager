package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import java.util.Map;

/* renamed from: X.9xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209269xF {
    public final Map A00;

    public C209269xF(String str, String str2) {
        Map mapA10;
        C0MK c0mkA00 = C78V.A00(str, str2);
        List list = (List) c0mkA00.first;
        List list2 = (List) c0mkA00.second;
        int iA01 = AnonymousClass001.A01(c0mkA00.third);
        if (iA01 == 0) {
            mapA10 = C05A.A0E();
        } else {
            mapA10 = C18N.A10();
            for (int i = 0; i < iA01; i++) {
                if (((CharSequence) list.get(i)).length() > 0 && ((CharSequence) list2.get(i)).length() > 0) {
                    mapA10.put(list.get(i), list2.get(i));
                }
            }
        }
        this.A00 = mapA10;
    }

    public final String A00(String str, int i, int i2) {
        int length;
        int i3;
        Map map = this.A00;
        if (map.isEmpty() || str == null || (length = str.length()) == 0 || (i3 = i2 + i) > length || i3 <= i) {
            return null;
        }
        return AnonymousClass001.A0c(C24750yX.A04(C24750yX.A05(str, i, i3)), map);
    }

    public final boolean A01(FbUserSession fbUserSession, C7JL c7jl, String str) {
        int length;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        int i2 = c7jl.A01;
        int i3 = c7jl.A00;
        if (this.A00.isEmpty() || str == null || (length = str.length()) == 0 || (i = i3 + i2) > length || i <= i2 || A00(str, i2, i3) == null) {
            return false;
        }
        C152367At c152367At = C152367At.A00;
        return c152367At.A01(str, i2) && c152367At.A01(str, i) && C18N.A1X(C1CO.A08(), 36315099543184840L);
    }
}
