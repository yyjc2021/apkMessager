package p000X;

import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.ephemeralsecurityalerts.EphemeralSecurityAlertsRow;
import com.facebook.messaging.navigation.plugins.settingsfolder.folderitem.SettingsFolderItem;
import com.facebook.messaging.privacy.plugins.core.mesetting.PrivacyShortcutsSetting;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;

/* renamed from: X.Grt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35429Grt implements InterfaceC162487io {

    /* renamed from: $t */
    public final int f1910$t;
    public final Object A00;

    public C35429Grt(Object obj, int i) {
        this.f1910$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162487io
    public void CcA() {
        InterfaceC36308HNj interfaceC36308HNj;
        switch (this.f1910$t) {
            case 0:
                interfaceC36308HNj = ((EphemeralSecurityAlertsRow) this.A00).A03;
                break;
            case 1:
                ((SettingsFolderItem) this.A00).A03.Blu();
                return;
            case 2:
                interfaceC36308HNj = ((PrivacyShortcutsSetting) this.A00).A07;
                break;
            default:
                ((AbstractC140106h3) ((MeSettingsDrawerHeaderImplementation) this.A00).A0B.A00).A1a();
                return;
        }
        interfaceC36308HNj.DJE();
    }
}
