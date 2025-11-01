package p000X;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GQZ {
    public DialogInterfaceC37358Hog A00;
    public final MigColorScheme A04;
    public final C273418w A03 = AbstractC165607oQ.A0N();
    public final C273418w A01 = AbstractC22354AkF.A0O();
    public final C273418w A02 = ECG.A0J();
    public final String A06 = AbstractC93744aC.A0k((HT1) C273418w.A0D(this.A03), 2132026101);
    public final String A05 = AbstractC93744aC.A0k((HT1) C273418w.A0D(this.A03), 2132022450);

    public GQZ(MigColorScheme migColorScheme) {
        this.A04 = migColorScheme;
    }

    public static final void A00(Context context, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, GQZ gqz, String str, String str2) throws Resources.NotFoundException {
        String strA0k = AbstractC93744aC.A0k((HT1) C273418w.A0D(gqz.A03), 2132019269);
        String strA0k2 = AbstractC93744aC.A0k((HT1) C273418w.A0D(gqz.A03), R.string.cancel);
        C273418w.A0G(gqz.A01);
        MigColorScheme migColorScheme = gqz.A04;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0J(str2);
        c23061AwO.A04();
        c23061AwO.A0E(onClickListener2, strA0k2);
        c23061AwO.A06(new GTI(onClickListener2, 2));
        c23061AwO.A0G(onClickListener, strA0k);
        if (str != null && str.length() != 0) {
            c23061AwO.A0P(str);
        }
        gqz.A00 = c23061AwO.A03();
    }

    public static final void A01(Context context, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, GQZ gqz, String str, String str2) throws Resources.NotFoundException {
        String strA0k = AbstractC93744aC.A0k((HT1) C273418w.A0D(gqz.A03), 2132034801);
        String strA0k2 = AbstractC93744aC.A0k((HT1) C273418w.A0D(gqz.A03), R.string.cancel);
        C273418w.A0G(gqz.A01);
        MigColorScheme migColorScheme = gqz.A04;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0J(str2);
        c23061AwO.A04();
        c23061AwO.A0E(onClickListener2, strA0k2);
        c23061AwO.A06(new GTI(onClickListener2, 3));
        c23061AwO.A0G(onClickListener, strA0k);
        if (str != null && str.length() != 0) {
            c23061AwO.A0P(str);
        }
        gqz.A00 = c23061AwO.A03();
    }

    public final void A02(Context context, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, User user) throws Resources.NotFoundException {
        String strA0l;
        Name name;
        boolean z = true;
        if (AbstractC93754aD.A1Y(this.A02) || (user != null && user.A05)) {
            strA0l = AbstractC93744aC.A0l((HT1) C273418w.A0D(this.A03), (user == null || (name = user.A0a) == null) ? null : name.A02(), 2132019244);
        } else {
            z = false;
            strA0l = ((HT1) C273418w.A0D(this.A03)).getString(2132019243);
        }
        C24750yX.A0F(strA0l);
        HT1 ht1 = (HT1) C273418w.A0D(this.A03);
        String strA0l2 = z ? AbstractC93744aC.A0l(ht1, this.A06, 2132019242) : ht1.getString(2132019241);
        C24750yX.A0F(strA0l2);
        A00(context, onClickListener, onClickListener2, this, strA0l, strA0l2);
    }

    public final void A03(Context context, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, String str, String str2, boolean z, boolean z2) throws Resources.NotFoundException {
        int i;
        Object[] objArr;
        String string;
        HT1 ht1;
        String string2;
        int i2;
        Object[] objArr2;
        if (z) {
            string = null;
            ht1 = (HT1) C273418w.A0D(this.A03);
            i2 = 2132030003;
            objArr2 = new Object[]{str2};
        } else {
            HT1 ht12 = (HT1) C273418w.A0D(this.A03);
            if (z2) {
                i = 2132030005;
                objArr = new Object[]{str2};
            } else {
                i = 2132019271;
                objArr = new Object[]{str};
            }
            string = ht12.getString(i, objArr);
            ht1 = (HT1) C273418w.A0D(this.A03);
            if (!z2) {
                string2 = ht1.getString(2132019270);
                C24750yX.A0C(string2);
                A00(context, onClickListener, onClickListener2, this, string, string2);
            }
            i2 = 2132030004;
            objArr2 = new Object[]{str};
        }
        string2 = ht1.getString(i2, objArr2);
        C24750yX.A0C(string2);
        A00(context, onClickListener, onClickListener2, this, string, string2);
    }
}
