package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class EJV extends AbstractC877746t {

    /* renamed from: $t */
    public final int f1668$t;

    public EJV(int i) {
        this.f1668$t = i;
    }

    @Override // p000X.AbstractC877746t
    public /* bridge */ /* synthetic */ Object A00(RankingLoggingItem rankingLoggingItem, Object obj) {
        if (this.f1668$t != 0) {
            return null;
        }
        InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) obj;
        C24750yX.A0G(interfaceC36419HRz, 0);
        if (!(interfaceC36419HRz instanceof AbstractC34804Gfb)) {
            return null;
        }
        ((AbstractC34804Gfb) interfaceC36419HRz).A00 = rankingLoggingItem;
        return null;
    }

    @Override // p000X.AbstractC877746t
    public /* bridge */ /* synthetic */ String A01(Object obj) {
        User user;
        switch (this.f1668$t) {
            case 0:
                InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) obj;
                C24750yX.A0G(interfaceC36419HRz, 0);
                if (!(interfaceC36419HRz instanceof EYC)) {
                    throw AnonymousClass002.A05(interfaceC36419HRz, "Row is not of type ContactPickerUserRow: ", AnonymousClass001.A0k());
                }
                user = ((EYC) interfaceC36419HRz).A06;
                break;
            case 1:
                return Long.toString(((GroupPresenceInfo) obj).A00.A0i.A0w());
            case 2:
                MontageBucketPreview montageBucketPreview = (MontageBucketPreview) obj;
                C24750yX.A0G(montageBucketPreview, 0);
                String str = montageBucketPreview.A06.f3830id;
                C24750yX.A0C(str);
                return str;
            case 3:
            case 4:
                return ((MontageUser) obj).A01.f3830id;
            case 5:
                user = (User) obj;
                C24750yX.A0G(user, 0);
                break;
            default:
                return null;
        }
        return user.A17;
    }
}
