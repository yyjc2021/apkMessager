package com.facebook.wearable.airshield.securer;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC061004r;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50867Og2;
import p000X.AbstractC53238Q8l;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C53237Q8k;
import p000X.C53919Qis;
import p000X.C55340Rfw;
import p000X.Pfe;

/* loaded from: classes10.dex */
public final class Stream {
    public static final C53237Q8k Companion = new C53237Q8k();
    public static final String TAG = "AirShield::Stream";
    public final HybridData mHybridData;

    /* renamed from: native, reason: not valid java name */
    public final long f3875native;
    public Function1 onReceived;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public Stream(long j) {
        this.f3875native = j;
        this.mHybridData = initHybrid(this, j);
    }

    private final native boolean flushWithErrorNative(int i);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final void handleReceived(ByteBuffer byteBuffer) {
        if (this.onReceived == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("StreamId=");
            sbA0k.append(streamIdNative());
            C18960nH.A0G(TAG, AnonymousClass001.A0Z(byteBuffer, ", Received buffer before onReceived attached: ", sbA0k));
        }
        Function1 function1 = this.onReceived;
        if (function1 != null) {
            function1.invoke(byteBuffer);
        }
    }

    private final native HybridData initHybrid(Stream stream, long j);

    private final int parseDebugEncryptionBytes(byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i |= bArr[i2] << (i2 * 8);
        }
        return i;
    }

    private final native boolean reinitializeNative(boolean z);

    private final native byte[] rxUUIDNative();

    private final native int sendNative(ByteBuffer byteBuffer, int i, int i2);

    private final native int streamIdNative();

    private final String toHexString(byte[] bArr) {
        return AbstractC061004r.A06(C55340Rfw.A00, bArr);
    }

    private final UUID toUUID(byte[] bArr) {
        return AbstractC50867Og2.A0n(bArr);
    }

    private final native byte[] txUUIDNative();

    private final native HashMap userDataNative();

    public final boolean disableEncryption() {
        return reinitializeNative(false);
    }

    public final boolean enableEncryption() {
        return reinitializeNative(true);
    }

    public final boolean flush(C53919Qis c53919Qis) {
        C24750yX.A0G(c53919Qis, 0);
        return flushWithErrorNative(c53919Qis.A00);
    }

    public final Function1 getOnReceived() {
        return this.onReceived;
    }

    public final UUID getRxUUID() {
        return AbstractC50867Og2.A0n(rxUUIDNative());
    }

    public final int getStreamId() {
        return streamIdNative();
    }

    public final UUID getTxUUID() {
        return AbstractC50867Og2.A0n(txUUIDNative());
    }

    public final Map getUserData() {
        return userDataNative();
    }

    public final boolean reinitialize() {
        streamIdNative();
        Iterator itA0t = C18O.A0t(userDataNative());
        while (itA0t.hasNext()) {
            byte[] bArr = (byte[]) AbstractC50863Ofy.A0o(userDataNative(), C18P.A08(itA0t));
            if (bArr != null) {
                AbstractC061004r.A06(C55340Rfw.A00, bArr);
            }
        }
        boolean z = true;
        byte[] bArr2 = (byte[]) AbstractC50863Ofy.A0o(userDataNative(), 1);
        if (bArr2 != null && parseDebugEncryptionBytes(bArr2) == 1) {
            z = false;
        }
        return reinitializeNative(z);
    }

    public final Pfe send(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        return AbstractC53238Q8l.A00(sendNative(byteBuffer, byteBuffer.position(), byteBuffer.remaining()));
    }

    public final void setOnReceived(Function1 function1) {
        this.onReceived = function1;
    }
}
