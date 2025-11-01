package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4NL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4NL extends C0RQ implements Function0 {
    public final /* synthetic */ C41681s6 $c$inlined;
    public final /* synthetic */ C466623n $resolveContext$inlined;
    public final /* synthetic */ C03G $result;
    public final /* synthetic */ C4DG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C4NL(C41681s6 c41681s6, C4DG c4dg, C466623n c466623n, C03G c03g) {
        super(0);
        this.$result = c03g;
        this.$c$inlined = c41681s6;
        this.$resolveContext$inlined = c466623n;
        this.this$0 = c4dg;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C03G c03g = this.$result;
        C41681s6 c41681s6 = this.$c$inlined;
        C24750yX.A0G(c41681s6, 1);
        C49352Fl c49352Fl = new C49352Fl(c41681s6);
        if (!c49352Fl.A05) {
            throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
        }
        c49352Fl.A05 = false;
        try {
            c49352Fl.A02 = this.$resolveContext$inlined;
            C2G1 c2g1A0A = this.this$0.A0A(c49352Fl);
            c49352Fl.A02 = null;
            if (c49352Fl.A00) {
                AbstractC89014Dc.A01(c2g1A0A);
            }
            c03g.element = new AnonymousClass297(c49352Fl.A03, c2g1A0A, c49352Fl.A04);
            return C0Es.A00;
        } catch (Throwable th) {
            c49352Fl.A02 = null;
            throw th;
        }
    }
}
