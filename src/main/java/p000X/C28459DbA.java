package p000X;

import java.util.List;

/* renamed from: X.DbA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28459DbA implements InterfaceC22057Aet {
    public final /* synthetic */ C41681s6 A00;

    public C28459DbA(C41681s6 c41681s6) {
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC22057Aet
    public void CcN(List list) {
        C41681s6 c41681s6 = this.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0R(list), "updateState:ReactionsBarComponent.updateReactionList");
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22359AkK.A0M(), "updateState:ReactionsBarComponent.updateRenderedTrayBefore");
        }
    }
}
