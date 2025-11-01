package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.threadview.plugins.defaults.longClickOutside.LongPressThemePicker;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.9wX */
/* loaded from: classes5.dex */
public final class C208999wX {
    public final /* synthetic */ InterfaceC187048r6 A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ LongPressThemePicker A02;

    public C208999wX(InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, LongPressThemePicker longPressThemePicker) {
        this.A02 = longPressThemePicker;
        this.A01 = threadKey;
        this.A00 = interfaceC187048r6;
    }

    public final boolean A00() {
        LongPressThemePicker longPressThemePicker = this.A02;
        C273418w.A0G(longPressThemePicker.A02);
        C0X0 c0x0 = longPressThemePicker.A00;
        ThreadKey threadKey = this.A01;
        InterfaceC187048r6 interfaceC187048r6 = this.A00;
        ThreadCustomization threadCustomizationAiP = interfaceC187048r6.AiP();
        ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
        EnumC680338f enumC680338f = EnumC680338f.A03;
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        if (migColorSchemeB0P == null) {
            migColorSchemeB0P = AbstractC165627oS.A0o(longPressThemePicker.A03);
        }
        C157397Zw.A00(c0x0, enumC680338f, threadKey, threadCustomizationAiP, migColorSchemeB0P, threadThemeInfoBIk, "background");
        longPressThemePicker.A04.A06(threadKey, "background");
        return true;
    }
}
