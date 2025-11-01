package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.orca.R$style.C01942;
import java.io.IOException;

/* renamed from: X.P0m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51754P0m extends AbstractC51756P0o {
    public static final String __redex_internal_original_name = "ExtraChargesDialogFragment";
    public C41671JlV A00;
    public boolean A01 = false;

    @Override // p000X.AbstractC51756P0o, p000X.AbstractC37432HqX, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setCanceledOnTouchOutside(true);
        return dialogA0y;
    }

    @Override // p000X.AbstractC51756P0o, p000X.AbstractC37432HqX, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-1245661339);
        super.onCreate(bundle);
        this.A00 = (C41671JlV) AbstractC272018e.A05(148533);
        A0q(0, C01942._name_removed__res_0x7f1f06e8);
        C0DX.A08(-791834019, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1945914239);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        ViewOnClickListenerC54169QxZ.A00(linearLayout, this, 18);
        boolean zA06 = false;
        C54175Qxh c54175Qxh = null;
        String str = this.A06;
        String str2 = this.A05;
        String string = getString(2132021593);
        ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ = new ViewOnClickListenerC54169QxZ(this, 20);
        PfB pfB = ((AbstractC51756P0o) this).A00;
        PfB pfB2 = PfB.UPSELL_WITH_SMS;
        String string2 = getString(pfB == pfB2 ? 2132021612 : 2132035687);
        ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ2 = new ViewOnClickListenerC54169QxZ(this, 19);
        if (this.A00.A00.A06("upsell_dont_warn_again") || ((AbstractC51756P0o) this).A00 == pfB2) {
            c54175Qxh = new C54175Qxh(this, 2);
            zA06 = this.A00.A00.A06(C18M.A00(59));
        }
        C37329Hno c37329Hno = new C37329Hno(context);
        C37329Hno.A00(null, viewOnClickListenerC54169QxZ2, viewOnClickListenerC54169QxZ, null, c54175Qxh, c37329Hno, null, null, null, null, null, str2, string2, string, null, str, "", 0, 0, zA06, true, false);
        linearLayout.addView(c37329Hno);
        C0DX.A08(-607025387, iA02);
        return linearLayout;
    }
}
