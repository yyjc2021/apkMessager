package p000X;

import com.google.common.base.Function;

/* renamed from: X.2AH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2AH extends C2AA {
    public static final String __redex_internal_original_name = "AbstractTransformFuture$TransformFuture";

    @Override // p000X.C2AA
    public /* bridge */ /* synthetic */ Object A03(Object function, Object input) {
        return ((Function) function).apply(input);
    }

    @Override // p000X.C2AA
    public void A04(Object result) {
        set(result);
    }
}
