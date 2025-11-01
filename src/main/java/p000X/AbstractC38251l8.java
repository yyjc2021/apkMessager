package p000X;

import com.facebook.storage.ionic.fbapps.IonicFBAppConnection;
import java.util.Random;

/* renamed from: X.1l8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC38251l8 {
    public static IonicFBAppConnection A00;
    public static final Random A01 = new Random();
    public static volatile long A02;
    public static volatile boolean A03;

    public static final boolean A00() {
        long j = A02;
        return j > 0 && A03 && ((long) A01.nextInt()) % j == 0;
    }
}
