package p000X;

import com.facebook.messaging.navigation.plugins.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.fbshortcutsfoldersection.FacebookShortcutsFolderSection;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.morefoldersection.MoreDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.settingsfoldersection.SettingsDrawerFolderSectionImplementation;

/* renamed from: X.Gnu */
/* loaded from: classes7.dex */
public final class C35235Gnu implements HNK {

    /* renamed from: $t */
    public final int f1884$t;
    public final Object A00;

    public C35235Gnu(Object obj, int i) {
        this.f1884$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HNK
    public final void Blu() {
        C22598AoH c22598AoH;
        switch (this.f1884$t) {
            case 0:
                c22598AoH = ((ChatsDrawerFolderImplementation) this.A00).A07;
                break;
            case 1:
                c22598AoH = ((FacebookShortcutsFolderSection) this.A00).A05;
                break;
            case 2:
                c22598AoH = ((MoreDrawerFolderImplementation) this.A00).A0A;
                break;
            default:
                c22598AoH = ((SettingsDrawerFolderSectionImplementation) this.A00).A04;
                break;
        }
        ((AbstractC140106h3) c22598AoH.A00).A1a();
    }
}
