package p000X;

import android.content.res.Resources;
import com.facebook.user.model.User;

/* renamed from: X.G7p */
/* loaded from: classes7.dex */
public final class C34117G7p {
    public final C273418w A00 = AbstractC165607oQ.A0N();

    public final String A00(User user) throws Resources.NotFoundException {
        String string;
        if (user.A05) {
            C0M4 c0m4 = this.A00.A00;
            string = AbstractC93744aC.A0l((Resources) c0m4.get(), ECG.A0x((Resources) c0m4.get()), 2132020727);
        } else if (user.A0C()) {
            String str = user.A1b;
            if (str != null && !AbstractC18130li.A0Q(str)) {
                return String.valueOf(str);
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String str2 = user.A1S;
            if (str2 != null && !AbstractC18130li.A0Q(str2) && !str2.equals(AbstractC22353AkE.A0z(user))) {
                sbA0k.append(str2);
                sbA0k.append(" \u2022 ");
            }
            string = AnonymousClass001.A0e(AbstractC93744aC.A06(this.A00).getString(2132020726), sbA0k);
        } else {
            string = AbstractC93744aC.A06(this.A00).getString(2132020725);
        }
        C24750yX.A0C(string);
        return string;
    }
}
