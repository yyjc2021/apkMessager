package p000X;

import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.threadviewgroupblock.BlockGroupWarningThreadViewOpenHandler;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AAt */
/* loaded from: classes5.dex */
public final class C21163AAt implements InterfaceC121625o4 {

    /* renamed from: $t */
    public final int f756$t;
    public final Object A00;

    @NeverInline
    public C21163AAt(Object obj, int i) {
        this.f756$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC121625o4
    public final void C11(DialogC39082Ift dialogC39082Ift) {
        if (this.f756$t != 0) {
            ((BlockGroupWarningThreadViewOpenHandler) this.A00).A01 = false;
            return;
        }
        C0M4 c0m4 = ((C8Km) this.A00).A07.A00;
        ((C91K) c0m4.get()).A01 = false;
        ((C91K) c0m4.get()).A02 = false;
    }
}
