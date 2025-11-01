package p000X;

/* renamed from: X.0l0, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0l0 {
    public static final ThreadLocal[] A00;

    static {
        int i = 0;
        ThreadLocal[] threadLocalArr = new ThreadLocal[4];
        do {
            threadLocalArr[i] = new ThreadLocal();
            i++;
        } while (i < 4);
        A00 = threadLocalArr;
    }
}
