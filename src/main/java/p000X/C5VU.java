package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5VU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VU extends C0RQ implements Function0 {
    public static final C5VU A00 = new C5VU();

    public C5VU() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (C5VT c5vt : C5VT.A01) {
            builderA0O.put(c5vt.DBSerialValue, c5vt);
        }
        return builderA0O.build();
    }
}
