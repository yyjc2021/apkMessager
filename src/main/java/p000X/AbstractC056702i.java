package p000X;

/* renamed from: X.02i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC056702i {
    public static volatile int A00;

    public static void A00() {
        if (A00 == 0) {
            synchronized (AbstractC056702i.class) {
                if (A00 == 0) {
                    A00 = -1;
                }
            }
        }
    }

    public AbstractC056702i() {
        throw C0RU.createAndThrow();
    }
}
