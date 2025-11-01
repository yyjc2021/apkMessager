package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class PollOptionPermissionsModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(83);
    public static long sMcfTypeId;
    public final boolean canRemoveVote;
    public final boolean canVote;

    public PollOptionPermissionsModel(boolean z, boolean z2) {
        AbstractC165627oS.A1S(Boolean.valueOf(z), z2);
        this.canVote = z;
        this.canRemoveVote = z2;
    }

    public static native PollOptionPermissionsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollOptionPermissionsModel) {
                PollOptionPermissionsModel pollOptionPermissionsModel = (PollOptionPermissionsModel) obj;
                if (this.canVote != pollOptionPermissionsModel.canVote || this.canRemoveVote != pollOptionPermissionsModel.canRemoveVote) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + (this.canVote ? 1 : 0)) * 31) + (this.canRemoveVote ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollOptionPermissionsModel{canVote=");
        sbA0k.append(this.canVote);
        sbA0k.append(",canRemoveVote=");
        return AbstractC165647oU.A0c(sbA0k, this.canRemoveVote);
    }
}
