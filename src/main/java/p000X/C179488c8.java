package p000X;

import android.content.Context;
import com.facebook.litho.ComponentsSystrace;

/* renamed from: X.8c8 */
/* loaded from: classes5.dex */
public final class C179488c8 {
    public final C273418w A00;
    public final Context A01;

    public C179488c8(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A00 = C27791Ba.A00(context, 68319);
    }

    public static final C179538cD A00(C41681s6 c41681s6, C1290065y c1290065y, int i, int i2, boolean z) {
        if (!z) {
            return null;
        }
        C179548cE c179548cE = new C179548cE(c41681s6, new C179538cD());
        c179548cE.A01.A02 = i2;
        c179548cE.A2P(i);
        c179548cE.A2Q(c1290065y);
        c179548cE.A0R();
        c179548cE.A0Q();
        return c179548cE.A2N();
    }

    public final C1290065y A01(EnumC179518cB enumC179518cB, EnumC179498c9 enumC179498c9, boolean z) {
        C24750yX.A0G(enumC179518cB, 0);
        try {
            ComponentsSystrace.A01("getBubbleCorners");
            return ((C179528cC) this.A00.A00.get()).A00(enumC179518cB, enumC179498c9, z, true, true, true, true);
        } finally {
            ComponentsSystrace.A00();
        }
    }
}
