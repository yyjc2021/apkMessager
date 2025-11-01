package p000X;

import com.google.common.base.MoreObjects;

/* loaded from: classes8.dex */
public final class JZM {
    public EnumC39799Iv6 A00;
    public EnumC39851Ivw A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public static boolean A00(JZM jzm) {
        return jzm.A00.equals(EnumC39799Iv6.A05);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                JZM jzm = (JZM) obj;
                if (this.A00 != jzm.A00 || this.A01 != jzm.A01 || this.A02 != jzm.A02 || this.A03 != jzm.A03 || this.A04 != jzm.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A00, this.A01, Boolean.valueOf(this.A02));
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("visibility", this.A00);
        stringHelper.add("mode", this.A01);
        stringHelper.add("isDoodlePresent", this.A02);
        stringHelper.add("isEditingPresent", this.A03);
        stringHelper.add("isEffectApplied", this.A04);
        return C24750yX.A03(stringHelper);
    }
}
