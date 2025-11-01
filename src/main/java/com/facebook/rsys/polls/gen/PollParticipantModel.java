package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C187028r1;
import p000X.C18P;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class PollParticipantModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(65);
    public static long sMcfTypeId;
    public final String fbid;

    public PollParticipantModel(String str) {
        this.fbid = str;
    }

    public static native PollParticipantModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollParticipantModel) {
                String str = this.fbid;
                String str2 = ((PollParticipantModel) obj).fbid;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.fbid);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("PollParticipantModel{fbid=", this.fbid, "}");
    }
}
