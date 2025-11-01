package com.facebook.common.bolt;

import android.content.Context;
import com.facebook.common.irpgo.IRPGO;
import com.facebook.common.miputil.MIPUtils;
import com.facebook.jni.HybridData;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import p000X.AbstractC44811L6q;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47121Mch;

/* loaded from: classes9.dex */
public final class BOLT {
    public static final C47121Mch Companion = new C47121Mch();
    public static final String TAG = "BOLT|RawProfileData";
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("bolt_utils_jni");
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid();

    public final boolean compressProfileRawDataToFile(Context context, String str) throws IOException {
        boolean zA0Q = C24750yX.A0Q(0, context, str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                ByteArrayOutputStream byteArrayOutputStreamCompressProfileRawDataImpl = new MIPUtils().compressProfileRawDataImpl(dumpProfileRawDataToFiles(AbstractC44811L6q.A0e(IRPGO.getProfilePath(context, "BoltProf"))), zA0Q);
                if (byteArrayOutputStreamCompressProfileRawDataImpl == null) {
                    fileOutputStream.close();
                    return false;
                }
                byteArrayOutputStreamCompressProfileRawDataImpl.writeTo(fileOutputStream);
                C18960nH.A0O(TAG, "Successfully wrote compressed BOLT profile raw data into `%s'", str);
                fileOutputStream.close();
                return zA0Q;
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0Q(TAG, e, "IOException thrown while writing byte array into file");
            return false;
        }
    }

    public final native byte[] dumpProfileRawDataToFiles(String str);

    public final native void resetProfileCounters();
}
