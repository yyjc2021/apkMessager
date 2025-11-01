package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.HCa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36032HCa implements Runnable {
    public static final String __redex_internal_original_name = "M4OmnipickerAddGroupMemberFragment$21";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ F2j A01;

    public RunnableC36032HCa(ThreadKey threadKey, F2j f2j) {
        this.A01 = f2j;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public void run() {
        F2j f2j = this.A01;
        ((E9N) f2j.A03.get()).AU7(this.A00).observe(f2j, new C34570Gbh(this, 6));
    }
}
