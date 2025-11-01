package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC56225RyY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchAdminMessageModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(14);
    public static long sMcfTypeId;
    public final String adminMessage;
    public final String adminMessageActorUserId;
    public final int localAdminMessageType;

    public CowatchAdminMessageModel(String str, int i, String str2) {
        AbstractC56225RyY.A15(i);
        this.adminMessage = str;
        this.localAdminMessageType = i;
        this.adminMessageActorUserId = str2;
    }

    public static native CowatchAdminMessageModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAdminMessageModel) {
                CowatchAdminMessageModel cowatchAdminMessageModel = (CowatchAdminMessageModel) obj;
                String str = this.adminMessage;
                String str2 = cowatchAdminMessageModel.adminMessage;
                if (str != null ? str.equals(str2) : str2 == null) {
                    if (this.localAdminMessageType == cowatchAdminMessageModel.localAdminMessageType) {
                        String str3 = this.adminMessageActorUserId;
                        String str4 = cowatchAdminMessageModel.adminMessageActorUserId;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A05(this.adminMessage)) * 31) + this.localAdminMessageType) * 31) + AbstractC93734aB.A04(this.adminMessageActorUserId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAdminMessageModel{adminMessage=");
        sbA0k.append(this.adminMessage);
        sbA0k.append(",localAdminMessageType=");
        sbA0k.append(this.localAdminMessageType);
        sbA0k.append(",adminMessageActorUserId=");
        return AbstractC165647oU.A0b(this.adminMessageActorUserId, sbA0k);
    }
}
