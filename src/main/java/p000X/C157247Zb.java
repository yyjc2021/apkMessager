package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157247Zb {
    public int A00;
    public int A01;
    public int A02;
    public Uri A03;
    public String A04;

    @NeverInline
    public C157247Zb(C157227Yy c157227Yy) {
        this.A04 = c157227Yy.A04;
        this.A01 = c157227Yy.A01;
        this.A00 = c157227Yy.A00;
        this.A02 = c157227Yy.A02;
        this.A03 = c157227Yy.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C157247Zb)) {
            return false;
        }
        C157247Zb c157247Zb = (C157247Zb) obj;
        return C24750yX.areEqual(this.A04, c157247Zb.A04) && this.A01 == c157247Zb.A01 && this.A00 == c157247Zb.A00 && this.A02 == c157247Zb.A02 && C24750yX.areEqual(this.A03, c157247Zb.A03);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, Integer.valueOf(this.A01), Integer.valueOf(this.A00), Integer.valueOf(this.A02), this.A03});
    }
}
