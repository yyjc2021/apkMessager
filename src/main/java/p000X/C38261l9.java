package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;

/* renamed from: X.1l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38261l9 extends C4LD {
    public final String A00;
    public final int A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38261l9(EnumC38231l6 enumC38231l6, EnumC36231hP enumC36231hP, String str, String str2, float f, int i) {
        super(enumC38231l6, enumC36231hP, str, f, i);
        C24750yX.A0G(str, 1);
        this.A00 = str2;
        this.A01 = Arrays.hashCode(new Object[]{str, Float.valueOf(f), enumC36231hP, enumC38231l6, str2, Integer.valueOf(i)});
    }

    @Override // p000X.C4LD
    public int hashCode() {
        return this.A01;
    }

    @Override // p000X.C4LD
    public String toString() {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("id: %s -> score: %.4f, requestId: %s, index: %d", this.A04, Float.valueOf(super.A00), this.A00, Integer.valueOf(super.A01));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }
}
