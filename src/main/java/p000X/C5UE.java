package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.5UE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5UE extends C0RQ implements Function1 {
    public final /* synthetic */ String $attribution;
    public final /* synthetic */ boolean $isLayoutState;
    public final /* synthetic */ C2JH $stateId;
    public final /* synthetic */ InterfaceC76693fn $updateBlock;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5UE(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        super(1);
        this.$stateId = c2jh;
        this.$updateBlock = interfaceC76693fn;
        this.$attribution = str;
        this.$isLayoutState = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4BP c4bp = (C4BP) obj;
        C24750yX.A0G(c4bp, 0);
        c4bp.DIA(this.$updateBlock, this.$stateId, this.$attribution, this.$isLayoutState);
        return C0Es.A00;
    }
}
