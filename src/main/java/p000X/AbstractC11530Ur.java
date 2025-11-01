package p000X;

import java.util.HashSet;
import java.util.TreeSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11530Ur {
    public static final C0V4 A00() {
        C11160Td c11160Td = (C11160Td) C273318u.A06(null, 283);
        C0WD c0wd = (C0WD) C273318u.A06(null, 297);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add(new C0UV());
        C0V4 c0v4 = new C0V4();
        TreeSet treeSet = new TreeSet(new C11540Us());
        c0v4.A02 = treeSet;
        treeSet.addAll(hashSetA0x);
        c0v4.A01 = c11160Td;
        c0v4.A00 = c0wd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0v4;
    }
}
