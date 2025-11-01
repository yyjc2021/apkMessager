package com.facebook.tigon;

import java.io.PrintStream;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.AbstractC85783z5;

/* loaded from: classes3.dex */
public class TigonCallbacksIntegerBufferJavaHelper {
    public static void onEOM(TigonCallbacks tigonCallbacks, byte[] bArr, int i) {
        boolean z;
        try {
        } catch (OutOfMemoryError e) {
            e = e;
            z = false;
        }
        try {
            tigonCallbacks.onEOM(AbstractC85783z5.A01(bArr, i));
        } catch (OutOfMemoryError e2) {
            e = e2;
            z = true;
            String strA0x = AbstractC10760Rg.A0x("OutOfMemory in TigonCallbacksIntegerBufferJavaHelper onEOM. size:", String.valueOf(i), " tigonSummaryDeserialized:", String.valueOf(z));
            PrintStream printStream = System.out;
            printStream.println(strA0x);
            printStream.println(Arrays.toString(e.getStackTrace()));
            throw new Error(strA0x, e);
        }
    }

    public static void onError(TigonCallbacks tigonCallbacks, byte[] bArr, int i, byte[] bArr2, int i2) {
        tigonCallbacks.onError(AbstractC85783z5.A00.A02(bArr, i), AbstractC85783z5.A01(bArr2, i2));
    }

    public static void onResponse(TigonCallbacks tigonCallbacks, byte[] bArr, int i) {
        tigonCallbacks.onResponse(AbstractC85783z5.A00(bArr, i));
    }

    public static void onStarted(TigonCallbacks tigonCallbacks, byte[] bArr, int i) {
        tigonCallbacks.onStarted(AbstractC85783z5.A00.A03(bArr, i));
    }

    public static void onWillRetry(TigonCallbacks tigonCallbacks, byte[] bArr, int i, byte[] bArr2, int i2) {
        tigonCallbacks.onWillRetry(AbstractC85783z5.A00.A02(bArr, i), AbstractC85783z5.A01(bArr2, i2));
    }
}
