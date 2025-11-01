package com.facebook.secure.content.delegate;

import com.facebook.secure.content.base.AbstractContentProviderDelegate;
import p000X.AbstractC253710x;
import p000X.C0LV;
import p000X.C0P0;
import p000X.C0Z3;
import p000X.C24750yX;

/* loaded from: classes.dex */
public abstract class TrustedCallerContentProviderDelegate extends AbstractContentProviderDelegate {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustedCallerContentProviderDelegate(C0Z3 c0z3) {
        super(c0z3);
        C24750yX.A0G(c0z3, 1);
    }

    public abstract AbstractC253710x A0f();

    public abstract AbstractC253710x A0g();

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public final boolean A0d() {
        return C0P0.A00(((C0LV) this).A00.getContext(), A0f());
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public final boolean A0e() {
        return C0P0.A00(((C0LV) this).A00.getContext(), A0g());
    }
}
