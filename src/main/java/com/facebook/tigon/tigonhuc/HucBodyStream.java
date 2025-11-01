package com.facebook.tigon.tigonhuc;

import com.facebook.tigon.TigonError;
import com.facebook.tigon.iface.TigonErrorCode;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;
import p000X.AbstractC10760Rg;
import p000X.AbstractC85783z5;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class HucBodyStream {
    public long bodyLength;
    public long bytesWritten;
    public final TigonHucCallbackForwarder callbackForwarder;
    public final CountDownLatch latch;
    public final OutputStream outputStream;

    public HucBodyStream(OutputStream outputStream, CountDownLatch countDownLatch, long j, TigonHucCallbackForwarder tigonHucCallbackForwarder) {
        C18P.A1I(outputStream, countDownLatch);
        C24750yX.A0G(tigonHucCallbackForwarder, 4);
        this.outputStream = outputStream;
        this.latch = countDownLatch;
        this.bodyLength = j;
        this.callbackForwarder = tigonHucCallbackForwarder;
    }

    public final synchronized void reportBodyLength(long j) {
        this.bodyLength = j;
    }

    public final void reportError(byte[] bArr, int i) {
        C24750yX.A0G(bArr, 0);
        TigonError tigonErrorA02 = AbstractC85783z5.A00.A02(bArr, i);
        TigonHucCallbackForwarder tigonHucCallbackForwarder = this.callbackForwarder;
        TigonErrorCode tigonErrorCode = tigonErrorA02.category;
        tigonHucCallbackForwarder.onError(tigonErrorCode.value, tigonErrorA02.errorDomain, tigonErrorA02.domainErrorCode, AbstractC10760Rg.A0k(AbstractC10760Rg.A0h(AbstractC10760Rg.A0k(tigonErrorCode.toString(), " domain: ", tigonErrorA02.errorDomain), " code: ", tigonErrorA02.domainErrorCode), " detail: ", tigonErrorA02.analyticsDetail));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027 A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #1 {, blocks: (B:6:0x0006, B:8:0x0009, B:11:0x0020, B:17:0x0032, B:20:0x0042, B:16:0x0027), top: B:28:0x0006, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized int writeBytes(byte[] bArr, int i) {
        TigonHucCallbackForwarder tigonHucCallbackForwarder;
        int i2;
        String str;
        String message;
        if (bArr == null || i < 0) {
            tigonHucCallbackForwarder = this.callbackForwarder;
            i2 = TigonErrorCode.INVALID_REQUEST.value;
            str = "HucBodyStream";
            message = "Invalid buffer or size provided";
            tigonHucCallbackForwarder.onError(i2, str, 1, message);
            return 1;
        }
        if (i <= bArr.length) {
            try {
                this.outputStream.write(bArr, 0, i);
                long j = this.bytesWritten + i;
                this.bytesWritten = j;
                TigonHucCallbackForwarder tigonHucCallbackForwarder2 = this.callbackForwarder;
                long j2 = this.bodyLength;
                if (j2 == -1) {
                    j2 = j;
                }
                tigonHucCallbackForwarder2.onUploadProgress(j, j2);
                return 0;
            } catch (IOException e) {
                tigonHucCallbackForwarder = this.callbackForwarder;
                i2 = TigonErrorCode.TRANSIENT_ERROR.value;
                str = "HucBodyStream";
                message = e.getMessage();
                if (message == null) {
                    message = "";
                }
            }
        }
        tigonHucCallbackForwarder.onError(i2, str, 1, message);
        return 1;
    }

    public final void writeEOM() {
        this.latch.countDown();
    }
}
