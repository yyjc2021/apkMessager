package com.facebook.tigon;

import com.facebook.tigon.iface.TigonRequest;
import java.nio.ByteBuffer;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C85823z9;
import p000X.C85983zP;

/* loaded from: classes3.dex */
public class TigonCallbacks {
    public void onBody(ByteBuffer byteBuffer) {
    }

    public final void onBodyExperimental(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (byteBufferWrap == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        onBody(byteBufferWrap);
    }

    public void onEOM(C85983zP c85983zP) {
    }

    public void onError(TigonError tigonError, C85983zP c85983zP) {
    }

    public void onFirstByteFlushed(long j) {
    }

    public void onHeaderBytesReceived(long j, long j2) {
    }

    public void onLastByteAcked(long j, long j2) {
    }

    public void onResponse(C85823z9 c85823z9) {
    }

    public void onStarted(TigonRequest tigonRequest) {
    }

    public void onUploadProgress(long j, long j2) {
    }

    public void onWillRetry(TigonError tigonError, C85983zP c85983zP) {
    }
}
