package com.facebook.messaging.creatormessaging.nux.creator.bottomsheet;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import com.facebook.mig.nux.MigNuxBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.A7u;
import p000X.A8B;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC1722482q;
import p000X.AbstractC93744aC;
import p000X.BT7;
import p000X.BW5;
import p000X.C02P;
import p000X.C0DK;
import p000X.C0RG;
import p000X.C134926Uo;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29V;
import p000X.C7VU;
import p000X.EFW;
import p000X.EnumC198479Ze;
import p000X.FNf;

/* loaded from: classes5.dex */
public final class MessageInitiationNuxBottomsheet extends MigNuxBottomSheet {
    public final C273418w A01 = AbstractC165607oQ.A0N();
    public final C273418w A00 = C273518x.A00(68487);
    public final C273418w A02 = C273518x.A00(131141);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public void A1X() {
        C134926Uo c134926Uo = (C134926Uo) C273418w.A0D(this.A00);
        Integer num = C0RG.A15;
        Integer num2 = C0RG.A0Y;
        C24750yX.A0I(num, num2);
        C134926Uo.A00(EnumC198479Ze.A05, FNf.TAP, c134926Uo, null, AbstractC1722482q.A00(num), C7VU.A00(num2), null, null);
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet
    public BW5 A1e() throws Resources.NotFoundException {
        String string = getString(2132018633);
        Context contextRequireContext = requireContext();
        Resources resourcesA06 = AbstractC93744aC.A06(this.A01);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        String strA0k = AbstractC93744aC.A0k(resourcesA06, 2132018632);
        EFW efwA0p = AbstractC165627oS.A0p();
        String str = C273418w.A0D(this.A02) == C02P.A0Q ? "https://www.messenger.com/help/1423542538801707" : "https://www.facebook.com/help/1518695669102556/?helpref=uf_share&ref=learn_more";
        C0DK c0dk = new C0DK(resourcesA06);
        c0dk.A05(migColorScheme, 33);
        c0dk.A03(resourcesA06.getString(2132018630));
        c0dk.A01();
        SpannableString spannableStringA0F = AbstractC165637oT.A0F(c0dk, efwA0p.A00(contextRequireContext, new A7u(this, contextRequireContext, str, 2), C29V.A07, migColorScheme, C0RG.A00, resourcesA06.getString(2132018631)), strA0k);
        String string2 = getString(2132018629);
        C24750yX.A0C(string2);
        return new BW5(new BT7(A8B.A00(this, 9), null, string2, null), null, spannableStringA0F, null, string, null, true, true);
    }
}
