package androidx.compose.p002ui.input.rotary;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC58639TaC;
import p000X.AbstractC58722TbZ;
import p000X.C9AA;

/* loaded from: classes5.dex */
public final class RotaryInputElement extends AbstractC58639TaC {
    public Function1 A00;

    @Override // p000X.AbstractC58639TaC
    public /* bridge */ /* synthetic */ AbstractC58722TbZ A01() {
        Function1 function1 = this.A00;
        C9AA c9aa = new C9AA();
        c9aa.A00 = function1;
        return c9aa;
    }

    @Override // p000X.AbstractC58639TaC
    public /* bridge */ /* synthetic */ void A02(AbstractC58722TbZ abstractC58722TbZ) {
        ((C9AA) abstractC58722TbZ).A00 = this.A00;
    }

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof RotaryInputElement) && this.A00 == ((RotaryInputElement) obj).A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        Function1 function1 = this.A00;
        return (function1 != null ? function1.hashCode() : 0) * 31;
    }
}
