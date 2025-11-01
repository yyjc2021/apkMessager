package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159297dP implements AnonymousClass859 {
    public C6FS A00 = C6FS.A1V;
    public String A01;

    public C159297dP(String str) {
        this.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A00;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return this.A00.requiredCapability;
    }

    @Override // p000X.AnonymousClass859
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A01;
    }
}
