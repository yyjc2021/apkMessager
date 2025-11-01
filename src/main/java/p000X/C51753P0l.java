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

/* renamed from: X.P0l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51753P0l extends AbstractC51756P0o {
    public static String A00 = null;
    public static String A01 = null;
    public static final String __redex_internal_original_name = "SpinnerDialogFragment";

    @Override // p000X.AbstractC51756P0o, p000X.AbstractC37432HqX, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setCanceledOnTouchOutside(true);
        return dialogA0y;
    }

    @Override // p000X.AbstractC51756P0o, p000X.AbstractC37432HqX, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(1671050051);
        super.onCreate(bundle);
        A0q(0, C01942._name_removed__res_0x7f1f06e8);
        C0DX.A08(333274244, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(512299323);
        Context contextRequireContext = requireContext();
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        C37329Hno c37329Hno = new C37329Hno(contextRequireContext);
        String str = A01;
        C37329Hno.A02(new ViewOnClickListenerC54169QxZ(this, 0), c37329Hno, A00, getString(2132024491), str, "");
        linearLayout.addView(c37329Hno);
        C0DX.A08(-102796602, iA02);
        return linearLayout;
    }
}
