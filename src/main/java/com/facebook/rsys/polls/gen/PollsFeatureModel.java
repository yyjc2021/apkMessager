package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import java.util.Map;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18N;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class PollsFeatureModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(66);
    public static long sMcfTypeId;
    public final ArrayList pendingActionsQueue;
    public final PollsFeaturePermissionsModel permissions;
    public final Map polls;

    public PollsFeatureModel(Map map, PollsFeaturePermissionsModel pollsFeaturePermissionsModel, ArrayList arrayList) {
        AbstractC165617oR.A1Y(map, pollsFeaturePermissionsModel, arrayList);
        this.polls = map;
        this.permissions = pollsFeaturePermissionsModel;
        this.pendingActionsQueue = arrayList;
    }

    public static native PollsFeatureModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollsFeatureModel) {
                PollsFeatureModel pollsFeatureModel = (PollsFeatureModel) obj;
                if (!this.polls.equals(pollsFeatureModel.polls) || !this.permissions.equals(pollsFeatureModel.permissions) || !this.pendingActionsQueue.equals(pollsFeatureModel.pendingActionsQueue)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.pendingActionsQueue, AnonymousClass002.A03(this.permissions, (527 + this.polls.hashCode()) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollsFeatureModel{polls=");
        sbA0k.append(this.polls);
        sbA0k.append(",permissions=");
        sbA0k.append(this.permissions);
        sbA0k.append(",pendingActionsQueue=");
        return AbstractC165637oT.A0v(this.pendingActionsQueue, sbA0k);
    }
}
