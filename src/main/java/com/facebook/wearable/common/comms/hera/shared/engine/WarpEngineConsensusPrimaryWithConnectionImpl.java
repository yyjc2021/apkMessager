package com.facebook.wearable.common.comms.hera.shared.engine;

import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfig;
import com.facebook.wearable.common.comms.hera.shared.intf.HeraCallingCoordinationType;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.meta.wearable.comms.calling.hera.engine.consensus.DataListener;
import java.nio.ByteBuffer;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AbstractC069208n;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC51225Onc;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0L1;
import p000X.C0M7;
import p000X.C0RO;
import p000X.C24750yX;
import p000X.InterfaceC09210Jk;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC56071RvL;
import p000X.InterfaceC56183RxX;

/* loaded from: classes10.dex */
public final class WarpEngineConsensusPrimaryWithConnectionImpl extends AbstractC51225Onc {
    public final InterfaceC56183RxX alwaysOnRelay;
    public final CallCoordinationBroadcaster broadcaster;
    public final IRemoteRtcEndpoint connection;
    public final DataListener primaryListener;
    public final InterfaceC55742Rni remoteManagementEndpoint;
    public final IRemoteRtcEndpoint remoteRtcEndpoint;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.WarpEngineConsensusPrimaryWithConnectionImpl", m489f = "WarpEngineConsensusPrimaryWithConnectionImpl.kt", i = {0}, m490l = {45}, m491m = "load", n = {"this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.WarpEngineConsensusPrimaryWithConnectionImpl$load$1 */
    public final class C03121 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03121(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WarpEngineConsensusPrimaryWithConnectionImpl.this.load(this);
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.WarpEngineConsensusPrimaryWithConnectionImpl$load$2 */
    public final /* synthetic */ class C03132 implements InterfaceC09210Jk, InterfaceC56071RvL {
        public C03132() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC56071RvL) && (obj instanceof InterfaceC09210Jk)) {
                return C24750yX.areEqual(getFunctionDelegate(), ((InterfaceC09210Jk) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p000X.InterfaceC09210Jk
        public final C0RO getFunctionDelegate() {
            return new C0L1(3, WarpEngineConsensusPrimaryWithConnectionImpl.this, WarpEngineConsensusPrimaryWithConnectionImpl.class, "onCallCoordination", "onCallCoordination(IILjava/nio/ByteBuffer;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // p000X.InterfaceC56071RvL
        public final void onCoordination(int i, int i2, ByteBuffer byteBuffer) {
            C24750yX.A0G(byteBuffer, 2);
            WarpEngineConsensusPrimaryWithConnectionImpl.access$onCallCoordination(WarpEngineConsensusPrimaryWithConnectionImpl.this, i, i2, byteBuffer);
        }
    }

    public WarpEngineConsensusPrimaryWithConnectionImpl(HeraCallEngineConfig heraCallEngineConfig) {
        C24750yX.A0G(heraCallEngineConfig, 1);
        HeraContext heraContext = heraCallEngineConfig.heraContext;
        String strA0t = AbstractC50863Ofy.A0t(IRemoteRtcEndpoint.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        IRemoteRtcEndpoint iRemoteRtcEndpoint = (IRemoteRtcEndpoint) heraContext.getObject(strA0t);
        if (iRemoteRtcEndpoint == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.remoteRtcEndpoint = iRemoteRtcEndpoint;
        HeraContext heraContext2 = heraCallEngineConfig.heraContext;
        String strA00 = AbstractC069208n.A00(InterfaceC55742Rni.class);
        if (strA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55742Rni interfaceC55742Rni = (InterfaceC55742Rni) heraContext2.getObject(strA00);
        if (interfaceC55742Rni == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.remoteManagementEndpoint = interfaceC55742Rni;
        CallCoordinationBroadcaster callCoordinationBroadcaster = new CallCoordinationBroadcaster(iRemoteRtcEndpoint, interfaceC55742Rni);
        this.broadcaster = callCoordinationBroadcaster;
        HeraContext heraContext3 = heraCallEngineConfig.heraContext;
        String strA002 = AbstractC069208n.A00(InterfaceC56183RxX.class);
        if (strA002 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC56183RxX interfaceC56183RxX = (InterfaceC56183RxX) heraContext3.getObject(strA002);
        this.alwaysOnRelay = interfaceC56183RxX;
        this.connection = new AlwaysOnRelayRouting(callCoordinationBroadcaster, interfaceC56183RxX);
        this.primaryListener = new DataListener() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.WarpEngineConsensusPrimaryWithConnectionImpl$primaryListener$1
            @Override // com.meta.wearable.comms.calling.hera.engine.consensus.DataListener
            public void onData(byte[] bArr) {
                C24750yX.A0G(bArr, 0);
                IRemoteRtcEndpoint iRemoteRtcEndpoint2 = this.this$0.connection;
                int iOrdinal = HeraCallingCoordinationType.CALL_ENGINE.ordinal();
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                byteBufferAllocateDirect.put(bArr);
                byteBufferAllocateDirect.flip();
                iRemoteRtcEndpoint2.sendCoordinationUpdate(0, iOrdinal, byteBufferAllocateDirect);
            }
        };
    }

    public static final /* synthetic */ void access$onCallCoordination(WarpEngineConsensusPrimaryWithConnectionImpl warpEngineConsensusPrimaryWithConnectionImpl, int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        byteBuffer.flip();
        super.provideAction(bArr);
    }

    private final void onCallCoordination(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        byteBuffer.flip();
        super.provideAction(bArr);
    }

    public IRemoteRtcEndpoint getConnection() {
        return this.connection;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    @Override // p000X.AbstractC51225Onc, p000X.InterfaceC44568Kyo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object load(InterfaceC09350Kg interfaceC09350Kg) {
        C03121 c03121;
        WarpEngineConsensusPrimaryWithConnectionImpl warpEngineConsensusPrimaryWithConnectionImpl;
        if (interfaceC09350Kg instanceof C03121) {
            c03121 = (C03121) interfaceC09350Kg;
            int i = c03121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03121.label = i - Integer.MIN_VALUE;
            } else {
                c03121 = new C03121(interfaceC09350Kg);
            }
        }
        Object obj = c03121.result;
        int i2 = c03121.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c03121.L$0 = this;
            c03121.label = 1;
            super.load(c03121);
            warpEngineConsensusPrimaryWithConnectionImpl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            warpEngineConsensusPrimaryWithConnectionImpl = (WarpEngineConsensusPrimaryWithConnectionImpl) c03121.L$0;
            C0AX.A01(obj);
        }
        super.setUpdateListener(warpEngineConsensusPrimaryWithConnectionImpl.primaryListener);
        warpEngineConsensusPrimaryWithConnectionImpl.connection.setOnCoordinationCallback(warpEngineConsensusPrimaryWithConnectionImpl.new C03132());
        return C0Es.A00;
    }
}
