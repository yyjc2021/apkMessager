package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.stringformat.StringFormatUtil;
import redex.C$StoreFenceHelper;

/* renamed from: X.CsA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27295CsA {
    public final String A00;
    public final String A01;
    public final String A02;
    public final C26084CRc A03;

    public C27295CsA(Context context, EC4 ec4) throws Resources.NotFoundException {
        String string;
        Resources resources;
        int i;
        C24750yX.A0G(ec4, 1);
        C26084CRc c26084CRc = new C26084CRc();
        c26084CRc.A00 = context.getResources();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c26084CRc;
        C25804CDq c25804CDq = (C25804CDq) ec4;
        String string2 = c25804CDq.A00 > 0 ? c25804CDq.A02 : context.getString(2132031017);
        C24750yX.A0F(string2);
        this.A01 = string2;
        long j = c25804CDq.A01;
        if (j > 0) {
            int i2 = (int) j;
            if (i2 < 2048) {
                resources = c26084CRc.A00;
                i = 2132018640;
            } else {
                i2 /= 1024;
                if (i2 < 2048) {
                    resources = c26084CRc.A00;
                    i = 2132018641;
                } else {
                    i2 /= 1024;
                    resources = c26084CRc.A00;
                    i = 2132018642;
                }
            }
            string = resources.getString(i, AnonymousClass001.A1Z(i2));
        } else {
            string = context.getString(2132031017);
        }
        C24750yX.A0F(string);
        this.A00 = string;
        C24750yX.A0C(AbstractC165617oR.A0s(context, string, string2, 2132018643));
        String strLocaleSafe = j > 0 ? StringFormatUtil.formatStrLocaleSafe(context.getString(2132026912), string) : context.getString(2132026914);
        C24750yX.A0F(strLocaleSafe);
        this.A02 = strLocaleSafe;
    }
}
