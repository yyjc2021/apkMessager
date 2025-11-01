package p000X;

import android.util.SparseArray;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116235dL extends C152197Ab {
    @Override // p000X.C152197Ab, p000X.InterfaceC55606RlT
    public InterfaceC55607RlU ALU(C132756Mc c132756Mc, C6M5 c6m5, InterfaceC55965RtN interfaceC55965RtN, List list, int i, boolean z) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        InterfaceC164687mb r0p;
        C18O.A1N(c132756Mc, 1, c6m5);
        if (!AbstractC116625dy.A02(EnumC116615dx.A0q)) {
            return super.ALU(c132756Mc, c6m5, interfaceC55965RtN, list, i, z);
        }
        String str = c132756Mc.A0X;
        if (AbstractC116985ea.A08(str)) {
            return null;
        }
        if (AbstractC116985ea.A07(str)) {
            try {
                Object objNewInstance = Class.forName("X.RI5").getConstructor(null).newInstance(null);
                C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type fb.androidx.media3.extractor.Extractor");
                r0p = new R0P((InterfaceC55963RtL) objNewInstance);
            } catch (Exception e) {
                throw AnonymousClass001.A0U(e);
            }
        } else {
            int i2 = z ? 4 : 0;
            C53518QMf c53518QMf = !AbstractC116625dy.A02(EnumC116615dx.A0p) ? new C53518QMf() : new C154957Lk();
            c53518QMf.A00 = this.A00;
            r0p = c53518QMf.A00(interfaceC55965RtN, list, i2);
        }
        R0T r0t = new R0T();
        r0t.A03 = r0p;
        r0t.A00 = i;
        r0t.A02 = c132756Mc;
        r0t.A01 = new SparseArray();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r0t;
    }
}
