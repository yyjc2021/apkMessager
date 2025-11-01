package p000X;

import android.content.res.Resources;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Iyl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40021Iyl {
    BIG(0, C01892.fb_fab_big, C01882._name_removed__res_0x7f190039),
    SMALL(1, C01892.fb_fab_small, C01882._name_removed__res_0x7f19001a),
    MEDIUM(2, C01892.fb_fab_big, C01882._name_removed__res_0x7f190092);

    public int attrEnumValue;
    public int fillSizeDimen;
    public int shadowDrawableResource;

    EnumC40021Iyl(int i, int i2, int i3) {
        this.attrEnumValue = i;
        this.shadowDrawableResource = i2;
        this.fillSizeDimen = i3;
    }

    public int A00(Resources resources) {
        return (int) (resources.getDimension(this.fillSizeDimen) + (resources.getDimension(2132344837) * 2.0f));
    }
}
