package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.Iaz */
/* loaded from: classes8.dex */
public final class C38841Iaz extends AEU implements CallerContextable {
    public static final String __redex_internal_original_name = "MdotmeStyleRenderer";
    public final C21055A0h A01 = (C21055A0h) AbstractC272018e.A05(66793);
    public final Context A00 = (Context) AbstractC272018e.A07(AbstractC272018e.A00(), 66026);

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        return new C38832Iaq(ECF.A0C(LayoutInflater.from(this.A00), viewGroup, C01932._name_removed__res_0x7f1e03ce));
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        I8V i8vBHs;
        HT4 ht4A0J;
        String strA0k;
        C38832Iaq c38832Iaq = (C38832Iaq) jo0;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null || (i8vBHs = c118265hNBG0.BHs()) == null || (ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, 628350327, 1860724705)) == null) {
            return;
        }
        String strA0l = ht4A0J.A0l();
        String strA0t = ht4A0J.A0t(-265713450);
        String strA0m = ht4A0J.A0m();
        c38832Iaq.A02.setText(strA0l);
        TextView textView = c38832Iaq.A03;
        Context context = this.A00;
        AbstractC36438HSt.A13(context, textView, strA0t, 2132025338);
        HT4 ht4 = (HT4) ht4A0J.A0P(C58462jc.class, 1919741539);
        if (ht4 != null) {
            FbDraweeView fbDraweeView = c38832Iaq.A04;
            String strA0n = ht4.A0n();
            AnonymousClass066.A00(strA0n);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            fbDraweeView.A08(uriA04, AbstractC93744aC.A0C(this));
        }
        HT4 ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 1468405873, -1203299580);
        HT4 ht4A0J3 = C18N.A0J(ht4A0J, C58462jc.class, -880131551, 1165795277);
        TextView textView2 = c38832Iaq.A00;
        if (ht4A0J2 != null) {
            strA0k = C18O.A0f(context, ht4A0J2.A0l(), 2132025336);
        } else {
            if (ht4A0J3 == null) {
                textView2.setVisibility(8);
                c38832Iaq.A01.setOnClickListener(new A7y(this, c38832Iaq, ht4A0J, strA0m, 1));
            }
            strA0k = ht4A0J3.A0k();
        }
        textView2.setText(strA0k);
        c38832Iaq.A01.setOnClickListener(new A7y(this, c38832Iaq, ht4A0J, strA0m, 1));
    }
}
