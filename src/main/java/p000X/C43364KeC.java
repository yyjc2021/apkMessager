package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43364KeC extends C0RQ implements Function0 {
    public final /* synthetic */ int $extraPaddingPx;
    public final /* synthetic */ long $fallbackPadding;
    public final /* synthetic */ C479229a $this_useNavBarPadding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43364KeC(C479229a c479229a, int i, long j) {
        super(0);
        this.$this_useNavBarPadding = c479229a;
        this.$fallbackPadding = j;
        this.$extraPaddingPx = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Context contextA0R;
        C0A1 c0a1A00;
        C0PO c0poA0o;
        Context contextA00 = AbstractC480329m.A00(this.$this_useNavBarPadding);
        if (!(contextA00 instanceof Activity)) {
            if (contextA00 instanceof ContextThemeWrapper) {
                Context contextA002 = AbstractC480329m.A00(this.$this_useNavBarPadding);
                C24750yX.A0K(contextA002, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
                contextA0R = AbstractC36435HSq.A0R(contextA002);
                if (contextA0R instanceof Activity) {
                }
                return AbstractC22352AkD.A0f(jA07);
            }
            return AbstractC22352AkD.A0f(jA07);
        }
        contextA0R = AbstractC480329m.A00(this.$this_useNavBarPadding);
        C24750yX.A0K(contextA0R, C18M.A00(2));
        Activity activity = (Activity) contextA0R;
        long jA07 = (activity == null || (c0a1A00 = AbstractC09630Lu.A00(AbstractC22355AkG.A0B(activity))) == null || (c0poA0o = AbstractC36435HSq.A0o(c0a1A00, 2)) == null) ? this.$fallbackPadding : AbstractC165617oR.A07(this.$extraPaddingPx + c0poA0o.A00);
        return AbstractC22352AkD.A0f(jA07);
    }
}
