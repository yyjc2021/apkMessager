package com.facebook.wearable.datax;

import com.facebook.wearable.datax.util.MessageInfo;
import java.io.Closeable;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C08Q;
import p000X.C24750yX;
import p000X.C51173OlY;
import p000X.C53521QMi;
import p000X.C53919Qis;
import p000X.C79433mZ;
import p000X.Q92;
import p000X.QC7;
import p000X.RWM;
import p000X.RcX;

/* loaded from: classes10.dex */
public final class Connection extends QC7 implements Closeable {
    public static final Q92 Companion = new Q92();
    public boolean enableWriteMessages;

    /* renamed from: native */
    public final RcX f3876native;
    public Function1 onRead;
    public C08Q onWriteError;
    public final C53521QMi receiveFragment;
    public final Function2 writer;

    public Connection(long j) {
        this(Long.valueOf(j), null);
    }

    private final native long allocateNative(long j);

    private final native void closeNative(long j);

    private final native boolean closedNative(long j);

    public static final native void deallocateNative(long j);

    private final native MessageInfo getMessageInfoNative(long j, ByteBuffer byteBuffer, int i, int i2, boolean z);

    private final native long handleNative(long j);

    private final void handleRead(MessageInfo messageInfo) {
        Function1 function1 = this.onRead;
        if (function1 != null) {
            function1.invoke(messageInfo);
        }
    }

    private final int handleWrite(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        Function2 function2 = this.writer;
        if (function2 == null) {
            throw AnonymousClass001.A0P("invalid connection configuration");
        }
        int i = ((C53919Qis) function2.invoke(byteBuffer, byteBuffer2)).A00;
        if (this.enableWriteMessages) {
            return 61440;
        }
        return i;
    }

    private final int handleWriteError(int i, MessageInfo messageInfo, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        C53919Qis c53919Qis;
        if (this.enableWriteMessages && i == 61440) {
            i = C53919Qis.A09.A00;
        }
        C08Q c08q = this.onWriteError;
        return (c08q == null || (c53919Qis = (C53919Qis) c08q.invoke(new C53919Qis(i), messageInfo, byteBuffer, byteBuffer2)) == null) ? i : c53919Qis.A00;
    }

    private final native int interruptCodeNative(long j);

    private final native void interruptNative(long j, int i);

    private final native int mtuNative(long j);

    private final native boolean onReceivedNative(long j, ByteBuffer byteBuffer, int i, int i2);

    public final native int pollReceiveFragmentNative(long j, ByteBuffer byteBuffer, int i);

    private final native void registerServiceNative(long j, long j2);

    private final native void resetNative(long j);

    private final native int versionNative(long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        closeNative(this.f3876native.A00());
        RcX.A05.execute(RWM.A00);
    }

    public final boolean getClosed() {
        return this.f3876native.A01.get() == 0 || closedNative(this.f3876native.A00());
    }

    public final boolean getEnableWriteMessages() {
        return this.enableWriteMessages;
    }

    public final long getHandle() {
        return handleNative(this.f3876native.A00());
    }

    public final MessageInfo getMessageInfo(ByteBuffer byteBuffer, boolean z) {
        C24750yX.A0G(byteBuffer, 0);
        return getMessageInfoNative(this.f3876native.A00(), byteBuffer, byteBuffer.remaining(), byteBuffer.position(), z);
    }

    public final int getMtu() {
        return mtuNative(this.f3876native.A00());
    }

    public final Function1 getOnRead() {
        return this.onRead;
    }

    public final C08Q getOnWriteError() {
        return this.onWriteError;
    }

    public final C53521QMi getReceiveFragment() {
        return this.receiveFragment;
    }

    public final int getVersion() {
        return versionNative(this.f3876native.A00());
    }

    public final void interruptWithError(C53919Qis c53919Qis) {
        C24750yX.A0G(c53919Qis, 0);
        interruptNative(this.f3876native.A00(), c53919Qis.A00);
    }

    @Deprecated(message = "Received data can be interrupted with error", replaceWith = @ReplaceWith(expression = "onReceivedWithInterrupt(bytes: ByteBuffer): Error", imports = {}))
    public final void onReceived(ByteBuffer byteBuffer) throws C79433mZ {
        C24750yX.A0G(byteBuffer, 0);
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0P("Bytes buffer must be direct");
        }
        if (!onReceivedNative(this.f3876native.A00(), byteBuffer, byteBuffer.position(), byteBuffer.remaining())) {
            throw new C79433mZ(C53919Qis.A08);
        }
        byteBuffer.position(byteBuffer.limit());
    }

    public final C53919Qis onReceivedWithInterrupt(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0P("Bytes buffer must be direct");
        }
        int iPosition = byteBuffer.position();
        int iRemaining = byteBuffer.remaining();
        byteBuffer.position(byteBuffer.limit());
        if (!onReceivedNative(this.f3876native.A00(), byteBuffer, iPosition, iRemaining)) {
            throw new C79433mZ(C53919Qis.A08);
        }
        int iInterruptCodeNative = interruptCodeNative(this.f3876native.A00());
        return iInterruptCodeNative != 0 ? new C53919Qis(iInterruptCodeNative) : C53919Qis.A09;
    }

    public final LocalChannel openChannel(int i) {
        return new LocalChannel(this, i);
    }

    public final void register(Service service) {
        C24750yX.A0G(service, 0);
        registerServiceNative(this.f3876native.A00(), service.getHandle$fbandroid_java_com_facebook_wearable_datax_datax());
    }

    public final void reset() {
        resetNative(this.f3876native.A00());
    }

    public final void setEnableWriteMessages(boolean z) {
        this.enableWriteMessages = z;
    }

    public final void setOnRead(Function1 function1) {
        this.onRead = function1;
    }

    public final void setOnWriteError(C08Q c08q) {
        this.onWriteError = c08q;
    }

    public Connection(Long l, Function2 function2) {
        this.writer = function2;
        ReferenceQueue referenceQueue = RcX.A03;
        this.f3876native = new RcX(this, new C51173OlY(Companion, 7), allocateNative(AbstractC93754aD.A0A(l)));
        this.receiveFragment = new C53521QMi(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Connection(Function2 function2) {
        this(null, function2);
        C24750yX.A0G(function2, 1);
    }
}
