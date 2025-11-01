package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.11A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11A implements AnonymousClass119 {
    public C11F A00;

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        C0Cy c0Cy = C0Cy.PACKAGE_NOT_TRUSTED;
        C11F c11f = new C11F(str);
        c11f.mResult = c0Cy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c11f;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.11F, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Exception] */
    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        C0Cy c0Cy = C0Cy.PACKAGE_NOT_TRUSTED;
        ?? c11f = th != null ? new C11F(str2, th) : new Exception(str2);
        c11f.mResult = c0Cy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c11f;
    }
}
