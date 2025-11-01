package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3b */
/* loaded from: classes11.dex */
public final class C59989U3b extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ boolean $checked;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ UCC $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59989U3b(UCC ucc, int i, int i2, boolean z, boolean z2) {
        super(2);
        this.$modifier = ucc;
        this.$checked = z;
        this.$enabled = z2;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        AbstractC57485SoI.A00(AbstractC56224RyX.A0R(obj, obj2), this.$modifier, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$checked, this.$enabled);
        return C0Es.A00;
    }
}
