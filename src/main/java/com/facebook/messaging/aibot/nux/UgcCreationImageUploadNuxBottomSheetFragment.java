package com.facebook.messaging.aibot.nux;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC272018e;
import p000X.BSR;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DK;
import p000X.C0RU;
import p000X.C143036mS;
import p000X.C18N;
import p000X.C22392Aks;
import p000X.C24324Bdx;
import p000X.C24750yX;
import p000X.C29960E3b;
import p000X.C29962E3d;
import p000X.C29T;
import p000X.C29V;
import p000X.C2ON;
import p000X.C41681s6;
import p000X.C62112rg;
import p000X.CAX;
import p000X.CO9;
import p000X.DA3;
import p000X.DFG;
import p000X.EnumC34131dQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class UgcCreationImageUploadNuxBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public LithoView A00;
    public DA3 A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;
    public C143036mS A05;

    @NeverInline
    public static final C2ON A06(UgcCreationImageUploadNuxBottomSheetFragment ugcCreationImageUploadNuxBottomSheetFragment) {
        Bundle bundle = ugcCreationImageUploadNuxBottomSheetFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("entry_point") : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        Function0 function0 = this.A04 ? this.A02 : this.A03;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDismiss(dialogInterface);
        this.A00 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0143  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C41681s6 c41681s6;
        DA3 da3;
        String string;
        String string2;
        String str;
        SpannableString spannableStringA00;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A05 = AbstractC22361AkM.A0S(this);
        this.A01 = (DA3) AbstractC272018e.A05(82350);
        LithoView lithoView = this.A00;
        if (lithoView == null || (c41681s6 = lithoView.A0A) == null) {
            return;
        }
        A1Z(true);
        LithoView lithoView2 = this.A00;
        if (lithoView2 != null) {
            FbUserSession fbUserSession = this.fbUserSession;
            MigColorScheme migColorSchemeA1U = A1U();
            C143036mS c143036mS = this.A05;
            if (c143036mS == null) {
                str = "aiBotNuxUtils";
            } else {
                FbUserSession fbUserSession2 = this.fbUserSession;
                C29962E3d c29962E3dA00 = C29962E3d.A00(this, 49);
                C29960E3b c29960E3bA00 = C29960E3b.A00(this, 0);
                C24750yX.A0G(fbUserSession2, 0);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3b;
                String strA0P = c41681s6.A0P(2132023726);
                String strA0P2 = c41681s6.A0P(2132023719);
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A0D;
                List listA10 = AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA0P, strA0P2, null), new BSR(EnumC34131dQ.A5e, c29v, c29t, c41681s6.A0P(2132023727), c41681s6.A0P(2132023720), null), new BSR(EnumC34131dQ.A6A, c29v, c29t, c41681s6.A0P(2132023728), c41681s6.A0P(2132023721), null));
                BT7 bt7 = new BT7(new DFG((Function1) c29962E3dA00, 18), new DFG((Function1) c29960E3bA00, 19), c41681s6.A0P(2132023723), c41681s6.A0P(2132023724));
                if (C18N.A1X(AbstractC22353AkE.A0i(C143036mS.A03(c143036mS)), 72341650291432854L)) {
                    Context contextA00 = C41681s6.A00(c41681s6);
                    C0DK c0dkA0D = AbstractC22361AkM.A0D(contextA00, AbstractC165627oS.A14(contextA00, C18N.A0t(contextA00, 2132018466), 2132023725));
                    c143036mS.A0O(contextA00, fbUserSession2, c0dkA0D, AbstractC165627oS.A0o(c143036mS.A01));
                    spannableStringA00 = c0dkA0D.A00();
                } else {
                    spannableStringA00 = null;
                }
                BW5 bw5 = new BW5(bt7, new CAX(CO9.A0E, 1.6652542f, true), null, spannableStringA00, c41681s6.A0P(2132023729), listA10, true, false);
                C22392Aks c22392Aks = new C22392Aks(this, 4);
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(migColorSchemeA1U, 2);
                C24324Bdx c24324Bdx = new C24324Bdx();
                c24324Bdx.A00 = fbUserSession;
                c24324Bdx.A02 = migColorSchemeA1U;
                c24324Bdx.A01 = bw5;
                c24324Bdx.A03 = c22392Aks;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView2.A11(c24324Bdx);
                da3 = this.A01;
                if (da3 == null) {
                    C2ON c2onA06 = A06(this);
                    Bundle bundle2 = this.mArguments;
                    if (bundle2 == null || (string = bundle2.getString("session_id")) == null) {
                        string = null;
                    }
                    Bundle bundle3 = this.mArguments;
                    if (bundle3 == null || (string2 = bundle3.getString("flow_type")) == null) {
                        string2 = null;
                    }
                    C62112rg c62112rgA02 = DA3.A02(da3);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22363AkO.A17(c2onA06, c62112rgA02, string2, "image_upload_nux_shown", string);
                        return;
                    }
                    return;
                }
                str = "logger";
            }
        } else {
            da3 = this.A01;
            if (da3 == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
