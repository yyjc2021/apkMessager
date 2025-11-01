package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* loaded from: classes9.dex */
public final class N21 {
    public final Object A00 = AnonymousClass001.A0S();
    public final C0M4 A02 = C271818c.A00(16436);
    public final Set A01 = AnonymousClass001.A0x();

    @NeverInline
    public void A00(InterfaceC44079Kqk interfaceC44079Kqk) {
        synchronized (this.A00) {
            this.A01.add(interfaceC44079Kqk);
        }
    }

    public void A01(String str) {
        synchronized (this.A00) {
            Set set = this.A01;
            if (set.isEmpty()) {
                return;
            }
            InterfaceC44079Kqk[] interfaceC44079KqkArr = new InterfaceC44079Kqk[set.size()];
            set.toArray(interfaceC44079KqkArr);
            C18N.A14(this.A02).execute(new HDU(this, str, interfaceC44079KqkArr));
        }
    }
}
