package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: X.ReC */
/* loaded from: classes10.dex */
public final class C55260ReC extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f3243$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55260ReC(Object obj, int i) {
        super(2, obj, C6HL.class, "onKeyboardVisibilityChanged", "onKeyboardVisibilityChanged(ZI)V", 0);
        this.f3243$t = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        int iA01 = AnonymousClass001.A01(obj2);
        Iterator it = C6HL.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC55863RrH) it.next()).CB8(zA1U, iA01);
        }
        return C0Es.A00;
    }
}
