package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.theme.customization.model.ThemeCustomizationPickerParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Cz2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public class C27635Cz2 {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final Fragment A03;
    public final AbstractC90674Kz A04;
    public final boolean A05;
    public final boolean A06;

    @NeverInline
    public C27635Cz2(Context context, Fragment fragment, AbstractC90674Kz abstractC90674Kz, boolean z, boolean z2) {
        AbstractC165637oT.A1P(context, fragment, abstractC90674Kz);
        this.A02 = context;
        this.A03 = fragment;
        this.A05 = z;
        this.A04 = abstractC90674Kz;
        this.A06 = z2;
        this.A00 = AbstractC22354AkF.A0U(context);
        this.A01 = C273518x.A00(82601);
    }

    public final void A00() {
        ((C27522Cwe) C273418w.A0D(this.A01)).A00(this.A03.mView, AbstractC165627oS.A0o(this.A00));
    }

    public void A01(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities, InterfaceC163067jq interfaceC163067jq, long j) {
        C24750yX.A0G(fbUserSession, 0);
        A02(c0x0, threadKey, capabilities, null, ImmutableList.m410of(), Long.valueOf(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(C0X0 c0x0, ThreadKey threadKey, Capabilities capabilities, ThreadThemeInfo threadThemeInfo, ImmutableList immutableList, Long l) {
        boolean z;
        boolean z2;
        ThemeCustomizationPickerParams themeCustomizationPickerParams;
        Bundle bundle;
        ThemeCustomizationPickerParams themeCustomizationPickerParams2;
        if (c0x0.A1S() || c0x0.A0B) {
            return;
        }
        if (l == null || immutableList == null) {
            A00();
            return;
        }
        String strValueOf = String.valueOf(((C6XG) AbstractC22358AkJ.A0u(this.A04, 68549)).A00);
        ImmutableList.m410of();
        ThemeCustomizationPickerParams themeCustomizationPickerParams3 = new ThemeCustomizationPickerParams(threadKey, threadThemeInfo, immutableList, l.longValue());
        if (this.A05) {
            z = capabilities.A00(281);
        }
        if (this.A06) {
            z2 = capabilities.A00(281);
        }
        ThemeCustomizationPickerFragment themeCustomizationPickerFragmentA00 = AbstractC26457Cdr.A00(themeCustomizationPickerParams3, null, strValueOf, z, false, false, z2, false, false, false);
        Fragment fragmentA0a = c0x0.A0a("CustomizeThemePlugin");
        if (fragmentA0a instanceof ThemeCustomizationPickerFragment) {
            Bundle bundle2 = fragmentA0a.mArguments;
            if (bundle2 != null && (themeCustomizationPickerParams = (ThemeCustomizationPickerParams) bundle2.getParcelable("args_picker_params_model")) != null && (bundle = themeCustomizationPickerFragmentA00.mArguments) != null && (themeCustomizationPickerParams2 = (ThemeCustomizationPickerParams) bundle.getParcelable("args_picker_params_model")) != null && C24750yX.areEqual(themeCustomizationPickerParams.A01, themeCustomizationPickerParams2.A01)) {
                return;
            } else {
                AbstractC22359AkK.A1D(fragmentA0a, c0x0);
            }
        }
        themeCustomizationPickerFragmentA00.A0x(c0x0, "CustomizeThemePlugin");
        c0x0.A0s();
    }
}
