package p000X;

import android.content.Context;
import com.facebook.litho.ComponentTree;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63622uN implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f238$t;
    public final Object A00;

    public C63622uN(Object obj, int i) {
        this.f238$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayListA0u;
        C47R[] c47rArrTypeParametersSerializers;
        C47R[] c47rArrChildSerializers;
        C2HB c2hb;
        switch (this.f238$t) {
            case 1:
                ComponentTree componentTree = (ComponentTree) this.A00;
                synchronized (componentTree) {
                    c2hb = componentTree.A06;
                    if (c2hb == null && (c2hb = componentTree.A05) == null) {
                        c2hb = null;
                    }
                }
                return c2hb != null ? c2hb.A09.A0H : Collections.emptyList();
            case 2:
            default:
                return String.valueOf(((ComponentTree) this.A00).A0T);
            case 3:
                Context context = (Context) this.A00;
                AbstractC272018e.A05(164061);
                C24750yX.A0G(context, 1);
                C49558NqZ c49558NqZ = new C49558NqZ();
                c49558NqZ.A00 = context;
                c49558NqZ.A01 = C273518x.A00(65574);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49558NqZ;
            case 4:
                C34491e2 c34491e2 = (C34491e2) this.A00;
                C34491e2.A09(c34491e2);
                C34491e2.A05(c34491e2.requireContext(), c34491e2);
                return C0Es.A00;
            case 5:
                C44E c44e = ((C2WO) this.A00).A07;
                return (c44e == null || (c47rArrChildSerializers = c44e.childSerializers()) == null) ? AbstractC33557Frb.A00 : c47rArrChildSerializers;
            case 6:
                C44E c44e2 = ((C2WO) this.A00).A07;
                if (c44e2 == null || (c47rArrTypeParametersSerializers = c44e2.typeParametersSerializers()) == null) {
                    arrayListA0u = null;
                } else {
                    arrayListA0u = AnonymousClass001.A0u(c47rArrTypeParametersSerializers.length);
                    for (C47R c47r : c47rArrTypeParametersSerializers) {
                        arrayListA0u.add(c47r.getDescriptor());
                    }
                }
                return AbstractC51140Oko.A01(arrayListA0u);
            case 7:
                C2WO c2wo = (C2WO) this.A00;
                return Integer.valueOf(QB0.A00(c2wo, (SerialDescriptor[]) c2wo.A06.getValue()));
        }
    }
}
