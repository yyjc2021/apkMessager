package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.layout.SegmentedLinearLayout;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.widget.text.BetterTextView;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes9.dex */
public final class LMD extends C44C {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public SegmentedLinearLayout A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C48342Mzd A09;
    public PIIQuestion A0A;
    public FbImageView A0B;
    public FbImageView A0C;
    public BetterEditTextView A0D;
    public BetterTextView A0E;
    public BetterTextView A0F;
    public TextInputLayout A0G;
    public boolean A0H;

    public static void A00(LMD lmd) {
        boolean z = ((C48174MvI) lmd.A07.get()).A04;
        Context context = lmd.A01;
        lmd.A0A(false, z ? C18O.A0f(context, lmd.A0A.A07.toLowerCase(((C1D3) lmd.A04.get()).A04()), 2132030501) : context.getString(2132030500));
    }

    public static void A01(LMD lmd, int i) {
        if (((C48174MvI) lmd.A07.get()).A03) {
            lmd.A0D.setRawInputType(i);
        }
    }

    public void A0A(boolean z, String str) {
        TextInputLayout textInputLayout;
        CharSequence charSequence;
        SegmentedLinearLayout segmentedLinearLayout;
        if (!z) {
            if (str != null) {
                textInputLayout = this.A0G;
                C41918Jrj c41918Jrj = textInputLayout.A1F;
                if (!c41918Jrj.A0G || (charSequence = c41918Jrj.A0D) == null || !String.valueOf(charSequence).contentEquals(str)) {
                }
            }
            if (((C48174MvI) this.A07.get()).A04 || (segmentedLinearLayout = this.A03) == null) {
            }
            MigColorScheme migColorSchemeA0v = ECF.A0v(this.A05);
            segmentedLinearLayout.A0I(new ColorDrawable(z ? migColorSchemeA0v.Aw9() : migColorSchemeA0v.B98()));
            this.A0H = z;
            FbImageView fbImageView = this.A0B;
            fbImageView.setImageDrawable(((C45761zk) this.A06.get()).A0B(EnumC34131dQ.A76, EnumC45771zl.SIZE_16, -65536));
            fbImageView.setVisibility(AbstractC36437HSs.A04(z ? 1 : 0));
            return;
        }
        textInputLayout = this.A0G;
        str = null;
        textInputLayout.A0Y(str);
        if (((C48174MvI) this.A07.get()).A04) {
        }
    }

    public boolean A0B(boolean z) {
        String strA0p = AbstractC22356AkH.A0p(this.A0D);
        if (TextUtils.isEmpty(strA0p)) {
            if (z) {
                this.A0G.A0Y("required");
            }
            return false;
        }
        PIIQuestion pIIQuestion = this.A0A;
        if (pIIQuestion.A01 != C0RG.A0N || pIIQuestion.A00 == null || AbstractC22358AkJ.A06(strA0p.replace("/", "")) == TI3.A00(this.A0A.A00).length()) {
            return this.A0H;
        }
        A00(this);
        return false;
    }
}
