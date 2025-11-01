package com.facebook.wearable.common.comms.hera.shared.p135native;

import android.util.Log;
import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.meta.wearable.warp.core.api.common.ManagedBufferPool;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import com.meta.wearable.warp.core.intf.transport.IJavaTransport;
import com.meta.wearable.warp.core.intf.transport.ITransport;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C08Q;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.EnumC39789Iuw;
import p000X.InterfaceC44402Kw5;

/* loaded from: classes10.dex */
public final class JavaTransportAdapter implements ITransport {
    public static final Companion Companion = new Companion();
    public static final String TAG = "Hera.JavaTransAdapter";
    public final HybridData mHybridData;
    public final IJavaTransport transport;

    public final class MessageQueueToNativeAdapter implements InterfaceC44402Kw5 {
        public MessageQueueToNativeAdapter() {
        }

        public void clear() {
        }

        public C08Q getCallback() {
            throw AnonymousClass001.A0p();
        }

        @Override // p000X.InterfaceC44402Kw5
        public void send(int i, Object obj, int i2, int i3, int i4) {
            C24750yX.A0G(obj, 1);
            try {
                if (!(obj instanceof ManagedBufferPool.ManagedBuffer)) {
                    if (obj instanceof IManagedBufferPool.IManagedBuffer) {
                        JavaTransportAdapter.this.onIncomingBuffer(i3, (IManagedBufferPool.IManagedBuffer) obj);
                        return;
                    } else {
                        Log.e(JavaTransportAdapter.TAG, "Unsupported buffer type. Dropped.");
                        return;
                    }
                }
                AutoCloseable autoCloseable = (AutoCloseable) obj;
                try {
                    JavaTransportAdapter.this.onIncomingBuffer(i3, (IManagedBufferPool.IManagedBuffer) obj);
                    if (autoCloseable != null) {
                        autoCloseable.close();
                    }
                } finally {
                }
            } catch (Throwable th) {
                UtilsKt.handleUncaughtException(th);
            }
        }

        public void setCallback(C08Q c08q) {
            throw AnonymousClass001.A0p();
        }
    }

    public JavaTransportAdapter(Function0 function0) {
        C24750yX.A0G(function0, 1);
        HeraNativeLoader.load();
        IJavaTransport iJavaTransport = (IJavaTransport) function0.invoke();
        this.transport = iJavaTransport;
        iJavaTransport.init(new MessageQueueToNativeAdapter(), new C03451());
        this.mHybridData = initHybrid(iJavaTransport.getMtu());
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void onIncomingBuffer(int i, IManagedBufferPool.IManagedBuffer iManagedBuffer);

    private final void onOutgoingBuffer(int i, IManagedBufferPool.IManagedBuffer iManagedBuffer) {
        try {
            iManagedBuffer.consume(new C03461(i));
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void onRemoteAvailability(int i, boolean z, int i2);

    @Override // com.meta.wearable.warp.core.intf.transport.ITransport
    public int getMtu() {
        return this.transport.getMtu();
    }

    @Override // com.meta.wearable.warp.core.intf.transport.ITransport
    public boolean start() {
        return this.transport.start();
    }

    @Override // com.meta.wearable.warp.core.intf.transport.ITransport
    public void stop() {
        this.transport.stop();
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.JavaTransportAdapter$1 */
    public final class C03451 extends C0RQ implements Function3 {
        public C03451() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke(AnonymousClass001.A01(obj), AnonymousClass001.A1U(obj2), (EnumC39789Iuw) obj3);
            return C0Es.A00;
        }

        public final void invoke(int i, boolean z, EnumC39789Iuw enumC39789Iuw) {
            C24750yX.A0G(enumC39789Iuw, 2);
            JavaTransportAdapter.this.onRemoteAvailability(i, z, enumC39789Iuw.ordinal());
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.native.JavaTransportAdapter$onOutgoingBuffer$1 */
    public final class C03461 extends C0RQ implements Function1 {
        public final /* synthetic */ int $remoteNodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03461(int i) {
            super(1);
            this.$remoteNodeId = i;
        }

        public final void invoke(ByteBuffer byteBuffer) {
            C24750yX.A0G(byteBuffer, 0);
            JavaTransportAdapter.this.transport.write(0, byteBuffer.remaining(), byteBuffer, this.$remoteNodeId);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ByteBuffer) obj);
            return C0Es.A00;
        }
    }
}
