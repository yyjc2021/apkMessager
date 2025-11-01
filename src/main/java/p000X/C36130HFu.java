package p000X;

import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.presence.api.model.NoteWithUserInfo;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* renamed from: X.HFu */
/* loaded from: classes7.dex */
public final class C36130HFu implements Comparator {

    /* renamed from: $t */
    public final int f2058$t;
    public final Object A00;

    public C36130HFu(Object obj, int i) {
        this.f2058$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x008d  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparableValueOf;
        Comparable comparableValueOf2;
        int iA0E;
        int iA0E2;
        switch (this.f2058$t) {
            case 0:
                iA0E = ((FDX) obj).A0E();
                iA0E2 = ((FDX) obj2).A0E();
                return iA0E - iA0E2;
            case 1:
                List list = (List) this.A00;
                int iIndexOf = list.indexOf(((NoteWithUserInfo) obj).A01.A17);
                if (iIndexOf < 0) {
                    iIndexOf = Integer.MAX_VALUE;
                }
                comparableValueOf = Integer.valueOf(iIndexOf);
                int iIndexOf2 = list.indexOf(((NoteWithUserInfo) obj2).A01.A17);
                comparableValueOf2 = Integer.valueOf(iIndexOf2 >= 0 ? iIndexOf2 : Integer.MAX_VALUE);
                break;
            case 2:
                SavedReplyItem savedReplyItem = (SavedReplyItem) obj;
                SavedReplyItem savedReplyItem2 = (SavedReplyItem) obj2;
                Long l = savedReplyItem.A01;
                boolean z = false;
                if (l != null && AnonymousClass001.A06() - l.longValue() <= 86400) {
                    z = true;
                }
                Long l2 = savedReplyItem2.A01;
                boolean z2 = false;
                if (l2 != null && AnonymousClass001.A06() - l2.longValue() <= 86400) {
                    z2 = true;
                }
                if (z2 ^ z) {
                    return z ? -1 : 1;
                }
                Long l3 = savedReplyItem2.A05;
                long jLongValue = l3 == null ? 0L : l3.longValue();
                Long l4 = savedReplyItem.A05;
                return (int) (jLongValue - (l4 != null ? l4.longValue() : 0L));
            case 3:
                return (int) (((FXw) obj).A00 - ((FXw) obj2).A00);
            case 4:
                InterfaceC36382HQh interfaceC36382HQh = EEv.A06;
                C30246EEu c30246EEu = (C30246EEu) ((EEv) obj2).A03(interfaceC36382HQh);
                if (c30246EEu != null) {
                    MessageSearchThreadModel messageSearchThreadModel = c30246EEu.A0A;
                    MessageSearchMessageModel messageSearchMessageModel = c30246EEu.A09;
                    long j = messageSearchThreadModel != null ? messageSearchThreadModel.A01 : messageSearchMessageModel != null ? messageSearchMessageModel.A00 : 0L;
                    comparableValueOf = Long.valueOf(j);
                    C30246EEu c30246EEu2 = (C30246EEu) ((EEv) obj).A03(interfaceC36382HQh);
                    if (c30246EEu2 != null) {
                        MessageSearchThreadModel messageSearchThreadModel2 = c30246EEu2.A0A;
                        MessageSearchMessageModel messageSearchMessageModel2 = c30246EEu2.A09;
                        long j2 = messageSearchThreadModel2 != null ? messageSearchThreadModel2.A01 : messageSearchMessageModel2 != null ? messageSearchMessageModel2.A00 : 0L;
                        comparableValueOf2 = Long.valueOf(j2);
                        break;
                    }
                }
            case 5:
                Map map = (Map) this.A00;
                C9HR c9hr = (C9HR) map.get(((C186298pl) obj).A01);
                Integer numValueOf = c9hr != null ? Integer.valueOf(c9hr.A02) : null;
                C9HR c9hr2 = (C9HR) map.get(((C186298pl) obj2).A01);
                return C06B.A00(numValueOf, c9hr2 != null ? Integer.valueOf(c9hr2.A02) : null);
            default:
                iA0E = ((String) obj2).length();
                iA0E2 = ((String) obj).length();
                return iA0E - iA0E2;
        }
        return C06B.A00(comparableValueOf, comparableValueOf2);
    }
}
