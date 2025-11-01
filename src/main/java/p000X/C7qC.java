package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7qC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7qC implements InterfaceC44631Kzp {
    public final ThreadKey A00;

    public C7qC(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        C130906Du c130906DuA00 = AbstractC202729jU.A00(interfaceC21908AcS);
        return C24750yX.areEqual(c130906DuA00 != null ? c130906DuA00.A06 : null, "xma_gaming_update") && AbstractC18130li.A0V(String.valueOf(c130906DuA00.A00), "fb://hzw_launcher", false);
    }
}
