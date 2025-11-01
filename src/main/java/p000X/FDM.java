package p000X;

import android.app.Activity;
import android.app.Dialog;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.net.URISyntaxException;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class FDM extends AbstractC21295AGb {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ Dialog A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ GJ1 A03;
    public final /* synthetic */ FbSharedPreferences A04;
    public final /* synthetic */ Function0 A05;
    public final /* synthetic */ Function0 A06;
    public final /* synthetic */ Function0 A07;
    public final /* synthetic */ Function0 A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;

    public FDM(Activity activity, Dialog dialog, FbUserSession fbUserSession, GJ1 gj1, FbSharedPreferences fbSharedPreferences, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, boolean z2, boolean z3) {
        this.A01 = dialog;
        this.A09 = z;
        this.A04 = fbSharedPreferences;
        this.A03 = gj1;
        this.A02 = fbUserSession;
        this.A0B = z2;
        this.A05 = function0;
        this.A08 = function02;
        this.A0A = z3;
        this.A00 = activity;
        this.A06 = function03;
        this.A07 = function04;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() throws URISyntaxException {
        Dialog dialog = this.A01;
        if (dialog != null) {
            dialog.dismiss();
        }
        GR8.A03(this.A09);
        AbstractC22359AkK.A1Q(this.A04.edit(), AbstractC83223tV.A0i);
        GJ1.A00(this.A02, this.A03, false, Boolean.valueOf(this.A0B), "allow");
        this.A05.invoke();
        this.A08.invoke();
        if (this.A0A) {
            AbstractC10200Or.A09(this.A00, AbstractC23600vQ.A00("fb://qp_interstitial?surface_nux_id=11042&dismiss_last_qp=true"));
        }
        this.A00.finish();
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) throws URISyntaxException {
        C48c c48cEdit;
        Function0 function0;
        boolean zA0Q = C24750yX.A0Q(0, strArr, strArr2);
        Dialog dialog = this.A01;
        if (dialog != null) {
            dialog.dismiss();
        }
        GR8.A03(this.A09);
        if (AnonymousClass001.A1O(strArr.length)) {
            if (strArr2.length == 0) {
                GJ1.A00(this.A02, this.A03, false, Boolean.valueOf(this.A0B), "no_action");
            } else {
                FbSharedPreferences fbSharedPreferences = this.A04;
                if (fbSharedPreferences.Ac7(AbstractC83223tV.A0j, false) || fbSharedPreferences.Ac7(AbstractC83223tV.A0i, false)) {
                    GR8.A01(fbSharedPreferences);
                    c48cEdit = fbSharedPreferences.edit();
                    c48cEdit.CkF(AbstractC83223tV.A0o, "don't_allow");
                    c48cEdit.commit();
                    GJ1.A00(this.A02, this.A03, false, Boolean.valueOf(this.A0B), "don't_allow");
                    function0 = this.A06;
                } else {
                    GJ1.A00(this.A02, this.A03, false, Boolean.valueOf(this.A0B), "soft_deny_click_empty");
                    GR8.A02(fbSharedPreferences);
                    C48c c48cEdit2 = fbSharedPreferences.edit();
                    c48cEdit2.CkF(AbstractC83223tV.A0o, "soft_deny_click_empty");
                    c48cEdit2.commit();
                }
            }
            function0 = this.A07;
        } else {
            FbSharedPreferences fbSharedPreferences2 = this.A04;
            C28051Cd c28051Cd = AbstractC83223tV.A0j;
            if (fbSharedPreferences2.Ac7(c28051Cd, false)) {
                C48c c48cEdit3 = fbSharedPreferences2.edit();
                c48cEdit3.CkF(AbstractC83223tV.A0o, "soft_deny_click_empty");
                c48cEdit3.commit();
                GR8.A02(fbSharedPreferences2);
                GJ1.A00(this.A02, this.A03, false, Boolean.valueOf(this.A0B), "soft_deny_click_empty");
                function0 = this.A07;
            } else {
                GR8.A01(fbSharedPreferences2);
                C18N.A1I(fbSharedPreferences2.edit(), c28051Cd, zA0Q);
                c48cEdit = fbSharedPreferences2.edit();
                c48cEdit.CkF(AbstractC83223tV.A0o, "don't_allow");
                c48cEdit.commit();
                GJ1.A00(this.A02, this.A03, false, Boolean.valueOf(this.A0B), "don't_allow");
                function0 = this.A06;
            }
        }
        function0.invoke();
        this.A08.invoke();
        if (this.A0A) {
            AbstractC10200Or.A09(this.A00, AbstractC23600vQ.A00("fb://qp_interstitial?surface_nux_id=11042&dismiss_last_qp=true"));
        }
        this.A00.finish();
    }
}
