package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3Z extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ InterfaceC60216UDy $buttons;
    public final /* synthetic */ AbstractC26053CPw $imageData;
    public final /* synthetic */ String $subtitle;
    public final /* synthetic */ String $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3Z(AbstractC26053CPw abstractC26053CPw, String str, String str2, InterfaceC60216UDy interfaceC60216UDy, int i) {
        super(2);
        this.$title = str;
        this.$subtitle = str2;
        this.$imageData = abstractC26053CPw;
        this.$buttons = interfaceC60216UDy;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        AbstractC57480SoD.A00(AbstractC56224RyX.A0R(obj, obj2), this.$imageData, this.$title, this.$subtitle, this.$buttons, AbstractC58458THb.A00(this.$$changed));
        return C0Es.A00;
    }
}
