package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.9iM */
/* loaded from: classes5.dex */
public abstract class AbstractC202079iM {
    /* JADX WARN: Removed duplicated region for block: B:110:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C9YB A00(String str, String str2) {
        PlayerOrigin playerOrigin;
        List listA0t;
        EnumC131616Hn enumC131616HnA00;
        List listA0t2;
        List listA0t3;
        if ("fb_shorts_viewer".equals(str2)) {
            return C9YB.A02;
        }
        if (str.length() != 0) {
            List listA04 = new C03L("::").A04(str, 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
                enumC131616HnA00 = C7V6.A00(C18N.A1b(listA0t, 0)[0]);
                if (enumC131616HnA00 == EnumC131616Hn.A22) {
                }
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA04, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                enumC131616HnA00 = C7V6.A00(C18N.A1b(listA0t, 0)[0]);
                if (enumC131616HnA00 == EnumC131616Hn.A22) {
                    playerOrigin = PlayerOrigin.A0m;
                } else if (str2.length() != 0) {
                    List listA0x = AbstractC93744aC.A0x(str, "::", 0);
                    if (listA0x.isEmpty()) {
                        listA0t2 = C17700kr.A00;
                        playerOrigin = new PlayerOrigin(C18N.A1b(listA0t2, 0)[0], str2);
                    } else {
                        ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x);
                        while (listIteratorA0z2.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z2) != 0) {
                                listA0t2 = C18P.A0t(listA0x, listIteratorA0z2);
                                break;
                            }
                        }
                        listA0t2 = C17700kr.A00;
                        playerOrigin = new PlayerOrigin(C18N.A1b(listA0t2, 0)[0], str2);
                    }
                } else if (AbstractC18130li.A0V(str, "::", false)) {
                    List listA0x2 = AbstractC93744aC.A0x(str, "::", 0);
                    if (listA0x2.isEmpty()) {
                        listA0t3 = C17700kr.A00;
                        playerOrigin = new PlayerOrigin(enumC131616HnA00, C18N.A1b(listA0t3, 0)[1]);
                    } else {
                        ListIterator listIteratorA0z3 = AbstractC93744aC.A0z(listA0x2);
                        while (listIteratorA0z3.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z3) != 0) {
                                listA0t3 = C18P.A0t(listA0x2, listIteratorA0z3);
                                break;
                            }
                        }
                        listA0t3 = C17700kr.A00;
                        playerOrigin = new PlayerOrigin(enumC131616HnA00, C18N.A1b(listA0t3, 0)[1]);
                    }
                }
            }
        }
        return (C24750yX.areEqual(playerOrigin, PlayerOrigin.A0r) || str.equals(EnumC131616Hn.A26.toString())) ? C9YB.A04 : C9YB.A03;
    }
}
