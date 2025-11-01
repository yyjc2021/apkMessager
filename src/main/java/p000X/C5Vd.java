package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5Vd, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Vd extends C0RQ implements Function0 {
    public static final C5Vd A00 = new C5Vd();

    public C5Vd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (EnumC113715Vc enumC113715Vc : EnumC113715Vc.A01) {
            builderA0O.put(enumC113715Vc.DBSerialValue, enumC113715Vc);
        }
        return builderA0O.build();
    }
}
