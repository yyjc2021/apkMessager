package com.facebook.wearable.common.comms.hera.shared.logging;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22363AkO;
import p000X.AbstractC50866Og1;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.EnumC51196OmQ;

/* loaded from: classes10.dex */
public final class CallLogger {
    public static final Companion Companion = new Companion();
    public static final C0K4 instance$delegate = AnonymousClass016.A00(C0RG.A00, CallLogger$Companion$instance$2.INSTANCE);
    public HybridData mHybridData;

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    public static final void log(EnumC51196OmQ enumC51196OmQ) {
        Companion.log(enumC51196OmQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void logEvent(int i, String str, int i2, String str2, String str3);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void logEvent_DEPRECATED(int i, String str, String str2);

    public static final void syncDeviceImmutableInfo() {
        Companion.syncDeviceImmutableInfo();
    }

    public static final void syncDeviceInfo() {
        Companion.syncDeviceInfo();
    }

    public static final void syncDeviceMutableInfo() {
        Companion.syncDeviceMutableInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void syncImmutableDeviceInfo(ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void syncMutableDeviceInfo(ByteBuffer byteBuffer);

    public final void init() {
        HeraNativeLoader.load();
        this.mHybridData = initHybrid();
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private final CallLogger getInstance() {
            return AbstractC50866Og1.A0Y();
        }

        public final void log(EnumC51196OmQ enumC51196OmQ) {
            C24750yX.A0G(enumC51196OmQ, 0);
            AbstractC50866Og1.A0Y().logEvent_DEPRECATED(enumC51196OmQ.getNumber(), "", "");
        }

        public final void syncDeviceImmutableInfo() {
            CallLogger callLoggerA0Y = AbstractC50866Og1.A0Y();
            byte[] byteArray = ImmutableDeviceInfo.INSTANCE.getMessage().toByteArray();
            C24750yX.A0G(byteArray, 0);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteArray.length);
            byteBufferAllocateDirect.put(byteArray);
            byteBufferAllocateDirect.flip();
            callLoggerA0Y.syncImmutableDeviceInfo(byteBufferAllocateDirect);
        }

        public final void syncDeviceInfo() {
            syncDeviceMutableInfo();
            syncDeviceImmutableInfo();
        }

        public final void syncDeviceMutableInfo() {
            CallLogger callLoggerA0Y = AbstractC50866Og1.A0Y();
            byte[] byteArray = MutableDeviceInfo.INSTANCE.getMessage().toByteArray();
            C24750yX.A0G(byteArray, 0);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteArray.length);
            byteBufferAllocateDirect.put(byteArray);
            byteBufferAllocateDirect.flip();
            callLoggerA0Y.syncMutableDeviceInfo(byteBufferAllocateDirect);
        }

        public Companion() {
        }

        public final void log(int i, String str, EnumC51196OmQ enumC51196OmQ) {
            C18P.A1I(str, enumC51196OmQ);
            AbstractC50866Og1.A0Y().logEvent(i, str, enumC51196OmQ.getNumber(), "", "");
        }

        public final void log(EnumC51196OmQ enumC51196OmQ, String str) {
            C24750yX.A0I(enumC51196OmQ, str);
            AbstractC50866Og1.A0Y().logEvent_DEPRECATED(enumC51196OmQ.getNumber(), str, "");
        }

        public final void log(int i, String str, EnumC51196OmQ enumC51196OmQ, String str2) {
            C18Q.A0W(str, enumC51196OmQ, str2);
            AbstractC50866Og1.A0Y().logEvent(i, str, enumC51196OmQ.getNumber(), str2, "");
        }

        public final void log(int i, String str, EnumC51196OmQ enumC51196OmQ, String str2, String str3) {
            AbstractC22363AkO.A1U(str, enumC51196OmQ, str2, str3);
            AbstractC50866Og1.A0Y().logEvent(i, str, enumC51196OmQ.getNumber(), str2, str3);
        }

        public final void log(EnumC51196OmQ enumC51196OmQ, String str, String str2) {
            AbstractC93764aE.A13(enumC51196OmQ, str, str2);
            AbstractC50866Og1.A0Y().logEvent_DEPRECATED(enumC51196OmQ.getNumber(), str, str2);
        }
    }

    public static final void log(int i, String str, EnumC51196OmQ enumC51196OmQ) {
        Companion.log(i, str, enumC51196OmQ);
    }

    public static final void log(EnumC51196OmQ enumC51196OmQ, String str) {
        Companion.log(enumC51196OmQ, str);
    }

    public static final void log(int i, String str, EnumC51196OmQ enumC51196OmQ, String str2) {
        Companion.log(i, str, enumC51196OmQ, str2);
    }

    public static final void log(int i, String str, EnumC51196OmQ enumC51196OmQ, String str2, String str3) {
        Companion.log(i, str, enumC51196OmQ, str2, str3);
    }

    public static final void log(EnumC51196OmQ enumC51196OmQ, String str, String str2) {
        Companion.log(enumC51196OmQ, str, str2);
    }
}
