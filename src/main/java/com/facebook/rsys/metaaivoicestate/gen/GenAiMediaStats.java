package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC56225RyY;
import p000X.C18O;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class GenAiMediaStats {
    public static InterfaceC881448s CONVERTER = S1J.A00(61);
    public static long sMcfTypeId;
    public final long serverToClientAudioCtpLatencyMs;

    public GenAiMediaStats(long j) {
        AbstractC56225RyY.A16(j);
        this.serverToClientAudioCtpLatencyMs = j;
    }

    public static native GenAiMediaStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof GenAiMediaStats) && this.serverToClientAudioCtpLatencyMs == ((GenAiMediaStats) obj).serverToClientAudioCtpLatencyMs);
    }

    public int hashCode() {
        return 527 + C18O.A00(this.serverToClientAudioCtpLatencyMs);
    }

    public String toString() {
        return AbstractC10760Rg.A0X("GenAiMediaStats{serverToClientAudioCtpLatencyMs=", this.serverToClientAudioCtpLatencyMs, "}");
    }
}
