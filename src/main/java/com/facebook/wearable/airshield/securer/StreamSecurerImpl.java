package com.facebook.wearable.airshield.securer;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC50867Og2;
import p000X.AbstractC53238Q8l;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C53236Q8j;
import p000X.C53239Q8m;
import p000X.C53919Qis;
import p000X.EnumC52196Pfd;
import p000X.InterfaceC55547RkG;
import p000X.Pfe;

/* loaded from: classes10.dex */
public final class StreamSecurerImpl {
    public static final C53239Q8m Companion = new C53239Q8m();
    public static final String TAG = "StreamSecurerImpl";
    public boolean initialized;
    public final boolean isFilterEnabled;
    public final HybridData mHybridData = initHybrid(this);
    public Function1 onPreambleReady;
    public Function1 onSend;
    public Function2 onStreamClosed;
    public Function2 onStreamReady;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public StreamSecurerImpl(boolean z) {
        this.isFilterEnabled = z;
    }

    private final native void closeStreamNative(int i, int i2);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final void handlePreambleReady(Preamble preamble) {
        Function1 function1 = this.onPreambleReady;
        if (function1 == null) {
            throw AnonymousClass001.A0P("onPreambleReady callback is not set");
        }
        function1.invoke(preamble);
    }

    private final int handleSend(ByteBuffer byteBuffer) {
        Function1 function1 = this.onSend;
        if (function1 != null) {
            return AnonymousClass001.A01(function1.invoke(byteBuffer));
        }
        throw AnonymousClass001.A0P("onSend callback is not set");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void handleStreamClosed(int i, int i2) {
        Object next;
        Function2 function2 = this.onStreamClosed;
        if (function2 == null) {
            C18960nH.A0E(TAG, "onError callback is not set");
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        EnumC52196Pfd enumC52196Pfd = EnumC52196Pfd.A08;
        if (i2 > enumC52196Pfd.code) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Stream error returned an unknown code: ");
            sbA0k.append(i2);
            sbA0k.append(". It may be dataX error: ");
            C18960nH.A0F("StreamError", AnonymousClass001.A0b(new C53919Qis(i2), sbA0k));
        }
        Iterator<E> it = EnumC52196Pfd.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            if (((EnumC52196Pfd) next).code == i2) {
                if (next == null) {
                    break;
                }
            }
        }
        function2.invoke(numValueOf, next);
    }

    private final void handleStreamReady(long j, byte[] bArr) {
        Stream stream = new Stream(j);
        Function2 function2 = this.onStreamReady;
        if (function2 == null) {
            throw AnonymousClass001.A0P("onStreamReady callback is not set");
        }
        function2.invoke(stream, bArr);
    }

    private final native HybridData initHybrid(StreamSecurerImpl streamSecurerImpl);

    private final native void initializeNative(boolean z, boolean z2, boolean z3);

    private final boolean linkSwitchingEnabled() {
        if (this.initialized) {
            return linkSwitchingEnabledNative();
        }
        return false;
    }

    private final native boolean linkSwitchingEnabledNative();

    private final native long openRelayedStreamNative();

    private final native int peerAirshieldVersionNative();

    private final native int receiveDataNative(ByteBuffer byteBuffer, int i, int i2);

    private final boolean relayEnabled() {
        if (this.initialized) {
            return relayEnabledNative();
        }
        return false;
    }

    private final native boolean relayEnabledNative();

    private final native byte[] rxUUIDNative();

    private final native void startNative();

    private final native void stopNative();

    private final native byte[] txUUIDNative();

    public void closeStream(int i, EnumC52196Pfd enumC52196Pfd) {
        C24750yX.A0G(enumC52196Pfd, 1);
        closeStreamNative(i, enumC52196Pfd.code);
    }

    public Function1 getOnPreambleReady() {
        return this.onPreambleReady;
    }

    public Function1 getOnSend() {
        return this.onSend;
    }

    public Function2 getOnStreamClosed() {
        return this.onStreamClosed;
    }

    public Function2 getOnStreamReady() {
        return this.onStreamReady;
    }

    public int getPeerAirshieldVersion() {
        return peerAirshieldVersionNative();
    }

    public UUID getRxUUID() {
        return AbstractC50867Og2.A0n(rxUUIDNative());
    }

    public UUID getTxUUID() {
        return AbstractC50867Og2.A0n(txUUIDNative());
    }

    public void initialize(boolean z, boolean z2, boolean z3) {
        this.initialized = true;
        initializeNative(z, z2, z3);
    }

    public boolean isFilterEnabled() {
        return this.isFilterEnabled;
    }

    public boolean isLinkSwitchingEnabled() {
        return linkSwitchingEnabled();
    }

    public boolean isRelayEnabled() {
        return relayEnabled();
    }

    public InterfaceC55547RkG openRelayStream() {
        if (!relayEnabled()) {
            return null;
        }
        C53236Q8j c53236Q8j = RelayStreamImpl.Companion;
        return new RelayStreamImpl(openRelayedStreamNative());
    }

    public Pfe receiveData(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        int iPosition = byteBuffer.position();
        int iRemaining = byteBuffer.remaining();
        byteBuffer.position(byteBuffer.limit());
        return AbstractC53238Q8l.A00(receiveDataNative(byteBuffer, iPosition, iRemaining));
    }

    public void setOnPreambleReady(Function1 function1) {
        this.onPreambleReady = function1;
    }

    public void setOnSend(Function1 function1) {
        this.onSend = function1;
    }

    public void setOnStreamClosed(Function2 function2) {
        this.onStreamClosed = function2;
    }

    public void setOnStreamReady(Function2 function2) {
        this.onStreamReady = function2;
    }

    public void start() {
        if (!this.initialized) {
            throw AnonymousClass001.A0P("StreamSecurer not initialized when starting!");
        }
        startNative();
    }

    public void stop() {
        stopNative();
    }
}
