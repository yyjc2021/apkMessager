package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.92N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C92N extends C0RQ implements Function0 {
    public final /* synthetic */ Integer $disabledContentDescription;
    public final /* synthetic */ boolean $enableLongPress;
    public final /* synthetic */ Integer $enabledAndCheckedContentDescription;
    public final /* synthetic */ Integer $enabledContentDescription;
    public final /* synthetic */ EnumC34131dQ $iconName;
    public final /* synthetic */ EnumC34131dQ $iconNameForChecked;
    public final /* synthetic */ int $idRes;
    public final /* synthetic */ boolean $isPrivacyAware;
    public final /* synthetic */ int $label;
    public final /* synthetic */ ImageView.ScaleType $scaleType = null;
    public final /* synthetic */ C189968xA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C92N(EnumC34131dQ enumC34131dQ, EnumC34131dQ enumC34131dQ2, C189968xA c189968xA, Integer num, Integer num2, Integer num3, int i, int i2, boolean z, boolean z2) {
        super(0);
        this.this$0 = c189968xA;
        this.$iconName = enumC34131dQ;
        this.$iconNameForChecked = enumC34131dQ2;
        this.$idRes = i;
        this.$label = i2;
        this.$enabledContentDescription = num;
        this.$enabledAndCheckedContentDescription = num2;
        this.$disabledContentDescription = num3;
        this.$enableLongPress = z;
        this.$isPrivacyAware = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Drawable drawableA0A = AbstractC165617oR.A0D(this.this$0.A06).A0A(this.$iconName, AbstractC165627oS.A0o(this.this$0.A05).BOc());
        Drawable drawableA0A2 = AbstractC165617oR.A0D(this.this$0.A06).A0A(this.$iconNameForChecked, AbstractC165627oS.A0o(this.this$0.A05).BOc());
        Drawable drawableA0A3 = AbstractC165617oR.A0D(this.this$0.A06).A0A(this.$iconName, AbstractC165627oS.A0o(this.this$0.A05).Ak6());
        Function1 function1 = this.this$0.A0I;
        int i = this.$idRes;
        int i2 = this.$label;
        return new S1N(drawableA0A, drawableA0A3, drawableA0A2, this.$scaleType, this.$enabledContentDescription, this.$enabledAndCheckedContentDescription, this.$disabledContentDescription, function1, i, i2, this.$enableLongPress, this.$isPrivacyAware);
    }
}
