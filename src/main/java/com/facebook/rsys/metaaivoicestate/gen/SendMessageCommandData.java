package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class SendMessageCommandData {
    public static InterfaceC881448s CONVERTER = S1J.A00(70);
    public static long sMcfTypeId;
    public final String message;
    public final String receiverName;
    public final Boolean userConfirmationGranted;

    public SendMessageCommandData(String str, String str2, Boolean bool) {
        this.receiverName = str;
        this.message = str2;
        this.userConfirmationGranted = bool;
    }

    public static native SendMessageCommandData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SendMessageCommandData) {
                SendMessageCommandData sendMessageCommandData = (SendMessageCommandData) obj;
                String str = this.receiverName;
                String str2 = sendMessageCommandData.receiverName;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.message;
                    String str4 = sendMessageCommandData.message;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    Boolean bool = this.userConfirmationGranted;
                    Boolean bool2 = sendMessageCommandData.userConfirmationGranted;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A05(this.receiverName)) * 31) + C18P.A05(this.message)) * 31) + AbstractC93734aB.A02(this.userConfirmationGranted);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SendMessageCommandData{receiverName=");
        sbA0k.append(this.receiverName);
        sbA0k.append(",message=");
        sbA0k.append(this.message);
        sbA0k.append(",userConfirmationGranted=");
        return AbstractC165637oT.A0v(this.userConfirmationGranted, sbA0k);
    }
}
