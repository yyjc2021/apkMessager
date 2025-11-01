package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSink;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSource;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink;
import kotlin.jvm.functions.Function0;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.EnumC52197Pff;
import p000X.InterfaceC55549RkI;
import p000X.InterfaceC55551RkK;
import p000X.InterfaceC55552RkL;
import p000X.InterfaceC55829RqR;
import p000X.InterfaceC55830RqS;
import p000X.InterfaceC55921RsP;
import p000X.InterfaceC56182RxN;
import p000X.QWF;

/* loaded from: classes10.dex */
public final class NativeMediaFactory implements InterfaceC55829RqR {
    @Override // p000X.InterfaceC55829RqR
    public InterfaceC55830RqS createMediaReceiver(int i, InterfaceC55551RkK interfaceC55551RkK, InterfaceC55549RkI interfaceC55549RkI, Integer num, Function0 function0, boolean z, boolean z2) {
        InterfaceC55830RqS nativeVideoReceiver;
        boolean z3 = interfaceC55551RkK instanceof ISurfaceVideoSink;
        if (z3 || (interfaceC55549RkI instanceof InterfaceC56182RxN)) {
            nativeVideoReceiver = new NativeVideoReceiver(i, z3 ? (ISurfaceVideoSink) interfaceC55551RkK : null, interfaceC55549RkI instanceof InterfaceC56182RxN ? (InterfaceC56182RxN) interfaceC55549RkI : null, num != null ? num.intValue() : -1, C18O.A1W(QWF.A01.A00, EnumC52197Pff.A03), z, z2, function0);
        } else {
            if (!(interfaceC55551RkK instanceof IRawAudioSink)) {
                throw AnonymousClass001.A0p();
            }
            nativeVideoReceiver = new NativeAudioReceiver(i, (IRawAudioSink) interfaceC55551RkK);
        }
        return nativeVideoReceiver;
    }

    @Override // p000X.InterfaceC55829RqR
    public InterfaceC55921RsP createMediaSender(int i, InterfaceC55552RkL interfaceC55552RkL) {
        InterfaceC55921RsP nativeAudioSender;
        C24750yX.A0G(interfaceC55552RkL, 1);
        if (interfaceC55552RkL instanceof IRawVideoSource) {
            nativeAudioSender = new NativeVideoSender(i, (IRawVideoSource) interfaceC55552RkL);
        } else {
            if (!(interfaceC55552RkL instanceof IRawAudioSource)) {
                throw AnonymousClass001.A0p();
            }
            nativeAudioSender = new NativeAudioSender(i, (IRawAudioSource) interfaceC55552RkL);
        }
        return nativeAudioSender;
    }
}
