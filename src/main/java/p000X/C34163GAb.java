package p000X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;

/* renamed from: X.GAb */
/* loaded from: classes7.dex */
public final class C34163GAb {
    public int A00;
    public Fragment A01;
    public String A02;
    public final C0X0 A03;

    public C34163GAb(FragmentActivity fragmentActivity) {
        C24750yX.A0G(fragmentActivity, 1);
        C0X0 c0x0BH4 = fragmentActivity.BH4();
        C24750yX.A0C(c0x0BH4);
        this.A03 = c0x0BH4;
        this.A00 = R.id._name_removed__res_0x7f0b08f6;
    }

    public final void A00() {
        C0A7 c0a7A0F = ECF.A0F(this.A03);
        Fragment fragment = this.A01;
        if (fragment == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String canonicalName = fragment.getClass().getCanonicalName();
        int i = this.A00;
        Fragment fragment2 = this.A01;
        if (fragment2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c0a7A0F.A0S(fragment2, canonicalName, i);
        c0a7A0F.A0X(this.A02);
        c0a7A0F.A06();
    }
}
