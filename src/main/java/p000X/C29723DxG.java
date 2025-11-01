package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.DxG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29723DxG extends C0RQ implements Function1 {
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $numItems;
    public final /* synthetic */ C27802D5c $peopleTabLogger;
    public final /* synthetic */ EGI $viewModel;
    public final /* synthetic */ C24624Bin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29723DxG(C27802D5c c27802D5c, EGI egi, C24624Bin c24624Bin, int i, int i2) {
        super(1);
        this.$viewModel = egi;
        this.$peopleTabLogger = c27802D5c;
        this.this$0 = c24624Bin;
        this.$index = i;
        this.$numItems = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        EnumC22669ApV enumC22669ApV = this.$viewModel.A01;
        AbstractC26469Ce4 abstractC26469Ce4 = AbstractC26469Ce4.$redex_init_class;
        int iOrdinal = enumC22669ApV.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            C27802D5c c27802D5c = this.$peopleTabLogger;
            CLL cll = this.this$0.A03;
            int i = this.$index;
            int i2 = this.$numItems;
            C24750yX.A0G(cll, 0);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27802D5c.A00), "messenger_pymm_impression_event");
            if (c62112rgA0A.isSampled()) {
                C2KO c2koA00 = C27802D5c.A00(cll);
                B1L b1l = new B1L();
                AbstractC22358AkJ.A15(C2KN.A0O, c2koA00, b1l);
                B1R b1r = new B1R();
                AbstractC22359AkK.A1F(b1r, i);
                B1O b1o = new B1O();
                AbstractC22352AkD.A1A(C2KS.A16, b1o);
                b1o.A06("num_items", C18N.A0l(i2));
                b1o.A02(b1r, "ranking");
                AbstractC22362AkN.A1F(b1l, b1o, c62112rgA0A);
            }
        }
        return C0Es.A00;
    }
}
