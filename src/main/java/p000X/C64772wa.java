package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64772wa extends C0RQ implements Function1 {
    public final /* synthetic */ String $attribution;
    public final /* synthetic */ String $globalKey;
    public final /* synthetic */ boolean $isLayoutState;
    public final /* synthetic */ C52122Sr $stateUpdate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C64772wa(C52122Sr c52122Sr, String str, String str2, boolean z) {
        super(1);
        this.$globalKey = str;
        this.$stateUpdate = c52122Sr;
        this.$attribution = str2;
        this.$isLayoutState = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4BP c4bp = (C4BP) obj;
        C24750yX.A0G(c4bp, 0);
        c4bp.DJH(this.$stateUpdate, this.$globalKey, this.$attribution, this.$isLayoutState);
        return C0Es.A00;
    }
}
