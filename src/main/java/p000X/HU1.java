package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class HU1 extends C0RQ implements Function2 {
    public final /* synthetic */ Object $default$inlined;
    public final /* synthetic */ C45441zC $dynamicValue;
    public final /* synthetic */ C03G $listener;
    public final /* synthetic */ C0K0 $setter$inlined;
    public final /* synthetic */ C0K0 $setter$inlined$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HU1(C45441zC c45441zC, Object obj, C03G c03g, C0K0 c0k0, C0K0 c0k02) {
        super(2);
        this.$dynamicValue = c45441zC;
        this.$listener = c03g;
        this.$setter$inlined = c0k0;
        this.$setter$inlined$1 = c0k02;
        this.$default$inlined = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C24750yX.A0G(obj2, 1);
        C45441zC c45441zC = this.$dynamicValue;
        if (c45441zC != null) {
            C03G c03g = this.$listener;
            Object c42477K9b = c03g.element;
            if (c42477K9b == null) {
                c42477K9b = new C42477K9b(1, this.$setter$inlined, obj2, c45441zC);
                c03g.element = c42477K9b;
            }
            c45441zC.A01.add(c42477K9b);
            ((Function2) this.$setter$inlined).invoke(obj2, this.$dynamicValue.A00);
        }
        C45441zC c45441zC2 = this.$dynamicValue;
        return new C2K7(new C22534AnD(2, obj2, this.$default$inlined, this.$listener, this.$setter$inlined$1, c45441zC2));
    }
}
