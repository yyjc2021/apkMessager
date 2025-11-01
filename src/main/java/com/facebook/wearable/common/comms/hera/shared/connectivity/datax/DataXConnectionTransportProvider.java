package com.facebook.wearable.common.comms.hera.shared.connectivity.datax;

import android.util.Log;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.wearable.warp.core.api.common.ManagedBufferPool;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import com.meta.wearable.warp.core.intf.transport.IJavaTransport;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C79433mZ;
import p000X.EnumC39789Iuw;
import p000X.InterfaceC44402Kw5;

/* loaded from: classes8.dex */
public final class DataXConnectionTransportProvider implements IJavaTransport {
    public static final Companion Companion = new Companion();
    public static final int INCOMING_BUFFER_POOL_MAX_SIZE = 20;
    public static final int INCOMING_BUFFER_POOL_MIN_SIZE = 5;
    public static final long INCOMING_BUFFER_POOL_POLL_TIMEOUT_MS = 10;
    public static final int MAX_BYTES_PER_DATAX_BUFFER = 16383;
    public static final int MESSAGE_TYPE_REGISTRATION = 52986;
    public static final int MESSAGE_TYPE_REGULAR = 0;
    public static final String TAG = "Hera.DataXConnectionTP";
    public LocalChannel channel;
    public final Connection connection;
    public InterfaceC44402Kw5 inQueue;
    public final ManagedBufferPool incomingBufferPool;
    public final EnumC39789Iuw linkType;
    public final int localNodeId;
    public final Function1 onError;
    public Function3 onRemoteAvailability;
    public Integer remoteNodeId;
    public final int serviceId;

    public DataXConnectionTransportProvider(Connection connection, int i, int i2, Function1 function1, EnumC39789Iuw enumC39789Iuw) {
        AbstractC22360AkL.A1N(connection, function1);
        C24750yX.A0G(enumC39789Iuw, 5);
        this.connection = connection;
        this.serviceId = i;
        this.localNodeId = i2;
        this.onError = function1;
        this.linkType = enumC39789Iuw;
        this.incomingBufferPool = new ManagedBufferPool(5, 20, MAX_BYTES_PER_DATAX_BUFFER);
    }

    private final IManagedBufferPool.IManagedBuffer convertBuffer(ByteBuffer byteBuffer) {
        IManagedBufferPool.IManagedBuffer iManagedBufferPoll = this.incomingBufferPool.poll(10L, TimeUnit.MILLISECONDS);
        if (iManagedBufferPoll == null) {
            Log.w(TAG, "Dropping incoming packet due to buffer starvation.");
            return null;
        }
        ByteBuffer buffer = iManagedBufferPoll.getBuffer();
        buffer.put(byteBuffer);
        buffer.flip();
        iManagedBufferPoll.setLimit(buffer.limit());
        return iManagedBufferPoll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleIncomingBuffer(TypedBuffer typedBuffer) {
        String strA0V;
        int i = typedBuffer.type;
        if (i == 0) {
            ByteBuffer byteBuffer = typedBuffer.bytes;
            if (byteBuffer == null) {
                return;
            }
            Integer num = this.remoteNodeId;
            if (num != null) {
                IManagedBufferPool.IManagedBuffer iManagedBufferConvertBuffer = convertBuffer(byteBuffer);
                if (iManagedBufferConvertBuffer != null) {
                    InterfaceC44402Kw5 interfaceC44402Kw5 = this.inQueue;
                    if (interfaceC44402Kw5 == null) {
                        C24750yX.A0O("inQueue");
                        throw C0RU.createAndThrow();
                    }
                    interfaceC44402Kw5.send(0, iManagedBufferConvertBuffer, typedBuffer.getSize(), num.intValue(), 0);
                    return;
                }
                return;
            }
            strA0V = "Dropped message due to missing remoteNodeId";
        } else {
            if (i == 52986) {
                handleRegistrationResponse(typedBuffer);
                return;
            }
            strA0V = AbstractC10760Rg.A0V("Unhandled message type: ", i);
        }
        Log.w(TAG, strA0V);
    }

    private final void handleRegistrationResponse(TypedBuffer typedBuffer) {
        if (typedBuffer.getSize() != 4) {
            Log.w(TAG, "Invalid registration message received");
            this.onError.invoke(AnonymousClass001.A0P("Invalid registration message received"));
            return;
        }
        Integer numValueOf = Integer.valueOf(new BigInteger(AbstractC36438HSt.A1b(typedBuffer)).intValue());
        this.remoteNodeId = numValueOf;
        Function3 function3 = this.onRemoteAvailability;
        if (function3 == null) {
            C24750yX.A0O("onRemoteAvailability");
            throw C0RU.createAndThrow();
        }
        function3.invoke(numValueOf, AnonymousClass001.A0K(), this.linkType);
    }

    private final void sendRegistration(LocalChannel localChannel) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.putInt(this.localNodeId);
        byteBufferAllocateDirect.flip();
        AbstractC36440HSv.A19(localChannel, 52986, byteBufferAllocateDirect);
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public int getMtu() {
        return MAX_BYTES_PER_DATAX_BUFFER;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void init(InterfaceC44402Kw5 interfaceC44402Kw5, Function3 function3) {
        C24750yX.A0I(interfaceC44402Kw5, function3);
        this.inQueue = interfaceC44402Kw5;
        this.onRemoteAvailability = function3;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public boolean start() {
        LocalChannel localChannel = new LocalChannel(this.connection, this.serviceId);
        localChannel.onReceived = new DataXConnectionTransportProvider$start$channel$1$1(this);
        localChannel.onError = new DataXConnectionTransportProvider$start$channel$1$2(this);
        localChannel.onClosed = new DataXConnectionTransportProvider$start$channel$1$3(this);
        this.channel = localChannel;
        sendRegistration(localChannel);
        return true;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void stop() {
        LocalChannel localChannel = this.channel;
        if (localChannel != null) {
            localChannel.close();
        }
        this.channel = null;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void write(int i, int i2, ByteBuffer byteBuffer, int i3) {
        C24750yX.A0G(byteBuffer, 2);
        LocalChannel localChannel = this.channel;
        if (localChannel == null) {
            Log.w(TAG, AbstractC10760Rg.A0q("Message with type ", " and size ", " dropped: No channel found.", i, i2));
            return;
        }
        try {
            AbstractC36440HSv.A19(localChannel, 0, byteBuffer);
        } catch (C79433mZ e) {
            Log.e(TAG, AbstractC10760Rg.A0q("Failed to send message with type ", " and size ", " due to DataX error", i, i2), e);
            this.onError.invoke(e);
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    public /* synthetic */ DataXConnectionTransportProvider(Connection connection, int i, int i2, Function1 function1, EnumC39789Iuw enumC39789Iuw, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(connection, i, i2, function1, (i3 & 16) != 0 ? EnumC39789Iuw.A03 : enumC39789Iuw);
    }
}
