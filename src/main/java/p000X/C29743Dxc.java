package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxc */
/* loaded from: classes6.dex */
public final class C29743Dxc extends C0RQ implements Function1 {
    public final /* synthetic */ String $contextType;
    public final /* synthetic */ CLL $currentSegment;
    public final /* synthetic */ C1075453g $didFireContainerImpression;
    public final /* synthetic */ int $index;
    public final /* synthetic */ InterfaceC30048E6l $item;
    public final /* synthetic */ int $numItems;
    public final /* synthetic */ EnumC81763qp $presenceStatus;
    public final /* synthetic */ Double $rankingScore;
    public final /* synthetic */ C25189Bru this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29743Dxc(EnumC81763qp enumC81763qp, C1075453g c1075453g, C25189Bru c25189Bru, InterfaceC30048E6l interfaceC30048E6l, CLL cll, Double d, String str, int i, int i2) {
        super(1);
        this.this$0 = c25189Bru;
        this.$currentSegment = cll;
        this.$presenceStatus = enumC81763qp;
        this.$contextType = str;
        this.$index = i;
        this.$numItems = i2;
        this.$item = interfaceC30048E6l;
        this.$rankingScore = d;
        this.$didFireContainerImpression = c1075453g;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C27802D5c c27802D5c = (C27802D5c) C273418w.A0D(this.this$0.A00);
        CLL cll = this.$currentSegment;
        c27802D5c.A04(this.$presenceStatus, this.$item, cll, this.$rankingScore, this.$contextType, this.$index, this.$numItems);
        if (!AbstractC22360AkL.A1X(this.$didFireContainerImpression)) {
            ((C27802D5c) C273418w.A0D(this.this$0.A00)).A03(null, C2KS.A0n, this.$currentSegment);
            this.$didFireContainerImpression.A00();
        }
        return C0Es.A00;
    }
}
