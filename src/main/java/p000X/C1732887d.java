package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.87d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1732887d implements InterfaceC44631Kzp {
    public final ThreadKey A00;

    @NeverInline
    public C1732887d(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        Integer num;
        return this.A00.A17() && (num = ((C113955Wf) AbstractC165617oR.A0f(interfaceC21908AcS, 0)).A09) != null && num.intValue() == 14;
    }
}
