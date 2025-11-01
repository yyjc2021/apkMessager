package p000X;

import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes7.dex */
public final class HLC extends C0RQ implements Function1 {
    public static final HLC A00 = new HLC();

    public HLC() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C51137Okl c51137Okl = (C51137Okl) obj;
        C24750yX.A0G(c51137Okl, 0);
        C17700kr c17700kr = C17700kr.A00;
        SerialDescriptor serialDescriptor = C5IY.A00;
        c51137Okl.A00("startTimeMs", c17700kr, serialDescriptor);
        c51137Okl.A00("endTimeMs", c17700kr, serialDescriptor);
        c51137Okl.A00("text", c17700kr, C5IV.A00);
        return C0Es.A00;
    }
}
