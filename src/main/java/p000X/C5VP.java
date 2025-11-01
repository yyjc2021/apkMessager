package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5VP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VP extends C0RQ implements Function0 {
    public static final C5VP A00 = new C5VP();

    public C5VP() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (C5VO c5vo : C5VO.A01) {
            builderA0O.put(c5vo.DBSerialValue, c5vo);
        }
        return builderA0O.build();
    }
}
