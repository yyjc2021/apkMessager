package p000X;

import android.text.TextUtils;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;

/* loaded from: classes8.dex */
public final class IF1 extends C0JW {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final TextUtils.TruncateAt A04;
    public final K6A A05;
    public final C29W A06;
    public final EnumC49722Gy A07;
    public final Integer A08;
    public final Integer A09;
    public final Integer A0A;
    public final Integer A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public /* synthetic */ IF1(TextUtils.TruncateAt truncateAt, K6A k6a, C29W c29w, EnumC49722Gy enumC49722Gy, Integer num, int i, int i2, int i3, boolean z, boolean z2) {
        z = (i3 & 1) != 0 ? false : z;
        z2 = (i3 & 2) != 0 ? false : z2;
        enumC49722Gy = (i3 & 4) != 0 ? EnumC49722Gy.A04 : enumC49722Gy;
        truncateAt = (i3 & 8) != 0 ? TextUtils.TruncateAt.END : truncateAt;
        i = (i3 & 32) != 0 ? Integer.MIN_VALUE : i;
        i2 = (i3 & 64) != 0 ? Integer.MAX_VALUE : i2;
        k6a = (i3 & 256) != 0 ? null : k6a;
        Integer num2 = C0RG.A00;
        num = (i3 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? num2 : num;
        c29w = (i3 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? C29W.A04 : c29w;
        AbstractC22360AkL.A1O(enumC49722Gy, truncateAt);
        AbstractC165617oR.A1W(num2, 11, num);
        AbstractC22360AkL.A1R(num2, c29w);
        C24750yX.A0G(num2, 15);
        this.A0D = z;
        this.A0E = z2;
        this.A07 = enumC49722Gy;
        this.A04 = truncateAt;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = 9221401712017801216L;
        this.A05 = k6a;
        this.A0A = num2;
        this.A08 = num;
        this.A0B = num2;
        this.A06 = c29w;
        this.A09 = num2;
        this.A03 = 9221401712017801216L;
        this.A0C = true;
    }
}
