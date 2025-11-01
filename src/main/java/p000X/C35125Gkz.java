package p000X;

import com.facebook.messaging.groups.create.CreateGroupFragmentDialog;

/* renamed from: X.Gkz */
/* loaded from: classes7.dex */
public final class C35125Gkz implements InterfaceC36345HOw {
    public final /* synthetic */ CreateGroupFragmentDialog A00;

    public C35125Gkz(CreateGroupFragmentDialog createGroupFragmentDialog) {
        this.A00 = createGroupFragmentDialog;
    }

    @Override // p000X.InterfaceC36345HOw
    public void close() {
        CreateGroupFragmentDialog createGroupFragmentDialog = this.A00;
        EVq eVq = createGroupFragmentDialog.A01;
        if (eVq == null || eVq.A0W.size() >= 2 || !(EVq.A0B(eVq) || EVq.A0C(eVq))) {
            createGroupFragmentDialog.A10();
            AnonymousClass066.A00(createGroupFragmentDialog.A00);
        }
    }

    @Override // p000X.InterfaceC36345HOw
    public void onFinish() {
        AnonymousClass066.A00(this.A00.A00);
    }
}
