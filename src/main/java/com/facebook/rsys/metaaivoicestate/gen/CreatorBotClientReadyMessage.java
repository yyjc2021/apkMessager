package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CreatorBotClientReadyMessage {
    public static InterfaceC881448s CONVERTER = S1J.A00(60);
    public static long sMcfTypeId;
    public final boolean ready;

    public CreatorBotClientReadyMessage(boolean z) {
        AbstractC165607oQ.A1W(z);
        this.ready = z;
    }

    public static native CreatorBotClientReadyMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CreatorBotClientReadyMessage) && this.ready == ((CreatorBotClientReadyMessage) obj).ready);
    }

    public int hashCode() {
        return 527 + (this.ready ? 1 : 0);
    }

    public String toString() {
        return AbstractC10760Rg.A19("CreatorBotClientReadyMessage{ready=", "}", this.ready);
    }
}
