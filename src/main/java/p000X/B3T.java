package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3T extends C62082rd {
    public static final String __redex_internal_original_name = "CampusCommunitySuccessModalFragment";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View decorView;
        int iA02 = C0DX.A02(1467307499);
        AbstractC22353AkE.A18(AbstractC93734aB.A0D(Uri.parse("fb-messenger://threads")), this, C09a.A00().A0D());
        AbstractC272018e.A05(68401);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        C24750yX.A0G(migColorScheme, 1);
        C24078BZz c24078BZz = new C24078BZz();
        c24078BZz.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA01 = LithoView.A01(requireContext(), c24078BZz);
        Context contextRequireContext = requireContext();
        MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        C24750yX.A0I(contextRequireContext, migColorScheme2);
        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme2);
        c23061AwO.A0I(lithoViewA01);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
        Window window = dialogInterfaceC37358HogA0L.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            ((ViewGroup.LayoutParams) attributes).width = (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f1900ed);
            window.setAttributes(attributes);
        }
        Window window2 = dialogInterfaceC37358HogA0L.getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            decorView.setPadding((int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190079), (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190019), (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190079), (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f190041));
        }
        dialogInterfaceC37358HogA0L.show();
        View view = new View(requireContext());
        C0DX.A08(1871189045, iA02);
        return view;
    }
}
