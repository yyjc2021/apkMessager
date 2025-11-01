package com.facebook.secure.content.delegate;

import p000X.AbstractC253710x;
import p000X.C0QR;
import p000X.C0Z3;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public abstract class FbPermissionContentProviderDelegate extends TrustedCallerContentProviderDelegate {
    public final AbstractC253710x A00;
    public final AbstractC253710x A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbPermissionContentProviderDelegate(C0Z3 c0z3) {
        super(c0z3);
        C24750yX.A0G(c0z3, 1);
        C0QR c0qr = new C0QR();
        c0qr.A00 = "com.facebook.secure.key.fbpermission.SECURE_KEY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c0qr;
        C0QR c0qr2 = new C0QR();
        c0qr2.A00 = "com.facebook.secure.key.fbpermission.SECURE_KEY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c0qr2;
    }

    @Override // com.facebook.secure.content.delegate.TrustedCallerContentProviderDelegate
    public final AbstractC253710x A0f() {
        return this.A00;
    }

    @Override // com.facebook.secure.content.delegate.TrustedCallerContentProviderDelegate
    public final AbstractC253710x A0g() {
        return this.A01;
    }
}
