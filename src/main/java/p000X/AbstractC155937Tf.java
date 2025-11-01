package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.7Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC155937Tf {
    public static final void A00(C06A c06a, Function1 function1) {
        int i;
        C06A c06a2 = new C06A(999);
        int size = c06a.size();
        int i2 = 0;
        loop0: while (true) {
            i = 0;
            while (i2 < size) {
                c06a2.put(c06a.A04(i2), c06a.A06(i2));
                i2++;
                i++;
                if (i == 999) {
                    break;
                }
            }
            function1.invoke(c06a2);
            c06a2.clear();
        }
        if (i > 0) {
            function1.invoke(c06a2);
        }
    }
}
