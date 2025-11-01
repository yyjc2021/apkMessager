package com.facebook.wearable.datax;

import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C51173OlY;
import p000X.C53919Qis;
import p000X.C79433mZ;
import p000X.Q95;
import p000X.QC7;
import p000X.RcX;

/* loaded from: classes10.dex */
public final class RemoteChannel extends QC7 {
    public static final Q95 Companion = new Q95();

    /* renamed from: native */
    public final RcX f3878native;

    public RemoteChannel(long j) {
        ReferenceQueue referenceQueue = RcX.A03;
        this.f3878native = new RcX(this, new C51173OlY(Companion, 9), allocateNative(j));
    }

    private final native long allocateNative(long j);

    private final native boolean closed(long j);

    public static final native void deallocateNative(long j);

    private final native int idNative(long j);

    private final native int sendErrorNative(long j, int i);

    private final native int sendNative(long j, int i, ByteBuffer byteBuffer, int i2, int i3);

    public final long getHandle() {
        return this.f3878native.A00();
    }

    public final int getId() {
        return idNative(this.f3878native.A00());
    }

    public final boolean isClosed() {
        return closed(this.f3878native.A00());
    }

    public final void send(TypedBuffer typedBuffer) throws C79433mZ {
        C24750yX.A0G(typedBuffer, 0);
        ByteBuffer byteBuffer = typedBuffer.bytes;
        if (byteBuffer == null) {
            throw AnonymousClass001.A0P("invalid buffer");
        }
        C53919Qis c53919Qis = new C53919Qis(sendNative(this.f3878native.A00(), typedBuffer.type, byteBuffer, byteBuffer.position(), byteBuffer.remaining()));
        if (!c53919Qis.equals(C53919Qis.A09)) {
            throw new C79433mZ(c53919Qis);
        }
        byteBuffer.position(byteBuffer.limit());
    }

    public final void send(C53919Qis c53919Qis) {
        C24750yX.A0G(c53919Qis, 0);
        C53919Qis c53919Qis2 = new C53919Qis(sendErrorNative(this.f3878native.A00(), c53919Qis.A00));
        if (c53919Qis2.equals(C53919Qis.A09)) {
        } else {
            throw new C79433mZ(c53919Qis2);
        }
    }
}
