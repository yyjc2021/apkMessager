package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.B3u, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23325B3u extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentAwarenessNuxFragment";
    public Resources A00;
    public C41681s6 A01;
    public LithoView A02;
    public FbUserSession A03;
    public final C0M4 A04 = new C271918d(this, 66203);
    public final C0M4 A06 = C271818c.A00(16710);
    public final C0M4 A05 = C271918d.A00(68409);
    public final C27040Cnr A07 = new C27040Cnr(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = C18O.A0C().A05(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-419646802);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e05f6, viewGroup, false);
        C0DX.A08(718585245, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0ca1);
        this.A00 = getContext().getResources();
        this.A01 = AbstractC22352AkD.A0L(view.getContext());
        String string = this.A00.getString(2132029957);
        C0M4 c0m4 = this.A05;
        boolean zA1X = C18N.A1X((InterfaceC88924Cq) C273418w.A0D(((C182898j8) c0m4.get()).A00), 36312651413329287L);
        if (zA1X) {
            string = this.A00.getString(2132029958);
            if (C18O.A0l((InterfaceC88924Cq) C273418w.A0D(((C182898j8) c0m4.get()).A00), "", 36875601366811212L).length() != 0) {
                string = C18O.A0l((InterfaceC88924Cq) C273418w.A0D(((C182898j8) c0m4.get()).A00), "", 36875601366811212L);
                if (string.length() == 0) {
                    string = null;
                }
                AnonymousClass066.A00(string);
            }
        }
        C41681s6 c41681s6 = this.A01;
        String string2 = this.A00.getString(2132029953);
        String string3 = this.A00.getString(2132029955);
        String string4 = this.A00.getString(2132029959);
        String string5 = this.A00.getString(2132029954);
        String string6 = this.A00.getString(2132029956);
        String string7 = this.A00.getString(2132029960);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1p;
        C0M4 c0m42 = this.A04;
        int iB2r = ((MigColorScheme) c0m42.get()).B2r();
        C0M4 c0m43 = this.A06;
        Drawable drawableA0A = ((C45761zk) c0m43.get()).A0A(enumC34131dQ, iB2r);
        Drawable drawableA0A2 = ((C45761zk) c0m43.get()).A0A(EnumC34131dQ.A3T, ((MigColorScheme) c0m42.get()).B2r());
        Drawable drawableA0A3 = ((C45761zk) c0m43.get()).A0A(EnumC34131dQ.A4n, ((MigColorScheme) c0m42.get()).B2r());
        String string8 = this.A00.getString(zA1X ? 2132029421 : 2132029406);
        C27040Cnr c27040Cnr = this.A07;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m42);
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01903.messenger_payments_assets_metapaylogo);
        int iA02 = AbstractC22359AkK.A02(AbstractC22359AkK.A0S(c33291beA0Z, C01914.messenger_payments_assets_meta_pay_mono_white), (MigColorScheme) c0m42.get());
        int i = D2Y.A00;
        AbstractC93744aC.A17(c41681s6.A0C);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC22353AkE.A1G(c26uA01, migColorSchemeA0i);
        c26uA01.A0K();
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        int i2 = C01892.messenger_payments_assets_messenger_nux_card;
        if (zA1X) {
            i2 = C01914.messenger_payments_assets_nux_illustration;
        }
        c49312FhA05.A2R(i2);
        c49312FhA05.A0s(24.0f);
        c49312FhA05.A0a(180.0f);
        c49312FhA05.A0p(275.0f);
        c26uA012.A2P(c49312FhA05.A2N());
        if (zA1X) {
            c1gbA2N = AbstractC474926y.A01(c41681s6, null).A00;
        } else {
            C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
            c49312FhA052.A2R(iA02);
            AbstractC93744aC.A1E(c49312FhA052, EnumC45451zD.A05);
            c49312FhA052.A0a(36.0f);
            c49312FhA052.A0p(360.0f);
            c1gbA2N = c49312FhA052.A2N();
        }
        c26uA012.A2P(c1gbA2N);
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, string, false);
        c2heA0i.A2p(migColorSchemeA0i);
        c2heA0i.A2X();
        c2heA0i.A2U();
        AbstractC93744aC.A1E(c2heA0i, EnumC45451zD.A05);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c2heA0i.A1s(anonymousClass277, D2Y.A01);
        c2heA0i.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA0i);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0L();
        c26uA013.A0s(D2Y.A00);
        float f = D2Y.A03;
        c26uA013.A1t(anonymousClass277, f);
        c26uA013.A2P(D2Y.A00(drawableA0A, c41681s6, migColorSchemeA0i, string2, string5));
        c26uA013.A2P(D2Y.A00(drawableA0A2, c41681s6, migColorSchemeA0i, string3, string6));
        AbstractC22355AkG.A1C(c26uA013, c26uA012, D2Y.A00(drawableA0A3, c41681s6, migColorSchemeA0i, string4, string7));
        C26u c26uA06 = C22826AsK.A06(c26uA012, c41681s6, c28u);
        c26uA06.A2S(EnumC49622Gn.FLEX_START);
        c26uA06.A0K();
        AbstractC22352AkD.A1G(c26uA06, c26uA01);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A0L();
        c26uA014.A1t(anonymousClass277, f);
        C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s6);
        c22935Au7A05.A0L();
        c22935Au7A05.A2S(string8);
        c22935Au7A05.A2Q(migColorSchemeA0i);
        c22935Au7A05.A01.A01 = DSI.A01(c27040Cnr, 101);
        AbstractC22355AkG.A1C(c26uA014, c26uA01, c22935Au7A05.A2N());
        this.A02.A11(c26uA01.A00);
    }
}
