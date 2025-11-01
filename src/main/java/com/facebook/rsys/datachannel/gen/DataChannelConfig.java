package com.facebook.rsys.datachannel.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Arrays;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class DataChannelConfig {
    public static InterfaceC881448s CONVERTER = new C187028r1(36);
    public static long sMcfTypeId;
    public final byte[] initialStateSyncData;
    public final boolean isE2ee;
    public final Long maxRetransmitTime;
    public final Long maxRetransmits;
    public final boolean ordered;
    public final int priority;
    public final boolean sendDataOnCallStart;
    public final int transportType;

    public DataChannelConfig(boolean z, Long l, Long l2, int i, byte[] bArr, boolean z2, boolean z3, int i2) {
        Object objValueOf = Boolean.valueOf(z);
        if (objValueOf == null || (objValueOf = Integer.valueOf(i)) == null || (objValueOf = Boolean.valueOf(z2)) == null || (objValueOf = Boolean.valueOf(z3)) == null || (objValueOf = Integer.valueOf(i2)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.ordered = z;
        this.maxRetransmitTime = l;
        this.maxRetransmits = l2;
        this.transportType = i;
        this.initialStateSyncData = bArr;
        this.sendDataOnCallStart = z2;
        this.isE2ee = z3;
        this.priority = i2;
    }

    public static native DataChannelConfig createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DataChannelConfig) {
                DataChannelConfig dataChannelConfig = (DataChannelConfig) obj;
                if (this.ordered == dataChannelConfig.ordered) {
                    Long l = this.maxRetransmitTime;
                    Long l2 = dataChannelConfig.maxRetransmitTime;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        Long l3 = this.maxRetransmits;
                        Long l4 = dataChannelConfig.maxRetransmits;
                        if (l3 == null) {
                            if (l4 != null) {
                                return false;
                            }
                        } else if (l3.equals(l4)) {
                        }
                        if (this.transportType == dataChannelConfig.transportType) {
                            byte[] bArr = this.initialStateSyncData;
                            byte[] bArr2 = dataChannelConfig.initialStateSyncData;
                            if (bArr == null) {
                                if (bArr2 != null) {
                                    return false;
                                }
                            } else if (Arrays.equals(bArr, bArr2)) {
                            }
                            if (this.sendDataOnCallStart != dataChannelConfig.sendDataOnCallStart || this.isE2ee != dataChannelConfig.isE2ee || this.priority != dataChannelConfig.priority) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((527 + (this.ordered ? 1 : 0)) * 31) + AnonymousClass001.A00(this.maxRetransmitTime)) * 31) + AnonymousClass001.A00(this.maxRetransmits)) * 31) + this.transportType) * 31) + AbstractC93734aB.A02(this.initialStateSyncData)) * 31) + (this.sendDataOnCallStart ? 1 : 0)) * 31) + (this.isE2ee ? 1 : 0)) * 31) + this.priority;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DataChannelConfig{ordered=");
        sbA0k.append(this.ordered);
        sbA0k.append(",maxRetransmitTime=");
        sbA0k.append(this.maxRetransmitTime);
        sbA0k.append(",maxRetransmits=");
        sbA0k.append(this.maxRetransmits);
        sbA0k.append(",transportType=");
        sbA0k.append(this.transportType);
        sbA0k.append(",initialStateSyncData=");
        sbA0k.append(this.initialStateSyncData);
        sbA0k.append(",sendDataOnCallStart=");
        sbA0k.append(this.sendDataOnCallStart);
        sbA0k.append(",isE2ee=");
        sbA0k.append(this.isE2ee);
        sbA0k.append(",priority=");
        sbA0k.append(this.priority);
        return C18O.A0n(sbA0k);
    }
}
