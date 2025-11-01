package com.facebook.secure.content.delegate;

import p000X.AbstractC253710x;
import p000X.C0Z3;
import p000X.C24750yX;
import p000X.C252710k;

/* loaded from: classes.dex */
public abstract class FamilyContentProviderDelegate extends TrustedCallerContentProviderDelegate {
    public final AbstractC253710x A00;
    public final AbstractC253710x A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilyContentProviderDelegate(C0Z3 c0z3) {
        super(c0z3);
        C24750yX.A0G(c0z3, 1);
        C252710k c252710k = C252710k.A00;
        this.A00 = c252710k;
        this.A01 = c252710k;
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
