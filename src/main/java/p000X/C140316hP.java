package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* renamed from: X.6hP */
/* loaded from: classes4.dex */
public final class C140316hP extends AEU implements CallerContextable {
    public static final String __redex_internal_original_name = "GroupSellProductItemShareStyleRenderer";
    public Context A00;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        C7Lq c7Lq = new C7Lq(this.A00);
        c7Lq.A05 = C271918d.A00(98361);
        c7Lq.A0E(C01932._name_removed__res_0x7f1e0275);
        c7Lq.A04 = (FbDraweeView) AbstractC07540Bh.A02(c7Lq, R.id._name_removed__res_0x7f0b1215);
        c7Lq.A03 = (TextView) AbstractC07540Bh.A02(c7Lq, R.id._name_removed__res_0x7f0b1218);
        c7Lq.A00 = (TextView) AbstractC07540Bh.A02(c7Lq, R.id._name_removed__res_0x7f0b1214);
        c7Lq.A01 = (TextView) AbstractC07540Bh.A02(c7Lq, R.id._name_removed__res_0x7f0b1216);
        c7Lq.A02 = (TextView) AbstractC07540Bh.A02(c7Lq, R.id._name_removed__res_0x7f0b1217);
        c7Lq.setOrientation(1);
        c7Lq.setBackgroundResource(android.R.color.white);
        return new C7LH(c7Lq);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ef  */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        HT4 ht4;
        C7Lq c7Lq = (C7Lq) jo0.A00;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null) {
            C18960nH.A0E("GroupSellProductItemAttachment", "Unable to get story attachment");
            return;
        }
        I8V i8vBHs = c118265hNBG0.BHs();
        HT4 ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, -184638027, 1824012464);
        if (ht4A0J == null || (ht4 = (HT4) ht4A0J.A0R(C58462jc.class, -553950443)) == null || ht4.A0n() == null) {
            c7Lq.A04.setVisibility(8);
        } else {
            c7Lq.A04.A03(1.9f);
            c7Lq.A04.setVisibility(0);
            FbDraweeView fbDraweeView = c7Lq.A04;
            HT4 ht4A0J2 = C18N.A0J(i8vBHs, C58462jc.class, -184638027, 1824012464);
            Preconditions.checkNotNull(ht4A0J2);
            fbDraweeView.A08(Uri.parse(((HT4) ht4A0J2.A0R(C58462jc.class, -553950443)).A0n()), C7Lq.A06);
        }
        String strA0t = i8vBHs.A0t(-923592624);
        boolean zA0A = AbstractC29281Ij.A0A(strA0t);
        TextView textView = c7Lq.A03;
        if (zA0A) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            c7Lq.A03.setText(strA0t);
        }
        HT4 ht4A0J3 = C18N.A0J(i8vBHs, C58462jc.class, 852631540, -218466300);
        if (ht4A0J3 != null) {
            String strA0k = ht4A0J3.A0k();
            if (AbstractC29281Ij.A0A(strA0k)) {
                c7Lq.A00.setVisibility(8);
            } else {
                c7Lq.A00.setVisibility(0);
                c7Lq.A00.setText(strA0k);
            }
        }
        HT4 ht4A0J4 = C18N.A0J(i8vBHs, C58462jc.class, 159943637, 1773136205);
        if (ht4A0J4 != null) {
            String strA0k2 = ht4A0J4.A0k();
            if (AbstractC29281Ij.A0A(strA0k2)) {
                c7Lq.A01.setVisibility(8);
            } else {
                c7Lq.A01.setVisibility(0);
                c7Lq.A01.setText(strA0k2);
            }
        }
        HT4 ht4A0J5 = C18N.A0J(i8vBHs, C58462jc.class, -758757370, 1303145024);
        if (ht4A0J5 != null) {
            String strA0k3 = ht4A0J5.A0k();
            if (AbstractC29281Ij.A0A(strA0k3)) {
                c7Lq.A02.setText(2132031021);
            } else {
                c7Lq.A02.setText(strA0k3);
            }
        }
        c7Lq.setOnClickListener(new ViewOnClickListenerC42236Jzt(3, fbUserSession, i8vBHs, c7Lq));
    }
}
