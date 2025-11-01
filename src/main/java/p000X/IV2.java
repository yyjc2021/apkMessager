package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IV2 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    public IV2() {
        super("PinEditComponent");
    }

    public static C38384IJh A05(C41681s6 c41681s6) {
        IV2 iv2 = new IV2();
        C38384IJh c38384IJh = new C38384IJh(iv2, c41681s6, 0, 0);
        c38384IJh.A03 = new String[]{"colorScheme", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38384IJh.A02 = bitSetA1D;
        c38384IJh.A01 = iv2;
        c38384IJh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38384IJh;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        int i3 = this.A00;
        int i4 = C01942._name_removed__res_0x7f1f0294;
        if (i3 == 7) {
            i4 = C01942._name_removed__res_0x7f1f0295;
        } else if (i3 == 8) {
            i4 = C01942._name_removed__res_0x7f1f0296;
        }
        Context context = c41681s6.A0C;
        context.setTheme(i4);
        C39262Ikk c39262Ikk = new C39262Ikk(context, false);
        c39262Ikk.measure(AbstractC53732aN.A00(i), AbstractC53732aN.A00(i2));
        c44301x5.A01 = View.MeasureSpec.getSize(i);
        c44301x5.A00 = c39262Ikk.getMeasuredHeight();
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C39262Ikk c39262Ikk = (C39262Ikk) ((View) obj);
        C1GB c1gb = c41681s6.A02;
        c39262Ikk.A00 = c1gb == null ? null : ((IV2) c1gb).A02;
        c39262Ikk.A07 = new C42684KHc(c39262Ikk);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        MigColorScheme migColorScheme = this.A03;
        String str = this.A04;
        String str2 = this.A05;
        SplitFieldCodeInputView splitFieldCodeInputView = (SplitFieldCodeInputView) ((View) obj);
        if (2132674373 != splitFieldCodeInputView.A01) {
            splitFieldCodeInputView.A01 = C01932._name_removed__res_0x7f1e0745;
            AbstractC36439HSu.A1A(splitFieldCodeInputView);
            splitFieldCodeInputView.removeAllViews();
            splitFieldCodeInputView.setContentView(splitFieldCodeInputView.A01);
            splitFieldCodeInputView.A0B = AnonymousClass001.A0t();
            SplitFieldCodeInputView.A01(splitFieldCodeInputView, splitFieldCodeInputView.A02, splitFieldCodeInputView.A0D);
        }
        Typeface typefaceA00 = C2I4.A02.A00(c41681s6.A0C);
        Iterator it = splitFieldCodeInputView.A0A.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setTypeface(typefaceA00);
        }
        C40190J4e c40190J4e = new C40190J4e();
        c40190J4e.A01 = 3;
        c40190J4e.A00 = C01892.orca_reg_text_field_circle;
        c40190J4e.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        splitFieldCodeInputView.A08 = c40190J4e;
        C40190J4e c40190J4e2 = new C40190J4e();
        c40190J4e2.A01 = 1;
        c40190J4e2.A00 = C01903.transparent_drawable;
        c40190J4e2.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        splitFieldCodeInputView.A09 = c40190J4e2;
        if (TextUtils.isEmpty(str)) {
            splitFieldCodeInputView.A02();
        } else {
            splitFieldCodeInputView.A03(str);
        }
        if (str2 != null) {
            splitFieldCodeInputView.setTag(str2);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C39262Ikk c39262Ikk = (C39262Ikk) ((View) obj);
        c39262Ikk.A00 = null;
        c39262Ikk.A07 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV2 iv2 = (IV2) c1gb;
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = iv2.A03;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = iv2.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == iv2.A00) {
                    String str = this.A04;
                    String str2 = iv2.A04;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    String str3 = this.A05;
                    String str4 = iv2.A05;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C39262Ikk(context, true);
    }
}
