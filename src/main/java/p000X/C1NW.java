package p000X;

import com.facebook.cipher.jni.DecryptHybrid;
import com.facebook.cipher.jni.EncryptHybrid;
import com.facebook.soloader.NativeLibrary;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.1NW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1NW extends NativeLibrary {
    public C1NW() {
        super(Arrays.asList(new Runnable() { // from class: X.1Na
            public static final String __redex_internal_original_name = "ConcealNativeLibrary$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C20050pB.loadLibrary("fb");
            }
        }, new Runnable() { // from class: X.1Ne
            public static final String __redex_internal_original_name = "ConcealNativeLibrary$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C20050pB.loadLibrary("concealjni");
            }
        }));
    }

    @Override // com.facebook.soloader.NativeLibrary
    public void A01() {
        byte[] bArr = new byte[C1Pb.A00(C0RG.A01)];
        byte[] bArr2 = new byte[0];
        EncryptHybrid encryptHybrid = new EncryptHybrid();
        encryptHybrid.mHybridData = EncryptHybrid.initHybrid(bArr, new byte[12], bArr2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        byte[] bArrStart = encryptHybrid.start();
        byte[] bArrEnd = encryptHybrid.end();
        DecryptHybrid decryptHybrid = new DecryptHybrid();
        decryptHybrid.mHybridData = DecryptHybrid.initHybrid(bArr, bArr2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        decryptHybrid.start(bArrStart);
        if (!decryptHybrid.end(bArrEnd)) {
            throw new UnsatisfiedLinkError("Native implementation loaded but failed test.");
        }
    }

    public void A03() throws C79173m6 {
        try {
            A00();
        } catch (Throwable th) {
            throw new C79173m6(th);
        }
    }
}
