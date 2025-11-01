package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import p000X.AbstractC165597oP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class MetricIdentifiers {
    public static InterfaceC881448s CONVERTER = new InterfaceC881448s() { // from class: X.5vo
        @Override // p000X.InterfaceC881448s
        public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
            AbstractC118495hp.A00();
            return MetricIdentifiers.createFromMcfType(mcfReference);
        }

        @Override // p000X.InterfaceC881448s
        public Class B0o() {
            return MetricIdentifiers.class;
        }

        @Override // p000X.InterfaceC881448s
        public long BLZ() {
            AbstractC118495hp.A00();
            long j = MetricIdentifiers.sMcfTypeId;
            if (j != 0) {
                return j;
            }
            long jNativeGetMcfTypeId = MetricIdentifiers.nativeGetMcfTypeId();
            MetricIdentifiers.sMcfTypeId = jNativeGetMcfTypeId;
            return jNativeGetMcfTypeId;
        }
    };
    public static long sMcfTypeId;
    public final Long flowId;
    public final String localCallId;
    public final String messageType;
    public final String sharedCallId;
    public final String transactionId;

    public MetricIdentifiers(Long l, String str, String str2, String str3, String str4) {
        this.flowId = l;
        this.transactionId = str;
        this.sharedCallId = str2;
        this.localCallId = str3;
        this.messageType = str4;
    }

    public static native MetricIdentifiers createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetricIdentifiers) {
                MetricIdentifiers metricIdentifiers = (MetricIdentifiers) obj;
                Long l = this.flowId;
                Long l2 = metricIdentifiers.flowId;
                if (l != null ? l.equals(l2) : l2 == null) {
                    String str = this.transactionId;
                    String str2 = metricIdentifiers.transactionId;
                    if (str == null) {
                        if (str2 != null) {
                            return false;
                        }
                    } else if (str.equals(str2)) {
                    }
                    String str3 = this.sharedCallId;
                    String str4 = metricIdentifiers.sharedCallId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    String str5 = this.localCallId;
                    String str6 = metricIdentifiers.localCallId;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    String str7 = this.messageType;
                    String str8 = metricIdentifiers.messageType;
                    if (str7 == null) {
                        if (str8 != null) {
                            return false;
                        }
                    } else if (str7.equals(str8)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((527 + AnonymousClass001.A00(this.flowId)) * 31) + C18P.A05(this.transactionId)) * 31) + C18P.A05(this.sharedCallId)) * 31) + C18P.A05(this.localCallId)) * 31) + AbstractC93734aB.A04(this.messageType);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetricIdentifiers{flowId=");
        sbA0k.append(this.flowId);
        sbA0k.append(",transactionId=");
        sbA0k.append(this.transactionId);
        sbA0k.append(C18M.A00(121));
        sbA0k.append(this.sharedCallId);
        sbA0k.append(C18M.A00(657));
        sbA0k.append(this.localCallId);
        sbA0k.append(AbstractC165597oP.A00(262));
        sbA0k.append(this.messageType);
        return C18O.A0n(sbA0k);
    }
}
