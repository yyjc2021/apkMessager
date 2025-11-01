package p000X;

import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;

/* loaded from: classes7.dex */
public final class GvW implements InterfaceC36350HPb {

    /* renamed from: $t */
    public final int f1932$t;
    public final Object A00;
    public final Object A01;

    public GvW(Object obj, Object obj2, int i) {
        this.f1932$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC36350HPb
    public void onFailure(Throwable th) {
        if (this.f1932$t == 0) {
            C125865w9 c125865w9 = (C125865w9) this.A01;
            c125865w9.A02(c125865w9.A03(2132023213));
        } else {
            GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = (GroupCreateAskToUnblockDialog) this.A00;
            ECF.A0M(groupCreateAskToUnblockDialog.A04).A06(new RunnableC36016HBk((C34820Gfu) this.A01, groupCreateAskToUnblockDialog));
        }
    }

    @Override // p000X.InterfaceC36350HPb
    public void onSuccess() {
        if (this.f1932$t != 0) {
            GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = (GroupCreateAskToUnblockDialog) this.A00;
            ECF.A0M(groupCreateAskToUnblockDialog.A04).A06(new RunnableC36015HBj((C34820Gfu) this.A01, groupCreateAskToUnblockDialog));
        }
    }
}
