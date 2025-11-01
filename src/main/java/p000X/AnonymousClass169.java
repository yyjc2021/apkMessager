package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.169 */
/* loaded from: classes.dex */
public abstract class AnonymousClass169 extends C0KJ {
    public static final C16N A05(File file, Integer num) {
        C24750yX.A0G(num, 1);
        C16N c16n = new C16N();
        c16n.A01 = file;
        c16n.A02 = num;
        c16n.A00 = Integer.MAX_VALUE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c16n;
    }
}
