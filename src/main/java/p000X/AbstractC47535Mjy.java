package p000X;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mjy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47535Mjy {
    public static final OSO A00;

    static {
        boolean z;
        O3B o3b = new O3B();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            o3b.zza = messageDigest;
            o3b.zzb = messageDigest.getDigestLength();
            o3b.zzd = "Hashing.sha256()";
            try {
                messageDigest.clone();
                z = true;
            } catch (CloneNotSupportedException unused) {
                z = false;
            }
            o3b.zzc = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A00 = o3b;
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
