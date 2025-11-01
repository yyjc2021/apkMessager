package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;

/* renamed from: X.4LD, reason: invalid class name */
/* loaded from: classes3.dex */
public class C4LD {
    public final float A00;
    public final int A01;
    public final EnumC38231l6 A02;
    public final EnumC36231hP A03;
    public final String A04;
    public final int A05;

    public C4LD(EnumC38231l6 enumC38231l6, EnumC36231hP enumC36231hP, String str, float f, int i) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(enumC36231hP, 3);
        this.A04 = str;
        this.A00 = f;
        this.A03 = enumC36231hP;
        this.A02 = enumC38231l6;
        this.A01 = i;
        this.A05 = Arrays.hashCode(new Object[]{str, Float.valueOf(f), enumC36231hP, enumC38231l6, Integer.valueOf(i)});
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4LD) {
                C4LD c4ld = (C4LD) obj;
                if (!C24750yX.areEqual(this.A04, c4ld.A04) || this.A00 != c4ld.A00 || this.A03 != c4ld.A03 || this.A02 != c4ld.A02 || this.A01 != c4ld.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A05;
    }

    public String toString() {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("id: %s -> score: %.4f, index: %d", this.A04, Float.valueOf(this.A00), Integer.valueOf(this.A01));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }
}
