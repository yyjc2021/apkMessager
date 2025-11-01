package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.5mW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120685mW {
    public final ImmutableList.Builder A00 = ImmutableList.builder();

    public final ImmutableList A00() {
        ImmutableList immutableListBuild = this.A00.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public final void A01(EnumC34131dQ enumC34131dQ, CharSequence charSequence) {
        this.A00.add((Object) new C120705mY(null, new C120695mX(enumC34131dQ, charSequence)));
    }

    public final void A02(BTS bts, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A00.add((Object) new C120705mY(bts, new C120695mX(null, charSequence)));
    }

    public final void A03(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A00.add((Object) new C120705mY(null, new C120695mX(null, charSequence)));
    }
}
