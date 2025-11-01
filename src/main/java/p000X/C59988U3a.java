package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3a */
/* loaded from: classes11.dex */
public final class C59988U3a extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ BTL $cta;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ String $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59988U3a(UCC ucc, BTL btl, String str, int i, int i2) {
        super(2);
        this.$title = str;
        this.$modifier = ucc;
        this.$cta = btl;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        AbstractC58552TNo.A01(AbstractC56224RyX.A0R(obj, obj2), this.$modifier, this.$cta, this.$title, AbstractC58458THb.A00(this.$$changed), this.$$default);
        return C0Es.A00;
    }
}
