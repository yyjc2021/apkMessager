package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.p2m.nux.P2mNuxFragment;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import com.facebook.payments.p2m.nux.model.P2mNuxValuePropModel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.BPa */
/* loaded from: classes6.dex */
public final class C23873BPa extends K9D implements InterfaceC162227iO {
    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "7987";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return AbstractC93734aB.A0y(new InterstitialTrigger(543, (String) null));
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
        if (obj != null) {
            C27331Csp c27331Csp = (C27331Csp) obj;
            Context context2 = c27331Csp.A00;
            C180178dc c180178dc = c27331Csp.A04;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c180178dc.A00);
            ArrayList arrayListA0v = AbstractC22355AkG.A0v(migColorSchemeA0o, 1);
            int iB8D = migColorSchemeA0o.B8D();
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A22;
            String string = context2.getString(2132019191);
            C2N6.A07(string, "title");
            String string2 = context2.getString(2132019190);
            C2N6.A07(string2, "subTitle");
            arrayListA0v.add(new P2mNuxValuePropModel(enumC34131dQ, string2, string, iB8D));
            int iAc0 = migColorSchemeA0o.Ac0();
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A4n;
            String string3 = context2.getString(2132019193);
            C2N6.A07(string3, "title");
            String string4 = context2.getString(2132019192);
            C2N6.A07(string4, "subTitle");
            arrayListA0v.add(new P2mNuxValuePropModel(enumC34131dQ2, string4, string3, iAc0));
            int iAqZ = migColorSchemeA0o.AqZ();
            EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A32;
            String string5 = context2.getString(2132019195);
            C2N6.A07(string5, "title");
            String string6 = context2.getString(2132019194);
            C2N6.A07(string6, "subTitle");
            arrayListA0v.add(new P2mNuxValuePropModel(enumC34131dQ3, string6, string5, iAqZ));
            ImmutableList.m410of();
            String string7 = context2.getString(2132019189);
            C2N6.A07(string7, "nuxTitle");
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0v);
            C2N6.A07(immutableListCopyOf, "valueProps");
            String string8 = context2.getString(2132021598);
            C2N6.A07(string8, "primaryCtaTitle");
            P2mNuxModel p2mNuxModel = new P2mNuxModel(immutableListCopyOf, "", string7, string8, "", C01892.messaging_commerce_illustrations_fbpay_nux_fb4a_th);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("nux_data", p2mNuxModel);
            P2mNuxFragment p2mNuxFragment = new P2mNuxFragment();
            p2mNuxFragment.setArguments(bundleA0G);
            p2mNuxFragment.A02 = new DSH(c27331Csp.A02, c27331Csp.A03, c180178dc, p2mNuxFragment);
            p2mNuxFragment.A0x(c27331Csp.A01.BH4(), "P2mNuxFragment");
        }
    }
}
