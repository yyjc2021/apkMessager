package com.instagram.direct.modularsync.orchestrator;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.meta.foa.performancelogging.messagingready.FOAMessagingReadyLogger;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC41991JtM;
import p000X.AbstractC56275RzR;
import p000X.AnonymousClass001;
import p000X.C06E;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C43310Kcu;
import p000X.C46070LpX;
import p000X.C56714SSx;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60206UDl;
import p000X.OYv;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler$resnapshot$2", m489f = "MDCoreResnapshotHandler.kt", i = {}, m490l = {196}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class MDCoreResnapshotHandler$resnapshot$2 extends C0NU implements Function1 {
    public final /* synthetic */ C46070LpX $inboxSnapshot;
    public final /* synthetic */ FOAMessagingReadyLogger $mrLogger;
    public final /* synthetic */ Integer $requestId;
    public final /* synthetic */ Function1 $resnapshotResultCallback;
    public final /* synthetic */ InterfaceC60206UDl $ttoLogger;
    public int label;
    public final /* synthetic */ MDCoreResnapshotHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDCoreResnapshotHandler$resnapshot$2(C46070LpX c46070LpX, InterfaceC60206UDl interfaceC60206UDl, MDCoreResnapshotHandler mDCoreResnapshotHandler, FOAMessagingReadyLogger fOAMessagingReadyLogger, Integer num, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        super(1, interfaceC09350Kg);
        this.$requestId = num;
        this.$ttoLogger = interfaceC60206UDl;
        this.$mrLogger = fOAMessagingReadyLogger;
        this.this$0 = mDCoreResnapshotHandler;
        this.$inboxSnapshot = c46070LpX;
        this.$resnapshotResultCallback = function1;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        Integer num = this.$requestId;
        InterfaceC60206UDl interfaceC60206UDl = this.$ttoLogger;
        FOAMessagingReadyLogger fOAMessagingReadyLogger = this.$mrLogger;
        return new MDCoreResnapshotHandler$resnapshot$2(this.$inboxSnapshot, interfaceC60206UDl, this.this$0, fOAMessagingReadyLogger, num, interfaceC09350Kg, this.$resnapshotResultCallback);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((MDCoreResnapshotHandler$resnapshot$2) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C06E c06e = AbstractC41991JtM.A01;
            Integer num = this.$requestId;
            AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
            AbstractC41991JtM.A02(num, "resnapshot_clear_store", awakeTimeSinceBootClock.now());
            InterfaceC60206UDl interfaceC60206UDl = this.$ttoLogger;
            if (interfaceC60206UDl != null) {
                C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDl;
                AbstractC56275RzR.A04(c56714SSx.A0A, "resnapshot_clear_auth_store", c56714SSx);
            }
            FOAMessagingReadyLogger fOAMessagingReadyLogger = this.$mrLogger;
            if (fOAMessagingReadyLogger != null) {
                fOAMessagingReadyLogger.onReSnapshotClearAuthStoreSuccess();
            }
            InterfaceC60206UDl interfaceC60206UDl2 = this.$ttoLogger;
            if (interfaceC60206UDl2 != null) {
                C56714SSx c56714SSx2 = (C56714SSx) interfaceC60206UDl2;
                AbstractC56275RzR.A05(c56714SSx2.A0A, "snapshot_store_inbox", c56714SSx2);
            }
            FOAMessagingReadyLogger fOAMessagingReadyLogger2 = this.$mrLogger;
            if (fOAMessagingReadyLogger2 != null) {
                fOAMessagingReadyLogger2.onSnapshotStoreInboxStart();
            }
            AbstractC41991JtM.A03(this.$requestId, "resnapshot_store_data", awakeTimeSinceBootClock.now());
            MDCoreResnapshotHandler mDCoreResnapshotHandler = this.this$0;
            OYv oYv = mDCoreResnapshotHandler.A02;
            C46070LpX c46070LpX = this.$inboxSnapshot;
            C43310Kcu c43310Kcu = new C43310Kcu(this.$ttoLogger, mDCoreResnapshotHandler, this.$mrLogger, this.$requestId, null, this.$resnapshotResultCallback);
            this.label = 1;
            if (oYv.DDX(c46070LpX, this, c43310Kcu) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
