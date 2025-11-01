package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.User;
import com.facebook.user.tiles.UserTileView;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs4 */
/* loaded from: classes8.dex */
public final class C37509Hs4 extends C4K7 {
    public Context A00;
    public View.OnClickListener A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public C40611JLc A06;
    public ThreadViewColorScheme A07;
    public List A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v38, types: [android.graphics.drawable.Drawable] */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        FbTextView fbTextView;
        int i2;
        FbTextView fbTextView2;
        int i3;
        FbTextView fbTextView3;
        int i4;
        FbTextView fbTextView4;
        int i5;
        FbTextView fbTextView5;
        int i6;
        FbTextView fbTextView6;
        int i7;
        C37083HiG c37083HiGA04;
        View view = c44c.A0I;
        AbstractC40273J7s abstractC40273J7s = (AbstractC40273J7s) this.A08.get(i);
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A05);
        if (abstractC40273J7s instanceof IYG) {
            C39220Ijd c39220Ijd = (C39220Ijd) view;
            IYG iyg = (IYG) abstractC40273J7s;
            ThreadViewColorScheme threadViewColorScheme = this.A07;
            String strA01 = iyg.A01();
            if (strA01 == null) {
                fbTextView5 = c39220Ijd.A02;
                i6 = 8;
            } else {
                c39220Ijd.A02.setText(strA01);
                fbTextView5 = c39220Ijd.A02;
                i6 = 0;
            }
            fbTextView5.setVisibility(i6);
            boolean z = iyg instanceof IYF;
            String str = z ? ((IYF) iyg).A05 : ((IYE) iyg).A03;
            if (str == null) {
                fbTextView6 = c39220Ijd.A01;
                i7 = 8;
            } else {
                c39220Ijd.A01.setText(str);
                fbTextView6 = c39220Ijd.A01;
                i7 = 0;
            }
            fbTextView6.setVisibility(i7);
            if (AbstractC36437HSs.A1b(C18O.A1W(iyg.A00(), C0RG.A15))) {
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                Context context = this.A00;
                C24750yX.A0G(fbUserSessionA0F, 0);
                c37083HiGA04 = c50202Iy.A04(context, fbUserSessionA0F, C2J0.A0B);
            } else {
                EnumC34131dQ enumC34131dQ = z ? ((IYF) iyg).A00 : ((IYE) iyg).A00;
                C45761zk c45761zkA0q = AbstractC36435HSq.A0q(this.A04);
                C0M4 c0m4 = this.A03;
                Drawable drawableA09 = AbstractC22356AkH.A09(enumC34131dQ, c45761zkA0q, ECF.A0v(c0m4));
                int dimensionPixelSize = this.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                int iBCJ = ECF.A0v(c0m4).BCJ();
                ECF.A0v(c0m4).BCJ();
                C37083HiG c37083HiG = new C37083HiG();
                c37083HiG.A03 = drawableA09;
                c37083HiG.A01 = dimensionPixelSize;
                c37083HiG.A00 = 12;
                Paint paintA0T = AbstractC36437HSs.A0T();
                c37083HiG.A02 = paintA0T;
                paintA0T.setColor(iBCJ);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37083HiGA04 = c37083HiG;
            }
            c39220Ijd.A00.setVisibility(0);
            c39220Ijd.A00.setImageDrawable(c37083HiGA04);
            c39220Ijd.setTag(iyg);
            if (threadViewColorScheme != null) {
                MigColorScheme migColorScheme = threadViewColorScheme.A0E;
                AbstractC22355AkG.A16(c39220Ijd.A02, migColorScheme);
                ECG.A1B(c39220Ijd.A01, migColorScheme);
                return;
            }
            return;
        }
        if (abstractC40273J7s instanceof C7L5) {
            C39220Ijd c39220Ijd2 = (C39220Ijd) view;
            C7L5 c7l5 = (C7L5) abstractC40273J7s;
            ThreadViewColorScheme threadViewColorScheme2 = this.A07;
            String str2 = c7l5.A08;
            if (str2 == null) {
                fbTextView3 = c39220Ijd2.A02;
                i4 = 8;
            } else {
                c39220Ijd2.A02.setText(str2);
                fbTextView3 = c39220Ijd2.A02;
                i4 = 0;
            }
            fbTextView3.setVisibility(i4);
            String str3 = c7l5.A07;
            if (str3 == null) {
                fbTextView4 = c39220Ijd2.A01;
                i5 = 8;
            } else {
                c39220Ijd2.A01.setText(str3);
                fbTextView4 = c39220Ijd2.A01;
                i5 = 0;
            }
            fbTextView4.setVisibility(i5);
            c39220Ijd2.setTag(c7l5);
            c39220Ijd2.A00.setVisibility(8);
            if (threadViewColorScheme2 != null) {
                MigColorScheme migColorScheme2 = threadViewColorScheme2.A0E;
                AbstractC22355AkG.A16(c39220Ijd2.A02, migColorScheme2);
                ECG.A1B(c39220Ijd2.A01, migColorScheme2);
            }
            Integer num = c7l5.A02;
            if (num != null) {
                Drawable drawable = this.A00.getDrawable(num.intValue());
                c39220Ijd2.A00.setVisibility(0);
                c39220Ijd2.A00.setImageDrawable(drawable);
                return;
            }
            return;
        }
        if (abstractC40273J7s instanceof IYH) {
            C39219Ijc c39219Ijc = (C39219Ijc) view;
            IYH iyh = (IYH) abstractC40273J7s;
            ThreadViewColorScheme threadViewColorScheme3 = this.A07;
            String str4 = iyh.A08;
            if (str4 != null) {
                AbstractC272018e.A09(this.A05, 67750);
                c39219Ijc.A01.setText(str4);
                fbTextView = c39219Ijc.A01;
                i2 = 0;
            } else {
                fbTextView = c39219Ijc.A01;
                i2 = 8;
            }
            fbTextView.setVisibility(i2);
            String strA0f = iyh.A07;
            User user = iyh.A00;
            if (user.A02() != C2MA.NOT_BLOCKED && ((GLG) this.A02.get()).A01()) {
                Context context2 = this.A00;
                strA0f = strA0f != null ? C18O.A0f(context2, strA0f, 2132032882) : context2.getString(2132019310);
            }
            if (strA0f == null) {
                fbTextView2 = c39219Ijc.A00;
                i3 = 8;
            } else {
                c39219Ijc.A00.setText(strA0f);
                fbTextView2 = c39219Ijc.A00;
                i3 = 0;
            }
            fbTextView2.setVisibility(i3);
            c39219Ijc.setTag(iyh);
            if (threadViewColorScheme3 != null) {
                MigColorScheme migColorScheme3 = threadViewColorScheme3.A0E;
                AbstractC22355AkG.A16(c39219Ijc.A01, migColorScheme3);
                ECG.A1B(c39219Ijc.A00, migColorScheme3);
                c39219Ijc.A02.A01(migColorScheme3.BHB());
            }
            c39219Ijc.A02.A03(C53512a1.A01(user, ((C51282Os) C1C7.A03(this.A05, fbUserSessionA0F, 16785)).A02(user)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C39220Ijd c39220Ijd;
        if (i == 1) {
            CallerContext callerContext = C39220Ijd.A03;
            C39220Ijd c39220Ijd2 = new C39220Ijd(viewGroup.getContext());
            c39220Ijd2.setOrientation(0);
            c39220Ijd2.setMinimumHeight(c39220Ijd2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039));
            c39220Ijd2.setBackgroundResource(C01903.orca_neue_item_background);
            c39220Ijd2.A0E(C01932._name_removed__res_0x7f1e0402);
            c39220Ijd2.A00 = AbstractC36436HSr.A0S(c39220Ijd2, R.id._name_removed__res_0x7f0b0dde);
            c39220Ijd2.A02 = AbstractC36436HSr.A0j(c39220Ijd2, R.id._name_removed__res_0x7f0b0de0);
            c39220Ijd2.A01 = AbstractC36436HSr.A0j(c39220Ijd2, R.id._name_removed__res_0x7f0b0ddf);
            c39220Ijd = c39220Ijd2;
        } else {
            if (i != 2) {
                throw AnonymousClass001.A0P("Unsupported view Mentions search result view type");
            }
            C39219Ijc c39219Ijc = new C39219Ijc(viewGroup.getContext());
            c39219Ijc.setOrientation(0);
            c39219Ijc.setMinimumHeight(c39219Ijc.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039));
            c39219Ijc.setBackgroundResource(C01903.orca_neue_item_background);
            c39219Ijc.A0E(C01932._name_removed__res_0x7f1e0403);
            c39219Ijc.A02 = (UserTileView) AbstractC07540Bh.A02(c39219Ijc, R.id._name_removed__res_0x7f0b0dde);
            c39219Ijc.A01 = AbstractC36436HSr.A0j(c39219Ijc, R.id._name_removed__res_0x7f0b0de0);
            c39219Ijc.A00 = AbstractC36436HSr.A0j(c39219Ijc, R.id._name_removed__res_0x7f0b0ddf);
            c39220Ijd = c39219Ijc;
        }
        c39220Ijd.setOnClickListener(this.A01);
        AbstractC36440HSv.A0y(c39220Ijd, -1, -2);
        return new C37568Ht1(c39220Ijd);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A08.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return (this.A08.get(i) instanceof IYH ? C0RG.A01 : C0RG.A00).intValue() != 0 ? 2 : 1;
    }
}
