package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Kos */
/* loaded from: classes8.dex */
public final class C43997Kos extends C0RQ implements Function2 {
    public final /* synthetic */ C120855mo $lazyCollectionController;
    public final /* synthetic */ C2JG $mapMarkerClickedIndex;
    public final /* synthetic */ double $scrollOffsetPx;
    public final /* synthetic */ IM3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43997Kos(C2JG c2jg, C120855mo c120855mo, IM3 im3, double d) {
        super(2);
        this.$mapMarkerClickedIndex = c2jg;
        this.this$0 = im3;
        this.$scrollOffsetPx = d;
        this.$lazyCollectionController = c120855mo;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int iA01 = AnonymousClass001.A01(obj);
        AbstractC22353AkE.A1N(this.$mapMarkerClickedIndex, iA01);
        this.$lazyCollectionController.A01(iA01, AnonymousClass001.A01((iA01 == 0 || iA01 == AnonymousClass001.A05(this.this$0.A02.A03)) ? AbstractC93734aB.A10() : Double.valueOf(this.$scrollOffsetPx)));
        return C0Es.A00;
    }
}
