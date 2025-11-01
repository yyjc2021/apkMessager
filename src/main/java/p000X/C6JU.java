package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.6JU */
/* loaded from: classes4.dex */
public final class C6JU extends C7c1 {
    public final int A00;
    public final EnumC105054wK A01;

    public C6JU(EnumC105054wK enumC105054wK, int i) {
        C24750yX.A0G(enumC105054wK, 1);
        this.A01 = enumC105054wK;
        this.A00 = i;
    }

    @Override // p000X.C7c1
    public String toString() {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s: %s, lastStartPosition: %d", super.toString(), this.A01, Integer.valueOf(this.A00));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }
}
