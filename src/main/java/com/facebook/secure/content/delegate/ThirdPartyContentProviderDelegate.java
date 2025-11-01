package com.facebook.secure.content.delegate;

import p000X.AbstractC253710x;
import p000X.C0Z3;
import p000X.C10N;
import p000X.C24750yX;

/* loaded from: classes.dex */
public abstract class ThirdPartyContentProviderDelegate extends TrustedCallerContentProviderDelegate {
    public final AbstractC253710x A00;
    public final AbstractC253710x A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPartyContentProviderDelegate(C0Z3 c0z3) {
        super(c0z3);
        C24750yX.A0G(c0z3, 1);
        C10N c10n = C10N.A00;
        this.A00 = c10n;
        this.A01 = c10n;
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
