package com.facebook.rsys.log.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class LogModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(52);
    public static long sMcfTypeId;
    public final String callTrigger;
    public final boolean isConnectedEnd;
    public final Long peerId;
    public final String sharedCallId;
    public final Long startingBatteryLevel;
    public final boolean uploadConsoleLogAtEnd;
    public final boolean wasDeviceCharged;

    public LogModel(String str, Long l, String str2, Long l2, boolean z, boolean z2, boolean z3) {
        if (str2 != null) {
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null && (boolValueOf = Boolean.valueOf(z2)) != null && (boolValueOf = Boolean.valueOf(z3)) != null) {
                this.sharedCallId = str;
                this.peerId = l;
                this.callTrigger = str2;
                this.startingBatteryLevel = l2;
                this.wasDeviceCharged = z;
                this.isConnectedEnd = z2;
                this.uploadConsoleLogAtEnd = z3;
                return;
            }
            C1RM.A00(boolValueOf);
        } else {
            C1RM.A00(str2);
        }
        throw C0RU.createAndThrow();
    }

    public static native LogModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LogModel) {
                LogModel logModel = (LogModel) obj;
                String str = this.sharedCallId;
                String str2 = logModel.sharedCallId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    Long l = this.peerId;
                    Long l2 = logModel.peerId;
                    if (l == null) {
                        if (l2 != null) {
                            return false;
                        }
                    } else if (l.equals(l2)) {
                    }
                    if (this.callTrigger.equals(logModel.callTrigger)) {
                        Long l3 = this.startingBatteryLevel;
                        Long l4 = logModel.startingBatteryLevel;
                        if (l3 == null) {
                            if (l4 != null) {
                                return false;
                            }
                        } else if (l3.equals(l4)) {
                        }
                        if (this.wasDeviceCharged != logModel.wasDeviceCharged || this.isConnectedEnd != logModel.isConnectedEnd || this.uploadConsoleLogAtEnd != logModel.uploadConsoleLogAtEnd) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass001.A04(this.callTrigger, (((527 + C18P.A05(this.sharedCallId)) * 31) + AnonymousClass001.A00(this.peerId)) * 31) + AbstractC93734aB.A02(this.startingBatteryLevel)) * 31) + (this.wasDeviceCharged ? 1 : 0)) * 31) + (this.isConnectedEnd ? 1 : 0)) * 31) + (this.uploadConsoleLogAtEnd ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LogModel{sharedCallId=");
        sbA0k.append(this.sharedCallId);
        sbA0k.append(",peerId=");
        sbA0k.append(this.peerId);
        sbA0k.append(",callTrigger=");
        sbA0k.append(this.callTrigger);
        sbA0k.append(",startingBatteryLevel=");
        sbA0k.append(this.startingBatteryLevel);
        sbA0k.append(",wasDeviceCharged=");
        sbA0k.append(this.wasDeviceCharged);
        sbA0k.append(",isConnectedEnd=");
        sbA0k.append(this.isConnectedEnd);
        sbA0k.append(",uploadConsoleLogAtEnd=");
        return AbstractC165647oU.A0c(sbA0k, this.uploadConsoleLogAtEnd);
    }
}
