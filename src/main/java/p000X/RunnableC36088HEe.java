package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.HEe */
/* loaded from: classes7.dex */
public final class RunnableC36088HEe implements Runnable {
    public static final String __redex_internal_original_name = "GroupMemberAddModeFragment$onCreateView$1$onGroupMemberAddModeSelected$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ F4R A02;
    public final /* synthetic */ Boolean A03;

    public RunnableC36088HEe(ThreadKey threadKey, F4R f4r, Boolean bool, int i) {
        this.A03 = bool;
        this.A02 = f4r;
        this.A00 = i;
        this.A01 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.A03.booleanValue()) {
            C18960nH.A0N(F4R.__redex_internal_original_name, "Group Member Add Mode update failed for threadPk: %s", this.A01);
            return;
        }
        F4R f4r = this.A02;
        f4r.A03 = C2MR.A00(Integer.valueOf(this.A00));
        f4r.A1d();
    }
}
