package p000X;

import android.view.View;

/* renamed from: X.Aul, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22974Aul implements E9C {
    public static final C22974Aul A00 = new C22974Aul();

    @Override // p000X.E9C
    public InterfaceC44614KzY Bda(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, HTZ htz2, int i, int i2) {
        C36667HbG c36667HbGA00;
        if (htz2 == null) {
            throw AnonymousClass001.A0O();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        HTZ htzB0l = htz2.B0l(36);
        HTZ htzB0l2 = htzB0l != null ? htzB0l.B0l(35) : null;
        boolean z = htz2.getBoolean(61, false);
        if (htzB0l2 != null) {
            InterfaceC44614KzY interfaceC44614KzYAD9 = htzB0l2.AD9(c49632Go, i, iMakeMeasureSpec);
            C24750yX.A0C(interfaceC44614KzYAD9);
            C49502Gb c49502Gb = C49502Gb.$redex_init_class;
            c36667HbGA00 = C36653Hb2.A00(c49632Go, interfaceC44614KzYAD9, htzB0l2, null, AbstractC49552Gg.A00(i, iMakeMeasureSpec));
        } else {
            c36667HbGA00 = null;
        }
        int size = View.MeasureSpec.getSize(i2);
        int iA00 = c36667HbGA00 != null ? c36667HbGA00.A01.A00() : 0;
        int i3 = z ? 0 : iA00;
        InterfaceC44614KzY interfaceC44614KzYAD92 = htz.AD9(c49632Go, i, View.MeasureSpec.makeMeasureSpec(size - i3, Integer.MIN_VALUE));
        C24750yX.A0C(interfaceC44614KzYAD92);
        return new C22835AsT(interfaceC44614KzYAD92, abstractC89014Dc, c36667HbGA00 != null ? c36667HbGA00.A01 : null, View.MeasureSpec.getSize(i), interfaceC44614KzYAD92.getHeight() + iA00, 0, i3);
    }

    @Override // p000X.E9C
    public boolean D94(C118825ig c118825ig, HTZ htz, HTZ htz2, Object obj, Object obj2) {
        return (!HYL.A0A(c118825ig) && AbstractC36679HbS.A00(htz.B0l(35), htz2.B0l(35)) && obj == obj2) ? false : true;
    }
}
