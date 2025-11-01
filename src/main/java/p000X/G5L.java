package p000X;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public final class G5L {
    public final JY9 A00;
    public final C273418w A01;
    public final C273418w A02;
    public final HPK A03;
    public final boolean A04;
    public final View A05;
    public final FbUserSession A06;
    public final MigColorScheme A07;

    public G5L(View view, FbUserSession fbUserSession, HPK hpk, MigColorScheme migColorScheme, boolean z) {
        C18P.A1I(fbUserSession, view);
        C24750yX.A0G(migColorScheme, 5);
        this.A06 = fbUserSession;
        this.A05 = view;
        this.A03 = hpk;
        this.A04 = z;
        this.A07 = migColorScheme;
        C273418w c273418wA00 = C273318u.A00(68400);
        this.A02 = c273418wA00;
        this.A01 = AbstractC165607oQ.A0M();
        C273418w.A0G(c273418wA00);
        EOX eoxA00 = GQ3.A00(view, migColorScheme, 0);
        C37365Hoo c37365HooA02 = eoxA00.A02();
        K2O k2o = eoxA00.A04;
        c37365HooA02.inflate(R.menu._name_removed__res_0x7f0f0003, k2o);
        k2o.findItem(R.id._name_removed__res_0x7f0b0892).setIcon(AbstractC22356AkH.A09(z ? EnumC34131dQ.A1U : EnumC34131dQ.A5X, AbstractC165617oR.A0D(this.A01), migColorScheme)).setTitle(z ? 2132019640 : 2132019639);
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A01);
        if (z) {
            k2o.findItem(R.id._name_removed__res_0x7f0b13e8).setIcon(AbstractC22356AkH.A09(EnumC34131dQ.A5X, c45761zkA0D, migColorScheme)).setTitle(2132019639);
        } else {
            Drawable drawableA0A = c45761zkA0D.A0A(EnumC34131dQ.A1U, migColorScheme.Ak7());
            SpannableString spannableString = new SpannableString(view.getContext().getString(2132019640));
            spannableString.setSpan(new ForegroundColorSpan(migColorScheme.Ak8()), 0, spannableString.length(), 33);
            k2o.findItem(R.id._name_removed__res_0x7f0b13e8).setIcon(drawableA0A).setTitle(spannableString).setEnabled(false);
        }
        eoxA00.A01 = new C34532Gb4(this, 2);
        if (Build.VERSION.SDK_INT >= 29) {
            eoxA00.A00();
        }
        this.A00 = eoxA00;
    }
}
