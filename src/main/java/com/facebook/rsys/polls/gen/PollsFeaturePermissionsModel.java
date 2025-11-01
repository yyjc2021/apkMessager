package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class PollsFeaturePermissionsModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(84);
    public static long sMcfTypeId;
    public final boolean canCreatePoll;
    public final boolean isCreationEnabled;

    public PollsFeaturePermissionsModel(boolean z, boolean z2) {
        AbstractC165627oS.A1S(Boolean.valueOf(z), z2);
        this.isCreationEnabled = z;
        this.canCreatePoll = z2;
    }

    public static native PollsFeaturePermissionsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollsFeaturePermissionsModel) {
                PollsFeaturePermissionsModel pollsFeaturePermissionsModel = (PollsFeaturePermissionsModel) obj;
                if (this.isCreationEnabled != pollsFeaturePermissionsModel.isCreationEnabled || this.canCreatePoll != pollsFeaturePermissionsModel.canCreatePoll) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + (this.isCreationEnabled ? 1 : 0)) * 31) + (this.canCreatePoll ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollsFeaturePermissionsModel{isCreationEnabled=");
        sbA0k.append(this.isCreationEnabled);
        sbA0k.append(",canCreatePoll=");
        return AbstractC165647oU.A0c(sbA0k, this.canCreatePoll);
    }
}
