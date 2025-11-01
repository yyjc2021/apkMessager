package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N6T {
    public static final C45040LLi A00(FbUserSession fbUserSession, Long l, String str, long j) {
        int iA0A = AbstractC165627oS.A0A(fbUserSession, str, 1);
        C45040LLi c45040LLi = new C45040LLi();
        c45040LLi.A02 = fbUserSession;
        c45040LLi.A00 = j;
        c45040LLi.A09 = str;
        c45040LLi.A08 = l;
        c45040LLi.A03 = C273518x.A00(67682);
        c45040LLi.A04 = AbstractC29061Hl.A02(fbUserSession, 99767);
        c45040LLi.A05 = AbstractC29061Hl.A02(fbUserSession, 66145);
        c45040LLi.A06 = new C46117Lql(null, null, null, 15, 1, false, false);
        c45040LLi.A07 = new LCY(c45040LLi, iA0A);
        c45040LLi.A01 = c45040LLi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c45040LLi;
    }
}
