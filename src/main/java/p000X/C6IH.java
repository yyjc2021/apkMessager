package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import redex.C$StoreFenceHelper;

/* renamed from: X.6IH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6IH extends C7c1 {
    public boolean A00 = false;
    public boolean A01;

    public C6IH(boolean z) {
        this.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C7c1
    public String toString() {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s: %s", super.toString(), Boolean.valueOf(this.A01));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }
}
