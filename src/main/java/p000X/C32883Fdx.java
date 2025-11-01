package p000X;

import android.content.res.Resources;
import com.facebook.user.model.User;

/* renamed from: X.Fdx */
/* loaded from: classes7.dex */
public final class C32883Fdx {
    public C1Ae A00;
    public C40321pS A01;
    public HT1 A02;

    public final String A00(User user, boolean z) throws Resources.NotFoundException {
        HT1 ht1;
        int i;
        String strA0l;
        if (z) {
            ht1 = this.A02;
            i = 2132026203;
        } else {
            if (user != null) {
                strA0l = AbstractC93744aC.A0l(this.A02, user.A0a.A03(), 2132026205);
                C24750yX.A0F(strA0l);
                return strA0l;
            }
            ht1 = this.A02;
            i = 2132026204;
        }
        strA0l = ht1.getString(i);
        C24750yX.A0F(strA0l);
        return strA0l;
    }
}
