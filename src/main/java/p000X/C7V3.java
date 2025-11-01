package p000X;

import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.7V3, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7V3 {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MediaResourceSendSource A00(String str) {
        List listA0t;
        String[] strArrA1b;
        int length;
        List listA0x;
        List listA0t2;
        String[] strArrA1b2;
        int length2;
        Iterator<E> it;
        Object next;
        C5VY c5vy;
        String str2;
        C5VZ c5vz;
        Object next2;
        if (str != null && str.length() != 0) {
            List listA04 = new C03L("_").A04(str, 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
                strArrA1b = C18N.A1b(listA0t, 0);
                length = strArrA1b.length;
                if (length <= 2) {
                    listA0x = AbstractC93744aC.A0x(strArrA1b[0], "#", 0);
                    if (listA0x.isEmpty()) {
                    }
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
                strArrA1b = C18N.A1b(listA0t, 0);
                length = strArrA1b.length;
                if (length <= 2 && length >= 1) {
                    listA0x = AbstractC93744aC.A0x(strArrA1b[0], "#", 0);
                    if (listA0x.isEmpty()) {
                        ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x);
                        while (listIteratorA0z2.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z2) != 0) {
                                listA0t2 = C18P.A0t(listA0x, listIteratorA0z2);
                                break;
                            }
                        }
                        listA0t2 = C17700kr.A00;
                        strArrA1b2 = C18N.A1b(listA0t2, 0);
                        length2 = strArrA1b2.length;
                        if (length2 <= 2 && length2 >= 1) {
                            String str3 = strArrA1b2[0];
                            it = C5VY.A00.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (C24750yX.areEqual(((C5VY) next).analyticsName, str3)) {
                                    break;
                                }
                            }
                            c5vy = (C5VY) next;
                            if (c5vy == null) {
                                c5vy = C5VY.A0q;
                            }
                            if (length2 <= 1) {
                                str2 = strArrA1b2[1];
                                if (str2.length() <= 0) {
                                    str2 = null;
                                }
                            }
                            if (length <= 1) {
                                String str4 = strArrA1b[1];
                                Iterator<E> it2 = C5VZ.A00.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it2.next();
                                    if (C24750yX.areEqual(((C5VZ) next2).analyticsName, str4)) {
                                        break;
                                    }
                                }
                                c5vz = (C5VZ) next2;
                                if (c5vz == null) {
                                    c5vz = C5VZ.A08;
                                }
                            }
                            return new MediaResourceSendSource(c5vy, c5vz, str2);
                        }
                    } else {
                        listA0t2 = C17700kr.A00;
                        strArrA1b2 = C18N.A1b(listA0t2, 0);
                        length2 = strArrA1b2.length;
                        if (length2 <= 2) {
                            String str32 = strArrA1b2[0];
                            it = C5VY.A00.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                }
                            }
                            c5vy = (C5VY) next;
                            if (c5vy == null) {
                            }
                            if (length2 <= 1) {
                            }
                            if (length <= 1) {
                            }
                            return new MediaResourceSendSource(c5vy, c5vz, str2);
                        }
                    }
                }
            }
        }
        return MediaResourceSendSource.A03;
    }
}
