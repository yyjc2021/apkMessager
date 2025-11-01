package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.16n */
/* loaded from: classes.dex */
public abstract class AbstractC267816n {
    public static final byte[] A01(InputStream inputStream) throws IOException {
        C24750yX.A0G(inputStream, 0);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, inputStream.available()));
        A00(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0C(byteArray);
        return byteArray;
    }

    public static final long A00(InputStream inputStream, OutputStream outputStream) throws IOException {
        C24750yX.A0G(inputStream, 0);
        byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
        int i = inputStream.read(bArr);
        long j = 0;
        while (i >= 0) {
            outputStream.write(bArr, 0, i);
            j += i;
            i = inputStream.read(bArr);
        }
        return j;
    }
}
