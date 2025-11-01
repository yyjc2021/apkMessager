package p000X;

import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2ud, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ud implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f244$t;
    public final Object A00;

    public C2ud(Object obj, int i) {
        this.f244$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.f244$t != 0) {
            return ((InterfaceC09530Lf) obj).plus((InterfaceC09530Lf) obj2);
        }
        ZeroBalancePingController.A02((EnumC57432hl) obj, (ZeroBalancePingController) this.A00, (String) obj2);
        return C0Es.A00;
    }
}
