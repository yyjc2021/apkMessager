package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.85v */
/* loaded from: classes5.dex */
public final class C1729685v extends C188068td {
    public final C113475Ty A00;
    public final FbUserSession A01;
    public final C113465Tw A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1729685v(FbUserSession fbUserSession, C41731sB c41731sB) {
        super(c41731sB);
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        this.A02 = c113465Tw;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A0A(new HU3() { // from class: X.85x
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty2) {
                this.A00.invalidateSelf();
            }
        });
        c113475Ty.A05 = true;
        c113475Ty.A09(C865641e.A03(40.0d, 7.0d));
        this.A00 = c113475Ty;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        this.A00.A07(i / 10000.0f);
        return true;
    }
}
