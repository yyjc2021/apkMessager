package p000X;

import android.text.TextUtils;

/* loaded from: classes9.dex */
public final class MXG {
    public long A00;
    public String A01;
    public String A02;

    public String toString() {
        String strA00 = AbstractC26438CdT.A00(this.A00);
        String str = this.A02;
        String strA0Z = TextUtils.isEmpty(str) ? "" : AbstractC10760Rg.A0Z(",scheme=", str);
        String str2 = this.A01;
        return AbstractC10760Rg.A12("{size=", strA00, strA0Z, TextUtils.isEmpty(str2) ? "" : AbstractC10760Rg.A0Z(",authority=", str2), "}");
    }
}
