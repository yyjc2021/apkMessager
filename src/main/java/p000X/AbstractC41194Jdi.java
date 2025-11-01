package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.ComponentTree;

/* renamed from: X.Jdi */
/* loaded from: classes8.dex */
public abstract class AbstractC41194Jdi {
    public static final InterfaceC88454Ae A00;

    static {
        C43525Kgs c43525Kgs = C43525Kgs.A00;
        C24750yX.A0G(c43525Kgs, 0);
        A00 = new C20S(c43525Kgs);
    }

    public static final ComponentTree A00(LifecycleOwner lifecycleOwner, C1GB c1gb, C41681s6 c41681s6) {
        AnonymousClass050 anonymousClass050A00 = AnonymousClass050.A00(null, c41681s6.A03.A01, null, null, null, null, null, null, null, null, null, -50331681, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false);
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gb, c41681s6);
        anonymousClass209A01.A05 = new C1071551n(lifecycleOwner);
        anonymousClass209A01.A02 = lifecycleOwner;
        anonymousClass209A01.A08 = anonymousClass050A00;
        return anonymousClass209A01.A00();
    }
}
