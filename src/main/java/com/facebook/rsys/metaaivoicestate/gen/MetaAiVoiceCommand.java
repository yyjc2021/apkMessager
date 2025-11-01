package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class MetaAiVoiceCommand {
    public static InterfaceC881448s CONVERTER = S1J.A00(66);
    public static long sMcfTypeId;
    public final CommandData commandData;
    public final String commandId;
    public final int commandType;
    public final String error;

    public MetaAiVoiceCommand(String str, int i, String str2, CommandData commandData) {
        AbstractC165627oS.A1Q(str, i);
        C1RM.A00(commandData);
        this.commandId = str;
        this.commandType = i;
        this.error = str2;
        this.commandData = commandData;
    }

    public static native MetaAiVoiceCommand createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiVoiceCommand) {
                MetaAiVoiceCommand metaAiVoiceCommand = (MetaAiVoiceCommand) obj;
                if (this.commandId.equals(metaAiVoiceCommand.commandId) && this.commandType == metaAiVoiceCommand.commandType) {
                    String str = this.error;
                    String str2 = metaAiVoiceCommand.error;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.commandData.equals(metaAiVoiceCommand.commandData)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.commandData, (((AnonymousClass001.A04(this.commandId, 527) + this.commandType) * 31) + C18P.A05(this.error)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiVoiceCommand{commandId=");
        sbA0k.append(this.commandId);
        sbA0k.append(",commandType=");
        sbA0k.append(this.commandType);
        sbA0k.append(",error=");
        sbA0k.append(this.error);
        sbA0k.append(",commandData=");
        return AbstractC165637oT.A0v(this.commandData, sbA0k);
    }
}
