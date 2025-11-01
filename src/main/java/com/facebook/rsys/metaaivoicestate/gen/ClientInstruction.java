package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.DIA;
import p000X.InterfaceC881448s;

/* loaded from: classes6.dex */
public class ClientInstruction {
    public static InterfaceC881448s CONVERTER = new DIA(1);
    public static long sMcfTypeId;
    public final int instructionType;
    public final String requestId;
    public final String turnId;

    public ClientInstruction(String str, String str2, int i) {
        C1RM.A00(Integer.valueOf(i));
        this.turnId = str;
        this.requestId = str2;
        this.instructionType = i;
    }

    public static native ClientInstruction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClientInstruction) {
                ClientInstruction clientInstruction = (ClientInstruction) obj;
                String str = this.turnId;
                String str2 = clientInstruction.turnId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.requestId;
                    String str4 = clientInstruction.requestId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.instructionType == clientInstruction.instructionType) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A05(this.turnId)) * 31) + AbstractC93734aB.A04(this.requestId)) * 31) + this.instructionType;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClientInstruction{turnId=");
        sbA0k.append(this.turnId);
        sbA0k.append(",requestId=");
        sbA0k.append(this.requestId);
        sbA0k.append(",instructionType=");
        sbA0k.append(this.instructionType);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
