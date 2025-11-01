package p000X;

import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Djh */
/* loaded from: classes6.dex */
public final class C28963Djh implements InterfaceC17470kT {
    public final /* synthetic */ long A00;
    public final /* synthetic */ LifecycleOwner A01;
    public final /* synthetic */ C2ON A02;
    public final /* synthetic */ C23154Ay6 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Function1 A05;
    public final /* synthetic */ boolean A06;

    public C28963Djh(LifecycleOwner lifecycleOwner, C2ON c2on, C23154Ay6 c23154Ay6, String str, Function1 function1, long j, boolean z) {
        this.A03 = c23154Ay6;
        this.A00 = j;
        this.A01 = lifecycleOwner;
        this.A05 = function1;
        this.A06 = z;
        this.A02 = c2on;
        this.A04 = str;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        Object objA00 = AbstractC42681u7.A00(interfaceC09350Kg, AbstractC42631u1.A00, new C29035Dlx(obj, this.A03, this.A01, this.A05, this.A02, this.A04, null, 0, this.A00, this.A06));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }
}
