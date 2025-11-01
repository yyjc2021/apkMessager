package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6Rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134186Rs implements InterfaceC164537mL {
    public static final C134186Rs A00 = new C134186Rs();
    public static final C5VO A01 = C5VO.A0I;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164537mL
    public String AWk(C6DJ c6dj) {
        String string;
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C272118f.A01(69022);
        if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA02, 0), 72340525008950671L) || (string = ((ECS) c6dj).mResultSet.getString(0, 25)) == null || C157987b0.A01(string)) {
            return null;
        }
        return string;
    }

    @Override // p000X.InterfaceC164537mL
    public Uri BJX(C6DJ c6dj) {
        return AbstractC93754aD.A0f().A04(c6dj, 0);
    }

    @Override // p000X.InterfaceC164537mL
    public C5VO BNh() {
        return A01;
    }

    @Override // p000X.InterfaceC164537mL
    public Uri BNk(C6DJ c6dj) {
        return AbstractC93754aD.A0f().A03(c6dj, 0);
    }
}
