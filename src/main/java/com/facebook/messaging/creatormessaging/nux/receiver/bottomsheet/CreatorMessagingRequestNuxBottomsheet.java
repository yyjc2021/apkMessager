package com.facebook.messaging.creatormessaging.nux.receiver.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.nux.MigNuxBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.A7l;
import p000X.A8B;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC1722482q;
import p000X.AbstractC93754aD;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C134926Uo;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C29V;
import p000X.C7VU;
import p000X.EFW;
import p000X.EnumC198479Ze;
import p000X.EnumC28011By;
import p000X.FNf;

/* loaded from: classes5.dex */
public final class CreatorMessagingRequestNuxBottomsheet extends MigNuxBottomSheet {
    public String A00;

    public static final void A06(CreatorMessagingRequestNuxBottomsheet creatorMessagingRequestNuxBottomsheet, Integer num) {
        FbUserSession fbUserSession = creatorMessagingRequestNuxBottomsheet.fbUserSession;
        String str = creatorMessagingRequestNuxBottomsheet.A00;
        if (str == null) {
            C24750yX.A0O("folderName");
            throw C0RU.createAndThrow();
        }
        AbstractC93754aD.A1K(fbUserSession, num);
        Integer num2 = str.equals(EnumC28011By.A0V.dbName) ? C0RG.A01 : str.equals(EnumC28011By.A0b.dbName) ? C0RG.A0C : C0RG.A1G;
        C134926Uo c134926Uo = (C134926Uo) C272118f.A01(68487);
        C24750yX.A0G(num2, 1);
        C134926Uo.A00(EnumC198479Ze.A01, FNf.TAP, c134926Uo, null, AbstractC1722482q.A00(num), C7VU.A00(num2), null, null);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public void A1X() {
        A06(this, C0RG.A15);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    @Override // com.facebook.mig.nux.MigNuxBottomSheet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BW5 A1e() {
        int i;
        String string = getString(2132018626);
        Context contextRequireContext = requireContext();
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
        EFW efwA0p = AbstractC165627oS.A0p();
        boolean zA1O = C18P.A1O();
        if (!C18N.A1X(C1CO.A08(), 36326622936718519L)) {
            i = zA1O ? 2132018625 : 2132018624;
        }
        C0DK c0dkA0H = AbstractC165637oT.A0H(contextRequireContext);
        c0dkA0H.A05(migColorSchemeA0Y, 33);
        c0dkA0H.A02(i);
        c0dkA0H.A01();
        SpannableString spannableStringA0F = AbstractC165637oT.A0F(c0dkA0H, efwA0p.A00(contextRequireContext, new A7l(this, contextRequireContext, 5), C29V.A07, migColorSchemeA0Y, C0RG.A00, getString(2132018627)), getString(2132018628));
        String string2 = getString(2132018623);
        C24750yX.A0C(string2);
        return new BW5(new BT7(A8B.A00(this, 10), null, string2, null), null, spannableStringA0F, null, string, null, true, true);
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-634722037);
        super.onCreate(bundle);
        this.A00 = requireArguments().getString("arg_folder_name", "");
        C0DX.A08(-291794942, iA02);
    }
}
