package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5VW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VW extends C0RQ implements Function0 {
    public static final C5VW A00 = new C5VW();

    public C5VW() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (C5VV c5vv : C5VV.A01) {
            builderA0O.put(c5vv.DBSerialValue, c5vv);
        }
        return builderA0O.build();
    }
}
