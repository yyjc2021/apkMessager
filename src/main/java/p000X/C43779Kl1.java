package p000X;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.stringformat.StringFormatUtil;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43779Kl1 extends C0RQ implements Function1 {

    /* renamed from: $c */
    public final /* synthetic */ C41681s6 f2592$c;
    public final /* synthetic */ C40952JZh $config;
    public final /* synthetic */ boolean $isItemSelected;
    public final /* synthetic */ int $itemIndex;
    public final /* synthetic */ EnumC39947IxU $style;
    public final /* synthetic */ int $totalItemCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43779Kl1(EnumC39947IxU enumC39947IxU, C41681s6 c41681s6, C40952JZh c40952JZh, int i, int i2, boolean z) {
        super(1);
        this.$style = enumC39947IxU;
        this.$isItemSelected = z;
        this.f2592$c = c41681s6;
        this.$config = c40952JZh;
        this.$itemIndex = i;
        this.$totalItemCount = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C27632Cyy c27632Cyy = (C27632Cyy) obj;
        AbstractC165637oT.A1C(c27632Cyy);
        int iOrdinal = this.$style.ordinal();
        if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6 || iOrdinal == 7 || iOrdinal == 8) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
            accessibilityNodeInfoCompatA02.A02.setSelected(this.$isItemSelected);
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA022 = c27632Cyy.A02();
        C41681s6 c41681s6 = this.f2592$c;
        C40952JZh c40952JZh = this.$config;
        int i = this.$itemIndex;
        String strA0D = c41681s6.A0E.A0D(2132022719, AnonymousClass001.A1a(Integer.valueOf(i), this.$totalItemCount));
        String str = c40952JZh.A02;
        if (str == null) {
            str = c40952JZh.A03;
            C24750yX.A0C(str);
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s", str, strA0D);
        C24750yX.A0F(strLocaleSafe);
        accessibilityNodeInfoCompatA022.A02.setTooltipText(strLocaleSafe);
        return C0Es.A00;
    }
}
