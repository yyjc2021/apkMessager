package p000X;

import androidx.lifecycle.Observer;
import com.facebook.messaging.encryptedbackups.plugins.inboxrestorebanner.InboxRestoreBanner;
import com.facebook.messaging.encryptedbackups.plugins.inboxrestoringbanner.InboxRestoringBanner;
import com.facebook.messaging.encryptedbackups.plugins.pinremindersinboxbanner.EbPinReminderInboxBanner;
import com.facebook.messaging.storagemanagement.upsells.plugins.upsellbanner.impl.StorageManagementUpsellBanner;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2uE */
/* loaded from: classes2.dex */
public final class C63542uE implements Observer {

    /* renamed from: $t */
    public final int f234$t;
    public final Object A00;

    @NeverInline
    public C63542uE(Object obj, int i) {
        this.f234$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        InterfaceC88964Cw interfaceC88964Cw;
        String str;
        InterfaceC88964Cw interfaceC88964Cw2;
        String str2;
        String str3;
        int i = this.f234$t;
        boolean zA1U = AnonymousClass001.A1U(obj);
        switch (i) {
            case 0:
                InboxRestoreBanner inboxRestoreBanner = (InboxRestoreBanner) this.A00;
                if (!zA1U) {
                    interfaceC88964Cw = inboxRestoreBanner.A05;
                    str = "ENCRYPTED_BACKUPS_INBOX_RESTORE_BANNER";
                    break;
                } else {
                    interfaceC88964Cw2 = inboxRestoreBanner.A05;
                    str2 = null;
                    str3 = "ENCRYPTED_BACKUPS_INBOX_RESTORE_BANNER";
                    interfaceC88964Cw2.CrY(str3, str2, false);
                    return;
                }
            case 1:
                InboxRestoringBanner inboxRestoringBanner = (InboxRestoringBanner) this.A00;
                if (!zA1U) {
                    interfaceC88964Cw = inboxRestoringBanner.A03;
                    str = "ENCRYPTED_BACKUPS_INBOX_RESTORING_BANNER";
                    break;
                } else {
                    interfaceC88964Cw2 = inboxRestoringBanner.A03;
                    str2 = null;
                    str3 = "ENCRYPTED_BACKUPS_INBOX_RESTORING_BANNER";
                    interfaceC88964Cw2.CrY(str3, str2, false);
                    return;
                }
            case 2:
                EbPinReminderInboxBanner ebPinReminderInboxBanner = (EbPinReminderInboxBanner) this.A00;
                if (!zA1U) {
                    interfaceC88964Cw = ebPinReminderInboxBanner.A06;
                    str = "ENCRYPTED_BACKUPS_PIN_REMINDER_INBOX_BANNER";
                    break;
                } else {
                    interfaceC88964Cw2 = ebPinReminderInboxBanner.A06;
                    str2 = null;
                    str3 = "ENCRYPTED_BACKUPS_PIN_REMINDER_INBOX_BANNER";
                    interfaceC88964Cw2.CrY(str3, str2, false);
                    return;
                }
            default:
                StorageManagementUpsellBanner storageManagementUpsellBanner = (StorageManagementUpsellBanner) this.A00;
                if (!zA1U) {
                    interfaceC88964Cw = storageManagementUpsellBanner.A06;
                    str = "STORAGE_MANAGEMENT_UPSELL_BANNER";
                    break;
                } else {
                    interfaceC88964Cw2 = storageManagementUpsellBanner.A06;
                    str2 = null;
                    str3 = "STORAGE_MANAGEMENT_UPSELL_BANNER";
                    interfaceC88964Cw2.CrY(str3, str2, false);
                    return;
                }
        }
        interfaceC88964Cw.Br8(str);
    }
}
