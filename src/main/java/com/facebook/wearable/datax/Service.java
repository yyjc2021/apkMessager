package com.facebook.wearable.datax;

import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.C22611AoV;
import p000X.C24750yX;
import p000X.Q96;
import p000X.QC7;
import p000X.RWM;
import p000X.RcX;

/* loaded from: classes10.dex */
public class Service extends QC7 {
    public static final Q96 Companion = new Q96();
    public static final String TAG = "DataXService";

    /* renamed from: id */
    public final int f3837id;

    /* renamed from: native, reason: not valid java name */
    public final RcX f3879native;
    public Function1 onConnected;
    public Function1 onDisconnected;
    public Function2 onReceived;

    public Service(int i) {
        this.f3837id = i;
        ReferenceQueue referenceQueue = RcX.A03;
        this.f3879native = new RcX(this, new C22611AoV(this, 11), allocateNative(i));
    }

    private final native long allocateNative(int i);

    public static final native void deallocateNative(long j);

    public static /* synthetic */ void getNative$annotations() {
    }

    private final void handleConnected(RemoteChannel remoteChannel) {
        Function1 function1 = this.onConnected;
        if (function1 != null) {
            function1.invoke(remoteChannel);
        }
    }

    private final void handleDisconnected(RemoteChannel remoteChannel) {
        Function1 function1 = this.onDisconnected;
        if (function1 != null) {
            function1.invoke(remoteChannel);
        }
        RcX.A05.execute(RWM.A00);
    }

    private final native long handleNative(long j);

    private final void handleReceived(RemoteChannel remoteChannel, int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        C24750yX.A0C(byteBufferAsReadOnlyBuffer);
        TypedBuffer typedBuffer = new TypedBuffer(i, byteBufferAsReadOnlyBuffer);
        try {
            onReceived(remoteChannel, typedBuffer);
            ByteBuffer byteBuffer2 = typedBuffer.bytes;
            if (byteBuffer2 != null) {
                byteBuffer2.rewind();
            }
            Function2 function2 = this.onReceived;
            if (function2 != null) {
                function2.invoke(remoteChannel, typedBuffer);
            }
        } finally {
            typedBuffer.bytes = null;
        }
    }

    private final native void unregisterNative(long j);

    public final long getHandle$fbandroid_java_com_facebook_wearable_datax_datax() {
        return handleNative(this.f3879native.A00());
    }

    public final int getId() {
        return this.f3837id;
    }

    public final Function1 getOnConnected() {
        return this.onConnected;
    }

    public final Function1 getOnDisconnected() {
        return this.onDisconnected;
    }

    public final Function2 getOnReceived() {
        return this.onReceived;
    }

    public void onConnected(RemoteChannel remoteChannel) {
    }

    public void onDisconnected(RemoteChannel remoteChannel) {
    }

    public void onReceived(RemoteChannel remoteChannel, TypedBuffer typedBuffer) {
    }

    public void onUnregister() {
    }

    public final void setOnConnected(Function1 function1) {
        this.onConnected = function1;
    }

    public final void setOnDisconnected(Function1 function1) {
        this.onDisconnected = function1;
    }

    public final void setOnReceived(Function2 function2) {
        this.onReceived = function2;
    }

    public final void unregister() {
        unregisterNative(this.f3879native.A00());
        RcX.A05.execute(RWM.A00);
    }
}
