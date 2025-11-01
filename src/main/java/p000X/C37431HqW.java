package p000X;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.io.IOException;

/* renamed from: X.HqW */
/* loaded from: classes8.dex */
public final class C37431HqW extends C4C1 implements C0LR {
    public static final String __redex_internal_original_name = "TosAcceptanceDialogFragment";
    public InterfaceC44456Kwy A00;
    public C48314Mz8 A01;
    public FbUserSession A02;
    public C0M4 A03;
    public String A04;
    public final C0M4 A05 = AbstractC93744aC.A0G();

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String string = requireContext().getString(2132034648, AbstractC10760Rg.A12("<a href=\"", ECE.A00(536), "\">", getString(2132034651), "</a>"), AbstractC10760Rg.A12("<a href=\"", "https://m.facebook.com/privacy/policy?entry_point=preloads", "\">", getString(2132034650), "</a>"), AbstractC10760Rg.A12("<a href=\"", this.A04, "\">", getString(2132034649), "</a>"));
        C41804Jnv c41804Jnv = new C41804Jnv(getActivity());
        c41804Jnv.A03(2132034652);
        if (string == null) {
            string = "";
        }
        c41804Jnv.A0A(Html.fromHtml(string));
        c41804Jnv.A05(DialogInterfaceOnClickListenerC42096JvP.A00(this, 23), 2132034647);
        DialogC37024HhJ dialogC37024HhJA00 = c41804Jnv.A00();
        dialogC37024HhJA00.setCanceledOnTouchOutside(false);
        return dialogC37024HhJA00;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        InterfaceC44456Kwy interfaceC44456Kwy = this.A00;
        if (interfaceC44456Kwy != null) {
            interfaceC44456Kwy.C0Y();
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        String str;
        int iA02 = C0DX.A02(371451072);
        super.onCreate(bundle);
        this.A02 = ECJ.A09(this);
        this.A01 = (C48314Mz8) AbstractC272018e.A05(115402);
        this.A03 = C271918d.A00(115401);
        int i = requireArguments().getInt("target_app");
        if (i == 1) {
            str = "https://www.facebook.com/help/1710719789144492";
        } else {
            if (i != 2) {
                IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("target_app argument must be one of the TARGET_APP_ constants");
                C0DX.A08(939901740, iA02);
                throw illegalArgumentExceptionA0L;
            }
            str = "https://www.facebook.com/help/messenger-app/1573402819647115/";
        }
        this.A04 = str;
        requireArguments().getString("sdk_dialog_reason", null);
        C0DX.A08(1070518630, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1070670463);
        super.onDestroy();
        this.A00 = null;
        C0DX.A08(-644019933, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        int iA02 = C0DX.A02(1878970965);
        super.onResume();
        JZC jzc = (JZC) this.A03.get();
        AnonymousClass066.A00(this.A02);
        if (jzc.A02()) {
            Dialog dialog = this.mDialog;
            AnonymousClass066.A00(dialog);
            TextView textView = (TextView) dialog.findViewById(R.id._name_removed__res_0x7f0b0de4);
            if (textView != null) {
                AbstractC36439HSu.A1E(textView);
            } else {
                C18N.A0I(this.A05).DBI("OXYGEN_TOS_DIALOG", "Unable to find view in order to enable support for clicking links");
            }
            i = -2006372512;
        } else {
            A0z();
            i = -1683754423;
        }
        C0DX.A08(i, iA02);
    }
}
