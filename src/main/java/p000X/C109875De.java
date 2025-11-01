package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109875De implements InterfaceC162297iV {
    public final int A00;
    public final CharSequence A01;

    public C109875De(CharSequence charSequence, int i) {
        this.A01 = charSequence;
        this.A00 = Math.max(1, i);
    }

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC162297iV), C109875De.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC162297iV, "null cannot be cast to non-null type com.facebook.messaging.ui.list.item.common.text.MultiLineTextSnippet");
        C109875De c109875De = (C109875De) interfaceC162297iV;
        return C24750yX.areEqual(this.A01, c109875De.A01) && this.A00 == c109875De.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("text", this.A01);
        stringHelper.add("maxLines", this.A00);
        return C24750yX.A03(stringHelper);
    }
}
