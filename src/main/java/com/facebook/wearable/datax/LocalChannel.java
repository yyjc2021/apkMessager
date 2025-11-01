package com.facebook.wearable.datax;

import java.io.Closeable;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C51173OlY;
import p000X.C53919Qis;
import p000X.C79433mZ;
import p000X.Q94;
import p000X.QC7;
import p000X.RWM;
import p000X.RcX;

/* loaded from: classes10.dex */
public final class LocalChannel extends QC7 implements Closeable {
    public static final Q94 Companion = new Q94();

    /* renamed from: native */
    public final RcX f3877native;
    public Function0 onClosed;
    public Function1 onError;
    public Function1 onReceived;
    public final int service;

    public LocalChannel(Connection connection, int i) {
        C24750yX.A0G(connection, 1);
        this.service = i;
        ReferenceQueue referenceQueue = RcX.A03;
        this.f3877native = new RcX(this, new C51173OlY(Companion, 8), allocateNative(connection.getHandle(), i));
    }

    private final native long allocateNative(long j, int i);

    private final native void closeNative(long j);

    private final native boolean closedNative(long j);

    public static final native void deallocateNative(long j);

    private final void handleClosed() {
        Function0 function0 = this.onClosed;
        if (function0 != null) {
            function0.invoke();
        }
        RcX.A05.execute(RWM.A00);
    }

    private final void handleError(int i) {
        Function1 function1 = this.onError;
        if (function1 != null) {
            function1.invoke(new C79433mZ(new C53919Qis(i)));
        }
    }

    private final void handleReceived(int i, ByteBuffer byteBuffer) {
        Function1 function1 = this.onReceived;
        if (function1 != null) {
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            C24750yX.A0C(byteBufferAsReadOnlyBuffer);
            TypedBuffer typedBuffer = new TypedBuffer(i, byteBufferAsReadOnlyBuffer);
            try {
                function1.invoke(typedBuffer);
            } finally {
                typedBuffer.bytes = null;
            }
        }
    }

    private final native int idNative(long j);

    private final native int sendNative(long j, int i, ByteBuffer byteBuffer, int i2, int i3);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        closeNative(this.f3877native.A00());
    }

    public final boolean getClosed() {
        return this.f3877native.A01.get() == 0 || closedNative(this.f3877native.A00());
    }

    public final int getId() {
        return idNative(this.f3877native.A00());
    }

    public final Function0 getOnClosed() {
        return this.onClosed;
    }

    public final Function1 getOnError() {
        return this.onError;
    }

    public final Function1 getOnReceived() {
        return this.onReceived;
    }

    public final int getService() {
        return this.service;
    }

    public final void send(TypedBuffer typedBuffer) {
        C24750yX.A0G(typedBuffer, 0);
        ByteBuffer byteBuffer = typedBuffer.bytes;
        if (byteBuffer == null) {
            throw AnonymousClass001.A0P("invalid buffer");
        }
        C53919Qis c53919Qis = new C53919Qis(sendNative(this.f3877native.A00(), typedBuffer.type, byteBuffer, byteBuffer.position(), byteBuffer.remaining()));
        if (!c53919Qis.equals(C53919Qis.A09)) {
            throw new C79433mZ(c53919Qis);
        }
        byteBuffer.position(byteBuffer.limit());
    }

    public final void setOnClosed(Function0 function0) {
        this.onClosed = function0;
    }

    public final void setOnError(Function1 function1) {
        this.onError = function1;
    }

    public final void setOnReceived(Function1 function1) {
        this.onReceived = function1;
    }
}
