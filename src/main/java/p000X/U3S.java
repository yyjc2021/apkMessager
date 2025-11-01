package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3S extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Function2 $content;
    public final /* synthetic */ String $name;
    public final /* synthetic */ String $tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3S(String str, String str2, Function2 function2, int i) {
        super(2);
        this.$tag = str;
        this.$name = str2;
        this.$content = function2;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        AbstractC58494TJn.A00(AbstractC56224RyX.A0R(obj, obj2), this.$tag, this.$name, this.$content, AbstractC58458THb.A00(this.$$changed));
        return C0Es.A00;
    }
}
