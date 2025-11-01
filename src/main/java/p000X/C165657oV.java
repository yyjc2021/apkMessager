package p000X;

import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7oV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165657oV extends C0RQ implements Function1 {
    public final /* synthetic */ C127105yr $advancedListFormatConfig;
    public final /* synthetic */ C127095yq $headingFormatConfig;
    public final /* synthetic */ Integer $incomingBlockQuoteStyle;
    public final /* synthetic */ Integer $inlineCodeTextSizePx;
    public final /* synthetic */ Integer $outgoingBlockQuoteStyle;
    public final /* synthetic */ Integer $primaryTextColor;
    public final /* synthetic */ EnumC1517478e $richTextFormatTarget;
    public final /* synthetic */ Integer $secondaryTextColor;
    public final /* synthetic */ boolean $shouldApplyBlockFormatters;
    public final /* synthetic */ boolean $shouldApplyCodeFormatters;
    public final /* synthetic */ boolean $shouldApplyListFormatters;
    public final /* synthetic */ boolean $shouldApplyMonospaceFormatter;
    public final /* synthetic */ boolean $shouldApplyURLFormatter;
    public final /* synthetic */ Integer $tertiaryTextColor;
    public final /* synthetic */ C140626hx $this_richTextFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165657oV(C127105yr c127105yr, C127095yq c127095yq, C140626hx c140626hx, EnumC1517478e enumC1517478e, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(1);
        this.$this_richTextFeature = c140626hx;
        this.$primaryTextColor = num;
        this.$secondaryTextColor = num2;
        this.$tertiaryTextColor = num3;
        this.$inlineCodeTextSizePx = num4;
        this.$outgoingBlockQuoteStyle = num5;
        this.$incomingBlockQuoteStyle = num6;
        this.$shouldApplyCodeFormatters = z;
        this.$shouldApplyBlockFormatters = z2;
        this.$shouldApplyListFormatters = z3;
        this.$shouldApplyMonospaceFormatter = z4;
        this.$shouldApplyURLFormatter = z5;
        this.$headingFormatConfig = c127095yq;
        this.$advancedListFormatConfig = c127105yr;
        this.$richTextFormatTarget = enumC1517478e;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list = (List) obj;
        C24750yX.A0G(list, 0);
        Context contextAZ5 = this.$this_richTextFeature.AZ5();
        Integer num = this.$primaryTextColor;
        int iIntValue = num != null ? num.intValue() : -1;
        Integer num2 = this.$secondaryTextColor;
        int iIntValue2 = num2 != null ? num2.intValue() : -1;
        Integer num3 = this.$tertiaryTextColor;
        int iIntValue3 = num3 != null ? num3.intValue() : -1;
        Integer num4 = this.$inlineCodeTextSizePx;
        int iIntValue4 = num4 != null ? num4.intValue() : -1;
        Integer num5 = this.$outgoingBlockQuoteStyle;
        int iIntValue5 = num5 != null ? num5.intValue() : 1;
        Integer num6 = this.$incomingBlockQuoteStyle;
        int iIntValue6 = num6 != null ? num6.intValue() : -1;
        list.add(new C167717sz(contextAZ5, new C54212bL(contextAZ5, this.$advancedListFormatConfig, this.$headingFormatConfig, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, this.$shouldApplyCodeFormatters, this.$shouldApplyBlockFormatters, this.$shouldApplyListFormatters, this.$shouldApplyMonospaceFormatter, this.$shouldApplyURLFormatter, false, false), ((InterfaceC22349AkA) this.$this_richTextFeature.A07).Af7(), this.$richTextFormatTarget));
        return C0Es.A00;
    }
}
