package p000X;

import android.content.Context;
import android.content.pm.Signature;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23520vF {
    public static final C061204t A00 = new C061204t("-sYXRdwJA3hvue3mKpYrOZ9zSPC7b4mbgzJmdZEDO5w");
    public static final C061504w A01 = AbstractC061404v.A01(C05A.A0D(new C03R(AbstractC061304u.A0q, "com.facebook.study"), new C03R(AbstractC061304u.A0B, "com.facebook.viewpoints")));

    public static Signature A00(Context context, String[] strArr) {
        Signature signatureA00 = C0DR.A00(C0DR.A01(context, strArr[0]));
        int length = strArr.length;
        int i = 1;
        if (length > 1) {
            while (signatureA00.equals(C0DR.A00(C0DR.A01(context, strArr[i])))) {
                i++;
                if (i < length) {
                }
            }
            throw new C16960jP(AbstractC10760Rg.A0Z("packageName=", Arrays.toString(strArr)));
        }
        return signatureA00;
    }

    public static final boolean A01(Context context, String str) throws NoSuchAlgorithmException {
        C0H5 c0h5;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add(AbstractC061304u.A0j);
        hashSetA0x.add(AbstractC061304u.A13);
        hashSetA0x.add(AbstractC061304u.A1e);
        hashSetA0x.add(AbstractC061304u.A2A);
        hashSetA0x.add(AbstractC061304u.A1p);
        if (C061504w.A00(context)) {
            hashSetA0x.add(A00);
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSetA0x);
        C24750yX.A0C(setUnmodifiableSet);
        C061504w c061504wA02 = AbstractC061404v.A02(setUnmodifiableSet);
        try {
            int i = C0DR.A01(context, str).A00.uid;
            List listUnmodifiableList = Collections.unmodifiableList(C24750yX.A07(str));
            C24750yX.A0C(listUnmodifiableList);
            byte[] byteArray = A00(context, (String[]) listUnmodifiableList.toArray(new String[0])).toByteArray();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(byteArray);
                C061204t c061204t = new C061204t(Base64.encodeToString(messageDigest.digest(), 11));
                Signature signatureA00 = A00(context, (String[]) listUnmodifiableList.toArray(new String[0]));
                C24750yX.A0C(signatureA00);
                c0h5 = new C0H5(null, null, listUnmodifiableList, Collections.singletonList(c061204t), Collections.singletonList(signatureA00), i, 0);
            } catch (NoSuchAlgorithmException unused) {
                throw AnonymousClass001.A0V("Error obtaining SHA1/SHA256");
            }
        } catch (Exception unused2) {
        }
        return C061504w.A01(context, c0h5, c061504wA02) || C061504w.A01(context, c0h5, A01);
    }
}
