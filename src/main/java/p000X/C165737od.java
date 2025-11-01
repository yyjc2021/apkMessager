package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165737od {
    public final FbUserSession A00;
    public final C27248CrM A01;
    public final C118595iC A02;

    public C165737od(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = new C27248CrM(fbUserSession);
        this.A02 = (C118595iC) C272118f.A01(68360);
    }

    public final boolean A00(EnumC165757of enumC165757of) {
        C7p7 c7p7 = (C7p7) AbstractC29061Hl.A06(this.A00, 68337);
        String strName = enumC165757of.name();
        C24750yX.A0G(strName, 0);
        Object obj = c7p7.A00.get(strName);
        if (obj == null) {
            obj = C7p8.A04;
        }
        return obj == C7p8.A03;
    }
}
