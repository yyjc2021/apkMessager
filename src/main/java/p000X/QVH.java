package p000X;

import com.facebook.papaya.store.encryptor.otp.Encryptor;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes10.dex */
public final class QVH {
    public static ImmutableMap A00;
    public static String A01;
    public static boolean A02;

    public static synchronized void A00() {
        if (!A02) {
            A01 = "encryptor1";
            WzI wzI = Encryptor.Companion;
            A00 = ImmutableMap.m424of((Object) "encryptor1", (Object) new Encryptor(C14280dL.A00(), A01));
            A02 = true;
        }
    }
}
