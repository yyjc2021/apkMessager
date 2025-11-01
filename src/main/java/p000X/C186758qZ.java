package p000X;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qZ */
/* loaded from: classes5.dex */
public final class C186758qZ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f459$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186758qZ(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.f459$t = i;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Integer num;
        if (this.f459$t != 0) {
            C1925195w c1925195w = (C1925195w) ((C2JG) this.A00).A00();
            Handler handler = (Handler) this.A01;
            Runnable runnable = (Runnable) this.A02;
            EnumC177648We enumC177648We = c1925195w.A01;
            if (enumC177648We != EnumC177648We.A04 && enumC177648We != EnumC177648We.A03 && c1925195w.A00 < 5) {
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 4000L);
            }
            return C0Es.A00;
        }
        C112665Pu c112665Pu = (C112665Pu) obj;
        C24750yX.A0G(c112665Pu, 0);
        C1512972b c1512972b = (C1512972b) this.A03;
        View viewA01 = c112665Pu.A01();
        MotionEvent motionEventA00 = c112665Pu.A00();
        C168807us c168807us = (C168807us) this.A01;
        InterfaceC164877mu interfaceC164877mu = c1512972b.A03;
        C2JG c2jg = (C2JG) this.A00;
        EnumC168787uq enumC168787uqA00 = c168807us.A00(motionEventA00, viewA01, (EnumC168787uq) c2jg.A00());
        if (enumC168787uqA00 != null && enumC168787uqA00 != c2jg.A00()) {
            if (enumC168787uqA00 == EnumC168787uq.A02) {
                if (interfaceC164877mu != null) {
                    num = C0RG.A0u;
                    interfaceC164877mu.AAb(num);
                }
                c2jg.A05(new C22399Akz(enumC168787uqA00, 33));
            } else {
                if (interfaceC164877mu != null) {
                    num = C0RG.A15;
                    interfaceC164877mu.AAb(num);
                }
                c2jg.A05(new C22399Akz(enumC168787uqA00, 33));
            }
        }
        return false;
    }
}
