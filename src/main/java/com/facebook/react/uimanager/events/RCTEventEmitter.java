package com.facebook.react.uimanager.events;

import com.facebook.react.bridge.JavaScriptModule;
import kotlin.Deprecated;
import p000X.InterfaceC56170RxA;
import p000X.InterfaceC56171RxB;

@Deprecated(message = "Use [RCTModernEventEmitter] instead")
/* loaded from: classes10.dex */
public interface RCTEventEmitter extends JavaScriptModule {
    @Deprecated(message = "Use [RCTModernEventEmitter.receiveEvent] instead")
    void receiveEvent(int i, String str, InterfaceC56171RxB interfaceC56171RxB);

    @Deprecated(message = "Dispatch the TouchEvent using [EventDispatcher] instead")
    void receiveTouches(String str, InterfaceC56170RxA interfaceC56170RxA, InterfaceC56170RxA interfaceC56170RxA2);
}
