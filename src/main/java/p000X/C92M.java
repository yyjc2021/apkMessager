package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.92M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C92M extends C0RQ implements Function0 {
    public final /* synthetic */ Integer $disabledContentDescription;
    public final /* synthetic */ int $enabledContentDescription;
    public final /* synthetic */ EnumC34131dQ $iconName;
    public final /* synthetic */ int $idRes;
    public final /* synthetic */ int $label;
    public final /* synthetic */ ImageView.ScaleType $scaleType = null;
    public final /* synthetic */ C189968xA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C92M(EnumC34131dQ enumC34131dQ, C189968xA c189968xA, Integer num, int i, int i2, int i3) {
        super(0);
        this.this$0 = c189968xA;
        this.$iconName = enumC34131dQ;
        this.$idRes = i;
        this.$label = i2;
        this.$enabledContentDescription = i3;
        this.$disabledContentDescription = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Drawable drawableA0A = AbstractC165617oR.A0D(this.this$0.A06).A0A(this.$iconName, AbstractC165627oS.A0o(this.this$0.A05).BOc());
        Drawable drawableA0A2 = AbstractC165617oR.A0D(this.this$0.A06).A0A(this.$iconName, AbstractC165627oS.A0o(this.this$0.A05).Ak6());
        Function1 function1 = this.this$0.A0I;
        int i = this.$idRes;
        int i2 = this.$label;
        return new C56309S0b(drawableA0A, drawableA0A2, this.$scaleType, Integer.valueOf(this.$enabledContentDescription), this.$disabledContentDescription, function1, i, i2);
    }
}
