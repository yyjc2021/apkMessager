package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;

/* loaded from: classes11.dex */
public class VoiceCommandExecutionResult {
    public final String commandId;
    public final int commandType;

    public VoiceCommandExecutionResult(String str, int i) {
        AbstractC165627oS.A1Q(str, i);
        this.commandId = str;
        this.commandType = i;
    }

    public static native VoiceCommandExecutionResult createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VoiceCommandExecutionResult) {
                VoiceCommandExecutionResult voiceCommandExecutionResult = (VoiceCommandExecutionResult) obj;
                if (!this.commandId.equals(voiceCommandExecutionResult.commandId) || this.commandType != voiceCommandExecutionResult.commandType) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.commandId, 527) + this.commandType;
    }

    public String toString() {
        return AbstractC10760Rg.A0J(this.commandType, "VoiceCommandExecutionResult{commandId=", this.commandId, ",commandType=", "}");
    }
}
