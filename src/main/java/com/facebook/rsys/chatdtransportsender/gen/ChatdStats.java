package com.facebook.rsys.chatdtransportsender.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class ChatdStats {
    public static InterfaceC881448s CONVERTER = new C187028r1(31);
    public static long sMcfTypeId;
    public final long catExpiryS;
    public final long connectionId;
    public final String connectionState;
    public final String disconnectFlags;
    public final long lastConnectedTimeMs;
    public final int networkType;

    public ChatdStats(String str, int i, long j, long j2, long j3, String str2) {
        if (str != null) {
            Object objValueOf = Integer.valueOf(i);
            if (objValueOf == null || (objValueOf = Long.valueOf(j)) == null || (objValueOf = Long.valueOf(j2)) == null || (objValueOf = Long.valueOf(j3)) == null) {
                C1RM.A00(objValueOf);
            } else {
                if (str2 != null) {
                    this.connectionState = str;
                    this.networkType = i;
                    this.connectionId = j;
                    this.lastConnectedTimeMs = j2;
                    this.catExpiryS = j3;
                    this.disconnectFlags = str2;
                    return;
                }
                C1RM.A00(str2);
            }
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public static native ChatdStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatdStats) {
                ChatdStats chatdStats = (ChatdStats) obj;
                if (!this.connectionState.equals(chatdStats.connectionState) || this.networkType != chatdStats.networkType || this.connectionId != chatdStats.connectionId || this.lastConnectedTimeMs != chatdStats.lastConnectedTimeMs || this.catExpiryS != chatdStats.catExpiryS || !this.disconnectFlags.equals(chatdStats.disconnectFlags)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.disconnectFlags, AnonymousClass002.A01(this.catExpiryS, AnonymousClass002.A01(this.lastConnectedTimeMs, AnonymousClass002.A01(this.connectionId, (AnonymousClass001.A04(this.connectionState, 527) + this.networkType) * 31))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChatdStats{connectionState=");
        sbA0k.append(this.connectionState);
        sbA0k.append(",networkType=");
        sbA0k.append(this.networkType);
        sbA0k.append(",connectionId=");
        sbA0k.append(this.connectionId);
        sbA0k.append(",lastConnectedTimeMs=");
        sbA0k.append(this.lastConnectedTimeMs);
        sbA0k.append(",catExpiryS=");
        sbA0k.append(this.catExpiryS);
        sbA0k.append(",disconnectFlags=");
        return AbstractC165647oU.A0b(this.disconnectFlags, sbA0k);
    }
}
