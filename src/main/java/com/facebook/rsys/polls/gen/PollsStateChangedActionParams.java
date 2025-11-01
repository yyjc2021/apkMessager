package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.HashSet;
import java.util.Map;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;

/* loaded from: classes5.dex */
public class PollsStateChangedActionParams {
    public final PollsFeaturePermissionsModel permissions;
    public final Map polls;
    public final HashSet processedActionIds;

    public PollsStateChangedActionParams(Map map, PollsFeaturePermissionsModel pollsFeaturePermissionsModel, HashSet hashSet) {
        AbstractC165617oR.A1Y(map, pollsFeaturePermissionsModel, hashSet);
        this.polls = map;
        this.permissions = pollsFeaturePermissionsModel;
        this.processedActionIds = hashSet;
    }

    public static native PollsStateChangedActionParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollsStateChangedActionParams) {
                PollsStateChangedActionParams pollsStateChangedActionParams = (PollsStateChangedActionParams) obj;
                if (!this.polls.equals(pollsStateChangedActionParams.polls) || !this.permissions.equals(pollsStateChangedActionParams.permissions) || !this.processedActionIds.equals(pollsStateChangedActionParams.processedActionIds)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.processedActionIds, AnonymousClass002.A03(this.permissions, (527 + this.polls.hashCode()) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollsStateChangedActionParams{polls=");
        sbA0k.append(this.polls);
        sbA0k.append(",permissions=");
        sbA0k.append(this.permissions);
        sbA0k.append(",processedActionIds=");
        return AbstractC165637oT.A0v(this.processedActionIds, sbA0k);
    }
}
