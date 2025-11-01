package p000X;

import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Gx */
/* loaded from: classes5.dex */
public abstract class AbstractC194839Gx extends AbstractC878046y {
    public static final C200579f6 A00() {
        C200579f6 c200579f6 = new C200579f6();
        c200579f6.A02 = new K4I();
        c200579f6.A00 = new R3T();
        c200579f6.A04 = new R3S();
        c200579f6.A01 = new R3U();
        c200579f6.A05 = new CopyOnWriteArraySet();
        c200579f6.A03 = new R4O(c200579f6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c200579f6;
    }
}
