package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2Rc, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Rc extends C0RQ implements Function1 {
    public final /* synthetic */ Object $cachedValueInputs;
    public final /* synthetic */ String $globalKey;
    public final /* synthetic */ int $index;
    public final /* synthetic */ boolean $isLayoutState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2Rc(Object obj, String str, int i, boolean z) {
        super(1);
        this.$globalKey = str;
        this.$index = i;
        this.$cachedValueInputs = obj;
        this.$isLayoutState = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4BP c4bp = (C4BP) obj;
        C24750yX.A0G(c4bp, 0);
        return c4bp.AdD(this.$cachedValueInputs, this.$globalKey, this.$index, this.$isLayoutState);
    }
}
