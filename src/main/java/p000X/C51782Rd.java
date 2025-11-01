package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2Rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51782Rd extends C0RQ implements Function1 {
    public final /* synthetic */ Object $cachedValue;
    public final /* synthetic */ Object $cachedValueInputs;
    public final /* synthetic */ String $globalKey;
    public final /* synthetic */ int $index;
    public final /* synthetic */ boolean $isLayoutState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51782Rd(Object obj, Object obj2, String str, int i, boolean z) {
        super(1);
        this.$globalKey = str;
        this.$index = i;
        this.$cachedValueInputs = obj;
        this.$cachedValue = obj2;
        this.$isLayoutState = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4BP c4bp = (C4BP) obj;
        C24750yX.A0G(c4bp, 0);
        c4bp.Ck0(this.$cachedValueInputs, this.$cachedValue, this.$globalKey, this.$index, this.$isLayoutState);
        return C0Es.A00;
    }
}
