package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.09K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09K {
    public static int A00;
    public static C10020Nw A01;
    public static final List A04 = Arrays.asList("media", "mms", "mms-sms", "sms");
    public static final List A03 = Arrays.asList("com.android.", "com.google.android.");
    public static C09L[] A02 = new C09L[8];

    public static void A00(Integer num, String str, int i) {
        C10020Nw c10020Nw;
        C09L[] c09lArr;
        int i2;
        synchronized (C09K.class) {
            c10020Nw = A01;
            c09lArr = A02;
            i2 = A00;
            if (c09lArr != null) {
                A00 = i2 + 1;
            }
        }
        if (c10020Nw != null) {
            c10020Nw.A00(num, str, i);
        } else {
            if (c09lArr == null || i2 >= c09lArr.length) {
                return;
            }
            c09lArr[i2] = new C09L(num, str, i);
        }
    }
}
