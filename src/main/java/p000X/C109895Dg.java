package p000X;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5Dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109895Dg implements InterfaceC162297iV {
    public ImmutableList A00;

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC162297iV), C109895Dg.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC162297iV, "null cannot be cast to non-null type com.facebook.messaging.ui.list.item.common.thread.ThreadParticipantsSnippet");
        return C24750yX.areEqual(this.A00, ((C109895Dg) interfaceC162297iV).A00);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("participants", this.A00);
        return C24750yX.A03(stringHelper);
    }
}
