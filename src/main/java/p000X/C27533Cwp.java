package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cwp */
/* loaded from: classes6.dex */
public final class C27533Cwp {
    public final /* synthetic */ ThreadCustomizationPickerFragment A00;
    public final /* synthetic */ MigColorScheme A01;
    public final /* synthetic */ ThreadThemeInfo A02;
    public final /* synthetic */ boolean A03;

    public C27533Cwp(ThreadCustomizationPickerFragment threadCustomizationPickerFragment, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo, boolean z) {
        this.A00 = threadCustomizationPickerFragment;
        this.A03 = z;
        this.A02 = threadThemeInfo;
        this.A01 = migColorScheme;
    }

    public void A00(ThreadThemeInfo threadThemeInfo, boolean z) {
        ThreadCustomizationPickerFragment threadCustomizationPickerFragment = this.A00;
        ThreadThemeInfo threadThemeInfo2 = this.A02;
        boolean z2 = this.A03;
        MigColorScheme migColorScheme = this.A01;
        Context context = threadCustomizationPickerFragment.getContext();
        C0X0 parentFragmentManager = threadCustomizationPickerFragment.getParentFragmentManager();
        C271918d c271918dA00 = C271918d.A00(68401);
        FbUserSession fbUserSession = threadCustomizationPickerFragment.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = threadCustomizationPickerFragment.A07;
        MigColorScheme migColorScheme2 = threadCustomizationPickerFragment.A0A;
        if (migColorScheme2 == null) {
            AbstractC22352AkD.A15();
            throw C0RU.createAndThrow();
        }
        C27596CyH c27596CyH = threadCustomizationPickerFragment.A09;
        CxO cxO = new CxO();
        cxO.A02 = fbUserSession;
        cxO.A00 = context;
        cxO.A01 = parentFragmentManager;
        cxO.A07 = threadThemeInfo;
        cxO.A09 = z2;
        cxO.A08 = z;
        cxO.A03 = threadKey;
        cxO.A06 = migColorScheme2;
        cxO.A05 = c27596CyH;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0M4 c0m4 = threadCustomizationPickerFragment.A02;
        if (c0m4 == null) {
            C24750yX.A0O("customThemesGatingUtil");
            throw C0RU.createAndThrow();
        }
        c0m4.get();
        if (threadThemeInfo2 == null || threadThemeInfo2.A0S != threadThemeInfo.A0S || threadCustomizationPickerFragment.A09 == null) {
            if (C24750yX.areEqual(threadThemeInfo.BLV(), "AI_GENERATED_THEME")) {
                FbUserSession fbUserSession2 = threadCustomizationPickerFragment.A00;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                cxO.A01(fbUserSession2, false);
                return;
            }
            C27596CyH c27596CyH2 = threadCustomizationPickerFragment.A09;
            if (c27596CyH2 != null) {
                c27596CyH2.A01(threadThemeInfo, "chat_theme_picker", z2, z);
                return;
            }
            return;
        }
        if (threadThemeInfo2.BLV().equals("AI_GENERATED_THEME")) {
            FbUserSession fbUserSession3 = threadCustomizationPickerFragment.A00;
            if (fbUserSession3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            cxO.A01(fbUserSession3, true);
            return;
        }
        C273418w.A0G(threadCustomizationPickerFragment.A0H);
        if (threadCustomizationPickerFragment.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GSY.A02(threadCustomizationPickerFragment.A07);
        String strA0t = C18N.A0t(context, 2132021258);
        c271918dA00.get();
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0P(strA0t);
        c23061AwO.A05(2132021255);
        c23061AwO.A0D(new DBW(threadCustomizationPickerFragment, migColorScheme, z2, z), 2132021257);
        c23061AwO.A0B(DialogInterfaceOnClickListenerC27893DCh.A00, 2132021256);
        c23061AwO.A03();
    }
}
