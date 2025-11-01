package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation;
import redex.C$StoreFenceHelper;

/* renamed from: X.Flx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33221Flx {
    public static SettingsDrawerFolderSectionImplementation A00(Context context, FbUserSession fbUserSession, C22598AoH c22598AoH) {
        C18P.A1I(context, fbUserSession);
        C24750yX.A0G(c22598AoH, 3);
        SettingsDrawerFolderSectionImplementation settingsDrawerFolderSectionImplementation = new SettingsDrawerFolderSectionImplementation();
        settingsDrawerFolderSectionImplementation.A00 = context;
        settingsDrawerFolderSectionImplementation.A01 = fbUserSession;
        settingsDrawerFolderSectionImplementation.A04 = c22598AoH;
        settingsDrawerFolderSectionImplementation.A02 = new C35235Gnu(settingsDrawerFolderSectionImplementation, 3);
        C271818c.A00(68049).get();
        C33658FtM c33658FtM = (C33658FtM) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_folderitem_HomeDrawerFolderItemInterfaceSpec", "Settings", new Object[]{settingsDrawerFolderSectionImplementation.A00, settingsDrawerFolderSectionImplementation.A02, settingsDrawerFolderSectionImplementation.A01, C34831en.A00() ? CKX.A0G : CKX.A0D});
        C32640FSv c32640FSv = new C32640FSv();
        c32640FSv.A00 = c33658FtM;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        settingsDrawerFolderSectionImplementation.A03 = c32640FSv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return settingsDrawerFolderSectionImplementation;
    }
}
