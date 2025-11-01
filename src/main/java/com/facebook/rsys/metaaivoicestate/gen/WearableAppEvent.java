package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class WearableAppEvent {
    public static InterfaceC881448s CONVERTER = S1J.A00(75);
    public static long sMcfTypeId;
    public final String appName;
    public final String device;
    public final String event;

    public WearableAppEvent(String str, String str2, String str3) {
        AbstractC165617oR.A1Y(str, str2, str3);
        this.device = str;
        this.appName = str2;
        this.event = str3;
    }

    public static native WearableAppEvent createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WearableAppEvent) {
                WearableAppEvent wearableAppEvent = (WearableAppEvent) obj;
                if (!this.device.equals(wearableAppEvent.device) || !this.appName.equals(wearableAppEvent.appName) || !this.event.equals(wearableAppEvent.event)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.event, AnonymousClass001.A04(this.appName, AnonymousClass001.A04(this.device, 527)));
    }

    public String toString() {
        return AbstractC10760Rg.A15("WearableAppEvent{device=", this.device, ",appName=", this.appName, ",event=", this.event, "}");
    }
}
