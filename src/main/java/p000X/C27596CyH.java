package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CyH */
/* loaded from: classes6.dex */
public final class C27596CyH {
    public final /* synthetic */ Fragment A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ ThreadCustomizationPickerFragment A02;
    public final /* synthetic */ C6UJ A03;

    @NeverInline
    public C27596CyH(Fragment fragment, C0X0 c0x0, ThreadCustomizationPickerFragment threadCustomizationPickerFragment, C6UJ c6uj) {
        this.A03 = c6uj;
        this.A01 = c0x0;
        this.A00 = fragment;
        this.A02 = threadCustomizationPickerFragment;
    }

    public void A00(Emoji emoji, String str) {
        InterfaceC163707kt interfaceC163707kt = this.A03.A07;
        ThreadCustomizationPickerFragment threadCustomizationPickerFragment = this.A02;
        interfaceC163707kt.CBh(emoji, str, threadCustomizationPickerFragment.requireArguments().getString(Property.SYMBOL_Z_ORDER_SOURCE));
        threadCustomizationPickerFragment.A10();
    }

    public void A01(ThreadThemeInfo threadThemeInfo, String str, boolean z, boolean z2) {
        C24750yX.A0G(threadThemeInfo, 0);
        C6UJ c6uj = this.A03;
        InterfaceC187048r6 interfaceC187048r6BJM = c6uj.A06.BJM();
        long j = interfaceC187048r6BJM.BIk().A0S;
        long j2 = threadThemeInfo.A0S;
        if (j != j2) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c6uj.A02);
            if (j2 != 1445431836365195L) {
                C27397CuK c27397CuK = ThemePreviewFragment.A0C;
                ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6BJM.BIk();
                InterfaceC1519378y interfaceC1519378y = c6uj.A09;
                ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
                ThreadSummary threadSummary = interfaceC1519378y.AiQ().A03;
                c0m4A0I.get();
                c27397CuK.A00(threadKeyBIw, threadSummary, threadThemeInfo, threadThemeInfoBIk, null, z, false, z2, false, false, false, false).A0x(this.A01, "ThemePreviewFragment");
                String strBLV = threadThemeInfo.BLV();
                C24750yX.A0C(strBLV);
                EnumC26012CNm enumC26012CNmA00 = AbstractC26364CcG.A00(strBLV);
                C273418w.A0G(c6uj.A03);
                GSY.A01(enumC26012CNmA00, interfaceC1519378y.BIw(), str, j2);
                return;
            }
        }
        CXQ cxq = (CXQ) c6uj.A01.get();
        Context context = this.A00.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        FbUserSession fbUserSession = c6uj.A00;
        ThreadCustomizationPickerFragment threadCustomizationPickerFragment = this.A02;
        threadCustomizationPickerFragment.requireArguments().getString(Property.SYMBOL_Z_ORDER_SOURCE);
        cxq.A00(context, c6uj.A08.getChildFragmentManager(), fbUserSession, c6uj.A09.BIw(), threadThemeInfo, null, str, false);
        threadCustomizationPickerFragment.A10();
    }
}
