package p000X;

import com.facebook.quicklog.reliability.CancelReason;

/* renamed from: X.AAs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21162AAs implements InterfaceC44223Kt5 {
    public final /* synthetic */ C208139uO A00;

    public C21162AAs(C208139uO c208139uO) {
        this.A00 = c208139uO;
    }

    @Override // p000X.InterfaceC44223Kt5
    public final void Bt3(Integer num) {
        C208139uO c208139uO = this.A00;
        AbstractC93744aC.A0O(c208139uO.A07.A0I).flowEndCancel(c208139uO.A00, CancelReason.USER_CANCELLED);
    }
}
