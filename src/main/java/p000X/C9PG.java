package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.DollarIconEditText;

/* renamed from: X.9PG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A04;

    public C9PG() {
        super("PaymentsBubblePaymentRequestMedia");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        MigColorScheme migColorScheme = this.A01;
        String str = this.A02;
        String str2 = this.A03;
        String str3 = this.A04;
        AbstractC165617oR.A11(view, migColorScheme.CsG(new C2O6(-328966, -14408668)));
        if (!AbstractC29281Ij.A0A(str2)) {
            DollarIconEditText dollarIconEditText = (DollarIconEditText) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c3);
            dollarIconEditText.setVisibility(0);
            dollarIconEditText.A03(str2);
            dollarIconEditText.setColor(migColorScheme.B7S());
            dollarIconEditText.A04(str);
            dollarIconEditText.A00 = 0.5f;
        }
        if (AbstractC29281Ij.A0A(str3)) {
            return;
        }
        TextView textView = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10e7);
        textView.setVisibility(0);
        textView.setText(str3);
        textView.setTextColor(migColorScheme.B7S());
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        ((DollarIconEditText) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c3)).A03("");
        AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c3).setVisibility(8);
        ((TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10e7)).setText("");
        AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10e7).setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C9PG c9pg = (C9PG) c1gb;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c9pg.A01;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                String str = this.A02;
                String str2 = c9pg.A02;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c9pg.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                String str3 = this.A03;
                String str4 = c9pg.A03;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
                String str5 = this.A04;
                String str6 = c9pg.A04;
                if (str5 != null) {
                    if (!str5.equals(str6)) {
                        return false;
                    }
                } else if (str6 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0616, (ViewGroup) null);
    }
}
