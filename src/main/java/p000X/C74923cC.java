package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3cC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74923cC extends C0RQ implements Function0 {
    public static final C74923cC A00 = new C74923cC();

    public C74923cC() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (C39N c39n : C39N.values()) {
            builderA0O.put(c39n.serverConstant, c39n);
        }
        return builderA0O.build();
    }
}
