package p000X;

import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GPZ {
    public static final Set A02 = ECG.A18(new Integer[]{-8, -12, -100, -17});
    public Set A00;
    public boolean A01;

    public /* synthetic */ GPZ(Set set, DefaultConstructorMarker defaultConstructorMarker, int i, boolean z) {
        Set set2 = A02;
        C24750yX.A0G(set2, 2);
        this.A01 = true;
        this.A00 = set2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public GPZ() {
        Set set = A02;
        this.A01 = AbstractC22357AkI.A1Z(set);
        this.A00 = set;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
