package com.facebook.wearable.airshield.securer;

import android.util.Log;
import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C53236Q8j;
import p000X.C53919Qis;
import p000X.InterfaceC55547RkG;
import p000X.PfX;

/* loaded from: classes10.dex */
public final class RelayStreamImpl implements InterfaceC55547RkG {
    public static final C53236Q8j Companion = new C53236Q8j();
    public static final String TAG = "RelayStreamImpl";
    public final HybridData mHybridData;

    /* renamed from: native, reason: not valid java name */
    public final long f3874native;
    public Function0 onClosed;
    public Function2 onCommand;
    public Function2 onReceived;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public RelayStreamImpl(long j) {
        this.f3874native = j;
        this.mHybridData = initHybrid(this, j);
    }

    private final native void detachNative(int i);

    private final native boolean flushWithErrorNative(int i);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final void handleClosed() {
        Function0 function0 = this.onClosed;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void handleCommand(int i, ByteBuffer byteBuffer) {
        Iterator<E> it = PfX.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((PfX) next).code == i) {
                if (next != null) {
                    Function2 function2 = this.onCommand;
                    if (function2 != null) {
                        function2.invoke(next, byteBuffer);
                        return;
                    }
                    return;
                }
            }
        }
        Log.e(TAG, AbstractC10760Rg.A0V("Received unknownCommand command: ", i));
    }

    private final void handleReceived(boolean z, ByteBuffer byteBuffer) {
        Function2 function2 = this.onReceived;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), byteBuffer);
        }
    }

    private final native HybridData initHybrid(RelayStreamImpl relayStreamImpl, long j);

    private final native int sendCommandNative(int i);

    private final native int sendCommandWithPayloadNative(int i, ByteBuffer byteBuffer, int i2, int i3);

    private final native int sendSpanNative(ByteBuffer byteBuffer, int i, int i2);

    private final byte streamHeader(byte b) {
        return (byte) (((byte) (b & (-64))) | ((byte) streamIdNative()));
    }

    private final native int streamIdNative();

    public void detach(PfX pfX) {
        C24750yX.A0G(pfX, 0);
        detachNative(pfX.code);
    }

    public boolean flush(C53919Qis c53919Qis) {
        C24750yX.A0G(c53919Qis, 0);
        return flushWithErrorNative(c53919Qis.A00);
    }

    public Function0 getOnClosed() {
        return this.onClosed;
    }

    public Function2 getOnCommand() {
        return this.onCommand;
    }

    public Function2 getOnReceived() {
        return this.onReceived;
    }

    public int getStreamId() {
        return streamIdNative();
    }

    public int send(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        byteBuffer.put(0, streamHeader(byteBuffer.get(0)));
        return sendSpanNative(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    public int sendCommand(PfX pfX) {
        C24750yX.A0G(pfX, 0);
        return sendCommandNative(pfX.code);
    }

    public void sendFromPeer(InterfaceC55547RkG interfaceC55547RkG, ByteBuffer byteBuffer) {
        C24750yX.A0I(interfaceC55547RkG, byteBuffer);
        if (interfaceC55547RkG.equals(this)) {
            return;
        }
        send(byteBuffer);
    }

    public void setOnClosed(Function0 function0) {
        this.onClosed = function0;
    }

    public void setOnCommand(Function2 function2) {
        this.onCommand = function2;
    }

    public void setOnReceived(Function2 function2) {
        this.onReceived = function2;
    }

    public int sendCommand(PfX pfX, ByteBuffer byteBuffer) {
        C24750yX.A0I(pfX, byteBuffer);
        return sendCommandWithPayloadNative(pfX.code, byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }
}
