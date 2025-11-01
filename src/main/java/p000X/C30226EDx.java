package p000X;

import com.facebook.messaging.contactstab.plugins.loader.customstatus.ContactsTabCustomStatusLoader;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.EDx */
/* loaded from: classes7.dex */
public final class C30226EDx implements HOJ {

    /* renamed from: $t */
    public final int f1628$t;
    public final Object A00;

    public C30226EDx(Object obj, int i) {
        this.f1628$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HOJ
    public final void CHq(List list) {
        ImmutableList immutableList;
        switch (this.f1628$t) {
            case 0:
                C30222EDt c30222EDt = (C30222EDt) this.A00;
                if (list == null) {
                    C30222EDt.A00(c30222EDt);
                    break;
                } else {
                    C30222EDt.A02(c30222EDt, list);
                    break;
                }
            case 1:
                ContactsTabCustomStatusLoader contactsTabCustomStatusLoader = (ContactsTabCustomStatusLoader) this.A00;
                if (list == null) {
                    ContactsTabCustomStatusLoader.A00(contactsTabCustomStatusLoader);
                    break;
                } else {
                    ContactsTabCustomStatusLoader.A01(contactsTabCustomStatusLoader, list);
                    break;
                }
            default:
                MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = (MessengerInternalPresenceDebugActivity) this.A00;
                C36061h6 c36061h6 = messengerInternalPresenceDebugActivity.A01;
                if (c36061h6 != null && (immutableList = c36061h6.A07) != null) {
                    MessengerInternalPresenceDebugActivity.A1C(messengerInternalPresenceDebugActivity, immutableList);
                    break;
                }
                break;
        }
    }
}
