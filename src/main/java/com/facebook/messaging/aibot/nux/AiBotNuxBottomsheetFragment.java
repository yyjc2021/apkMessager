package com.facebook.messaging.aibot.nux;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.nux.homenav.AiBotNuxBottomsheetLeftNavFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R$drawable.C01903;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26271Cag;
import p000X.AbstractC27680Czp;
import p000X.AbstractC43401vU;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DE;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C143036mS;
import p000X.C18O;
import p000X.C18P;
import p000X.C22367AkT;
import p000X.C24750yX;
import p000X.C2J8;
import p000X.C2ON;
import p000X.C34781ei;
import p000X.CKV;
import p000X.D9J;
import p000X.InterfaceC09800Mt;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public class AiBotNuxBottomsheetFragment extends BaseMigBottomSheetDialogFragment {
    public InterfaceC875145m A00;
    public LithoView A01;
    public D9J A02;
    public C34781ei A03;
    public C143036mS A04;
    public C2J8 A05;
    public String A06;
    public Function0 A07;
    public Function0 A08;
    public boolean A09;

    public static final CKV A06(AiBotNuxBottomsheetFragment aiBotNuxBottomsheetFragment) {
        Serializable serializable;
        Bundle bundle = aiBotNuxBottomsheetFragment.mArguments;
        if (bundle == null || (serializable = bundle.getSerializable("AiBotNuxBottomsheetFragment.query_surface")) == null) {
            throw AnonymousClass001.A0O();
        }
        return (CKV) serializable;
    }

    public static final Integer A0B(AiBotNuxBottomsheetFragment aiBotNuxBottomsheetFragment) {
        Bundle bundle = aiBotNuxBottomsheetFragment.mArguments;
        Integer num = C0RG.A00;
        int i = bundle != null ? bundle.getInt("AiBotNuxBottomsheetFragment.nux_region", AbstractC27680Czp.A00(num)) : AbstractC27680Czp.A00(num);
        for (Integer num2 : C0RG.A00(5)) {
            if (AbstractC27680Czp.A00(num2) == i) {
                return num2;
            }
        }
        return num;
    }

    public static final boolean A0C(AiBotNuxBottomsheetFragment aiBotNuxBottomsheetFragment) {
        Bundle bundle = aiBotNuxBottomsheetFragment.mArguments;
        if (bundle != null) {
            return bundle.getBoolean("AiBotNuxBottomsheetFragment.is_blocking");
        }
        return false;
    }

    public final C2ON A1c() {
        Bundle bundle = this.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("AiBotNuxBottomsheetFragment.entry_point") : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        String str;
        C24750yX.A0G(dialogInterface, 0);
        C2J8 c2j8 = this.A05;
        if (c2j8 == null) {
            str = "interactionLoggingUtil";
        } else {
            c2j8.A0O(A1c(), this.fbUserSession);
            D9J d9j = this.A02;
            if (d9j != null) {
                FbUserSession fbUserSession = this.fbUserSession;
                C2ON c2onA1c = A1c();
                boolean zA0C = A0C(this);
                Bundle bundle = this.mArguments;
                String string = bundle != null ? bundle.getString("AiBotNuxBottomsheetFragment.nux_type") : null;
                String str2 = this.A06;
                C24750yX.A0G(fbUserSession, 0);
                D9J.A01(c2onA1c, d9j, "nux_cancel_clicked", string, null, str2, null, zA0C);
                if (this.A09 || !A0C(this)) {
                    Function0 function0 = this.A07;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    Bundle bundle2 = this.mArguments;
                    if (bundle2 == null || !bundle2.getBoolean("AiBotNuxFragment.skip_bot_picker")) {
                        if (this.A01 == null) {
                            return;
                        }
                        InterfaceC875145m interfaceC875145m = this.A00;
                        if (interfaceC875145m != null && interfaceC875145m.Baj()) {
                            if (this instanceof AiBotNuxBottomsheetLeftNavFragment) {
                                AiBotNuxBottomsheetLeftNavFragment aiBotNuxBottomsheetLeftNavFragment = (AiBotNuxBottomsheetLeftNavFragment) this;
                                if (aiBotNuxBottomsheetLeftNavFragment.A1c() == C2ON.A0Y || aiBotNuxBottomsheetLeftNavFragment.A1c() == C2ON.A0d) {
                                    AbstractC26271Cag.A00(aiBotNuxBottomsheetLeftNavFragment.requireContext(), null, aiBotNuxBottomsheetLeftNavFragment.A1c(), C18P.A0L(aiBotNuxBottomsheetLeftNavFragment), interfaceC875145m, aiBotNuxBottomsheetLeftNavFragment.A00);
                                }
                            } else {
                                C22367AkT c22367AkTA0G = C18O.A0G();
                                if (c22367AkTA0G != null) {
                                    Context contextRequireContext = requireContext();
                                    Bundle bundle3 = this.mArguments;
                                    c22367AkTA0G.A08(contextRequireContext, null, A1c(), interfaceC875145m, bundle3 != null ? bundle3.getBoolean("AiBotNuxFragment.finish_activity_on_picker_close") : false, false);
                                }
                            }
                        }
                    }
                } else if (A0C(this)) {
                    if (C18O.A0G() != null) {
                        Context contextRequireContext2 = requireContext();
                        C0X0 parentFragmentManager = getParentFragmentManager();
                        Fragment fragment = (Fragment) AbstractC22361AkM.A0l(parentFragmentManager);
                        InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            if (!interfaceC09800MtArr[i2].BYW(fragment)) {
                                i2++;
                                if (i2 >= 2) {
                                    break;
                                }
                            } else {
                                C0A7 c0a7 = new C0A7(parentFragmentManager);
                                c0a7.A0L(fragment);
                                c0a7.A08();
                                break;
                            }
                        }
                        Activity activityA04 = C0DE.A04(contextRequireContext2);
                        InterfaceC09800Mt[] interfaceC09800MtArr2 = C22367AkT.A08;
                        while (true) {
                            if (!interfaceC09800MtArr2[i].BYW(activityA04)) {
                                i++;
                                if (i >= 2) {
                                    break;
                                }
                            } else if (activityA04 != null) {
                                activityA04.finish();
                            }
                        }
                    }
                    Function0 function02 = this.A08;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
                super.onDismiss(dialogInterface);
                return;
            }
            str = "ugcAiBotPickerLogger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A04 != null) {
            CKV ckvA06 = A06(this);
            C24750yX.A0G(ckvA06, 0);
            CKV ckv = CKV.A0G;
            if (ckvA06 == ckv && getContext() != null) {
                view.setBackgroundResource(C01903.mig_bottom_sheet_immersive_nux_background);
            }
            C143036mS c143036mS = this.A04;
            if (c143036mS == null) {
                C24750yX.A0O("aiBotNuxUtils");
                throw C0RU.createAndThrow();
            }
            CKV ckvA062 = A06(this);
            FbUserSession fbUserSession = this.fbUserSession;
            boolean zA0Q = C24750yX.A0Q(0, ckvA062, fbUserSession);
            if (ckvA062 == ckv) {
                C143036mS.A03(c143036mS);
                if (C34781ei.A0Y(fbUserSession) || !zA0Q || (dialog = this.mDialog) == null || (window = dialog.getWindow()) == null) {
                    return;
                }
                AbstractC43401vU.A04(window, true);
                AbstractC43401vU.A00(getActivity(), window, A1U().BHB());
            }
        }
    }
}
