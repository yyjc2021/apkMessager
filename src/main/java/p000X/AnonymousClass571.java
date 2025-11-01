package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.571, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass571 implements InterfaceC162297iV {
    public final CharSequence A00;
    public final Integer A01;

    public AnonymousClass571(CharSequence charSequence, Integer num) {
        this.A00 = charSequence;
        this.A01 = num;
    }

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!C24750yX.areEqual(interfaceC162297iV != null ? interfaceC162297iV.getClass() : null, AnonymousClass571.class)) {
            return false;
        }
        if (interfaceC162297iV == null) {
            C24750yX.A0K(interfaceC162297iV, "null cannot be cast to non-null type com.facebook.messaging.ui.list.item.common.text.TextSnippet");
            throw C0RU.createAndThrow();
        }
        AnonymousClass571 anonymousClass571 = (AnonymousClass571) interfaceC162297iV;
        return C24750yX.areEqual(this.A00, anonymousClass571.A00) && C24750yX.areEqual(this.A01, anonymousClass571.A01);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("text", this.A00);
        stringHelper.add("color", this.A01);
        return C24750yX.A03(stringHelper);
    }
}
