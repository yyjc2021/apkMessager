package com.facebook.common.irpgo;

import android.content.Context;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p000X.AbstractC18130li;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.C14O;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class IRPGO {
    public static final IRPGO INSTANCE = new IRPGO();

    static {
        C20050pB.loadLibrary("irpgoclient");
    }

    public static final int computeModuleId(String str) throws NoSuchAlgorithmException {
        C24750yX.A0G(str, 0);
        String name = AnonymousClass001.A0G(str).getName();
        C24750yX.A0C(name);
        int iA07 = AbstractC18130li.A07(name, ".", name.length() - 1);
        if (iA07 != -1) {
            name = C24750yX.A05(name, 0, iA07);
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            C24750yX.A0C(messageDigest);
            messageDigest.update(AbstractC93744aC.A1Z(name, AnonymousClass062.A05));
            byte[] bArrDigest = messageDigest.digest();
            C24750yX.A0C(bArrDigest);
            byte[] bArrA0Q = C14O.A0Q(bArrDigest, 0, 4);
            int length = bArrA0Q.length;
            int i = (length / 2) - 1;
            if (i >= 0) {
                int i2 = length - 1;
                int i3 = 0;
                while (true) {
                    byte b = bArrA0Q[i3];
                    bArrA0Q[i3] = bArrA0Q[i2];
                    bArrA0Q[i2] = b;
                    i2--;
                    if (i3 == i) {
                        break;
                    }
                    i3++;
                }
            }
            return ByteBuffer.wrap(bArrA0Q).getInt();
        } catch (NoSuchAlgorithmException unused) {
            return 0;
        }
    }

    private final native int[] dumpIRPGOProfiles(String str);

    public static final File getProfilePath(Context context, String str) {
        File dir = context.getDir(str, C24750yX.A0U(context, str) ? 1 : 0);
        C24750yX.A0C(dir);
        return dir;
    }

    public final native byte[] dumpProfileRawDataToFiles(String str, boolean z);

    public final native long[] getExecutedFunctionIds();

    public final native byte[] getProfileRawData(boolean z);

    public final native void resetIRPGOProfileCounters();
}
