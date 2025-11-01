package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes7.dex */
public final class HLA extends C0RQ implements Function1 {
    public static final HLA A00 = new HLA();

    public HLA() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C51137Okl c51137Okl = (C51137Okl) obj;
        C24750yX.A0G(c51137Okl, 0);
        C17700kr c17700kr = C17700kr.A00;
        c51137Okl.A00(TraceFieldType.Uri, c17700kr, C5IV.A00);
        SerialDescriptor serialDescriptor = OIH.A00;
        c51137Okl.A00(Property.ICON_TEXT_FIT_WIDTH, c17700kr, serialDescriptor);
        c51137Okl.A00(Property.ICON_TEXT_FIT_HEIGHT, c17700kr, serialDescriptor);
        return C0Es.A00;
    }
}
