package com.facebook.rsys.grid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class GridModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(49);
    public static long sMcfTypeId;
    public final HashSet explicitlyPinnedPeerIds;
    public final String gridDominantSpeakerId;
    public final Map groups;
    public final String newParticipantsDefaultGridGroupId;
    public final ArrayList operationalRaisedHandsQueueUserIds;
    public final GridOrderingParameters orderingParameters;
    public final Map participantsToGroup;
    public final ArrayList peerIdsOrdered;
    public final ArrayList recencyQueue;

    public GridModel(ArrayList arrayList, HashSet hashSet, GridOrderingParameters gridOrderingParameters, ArrayList arrayList2, Map map, Map map2, String str, String str2, ArrayList arrayList3) {
        AbstractC165617oR.A1Y(arrayList, hashSet, gridOrderingParameters);
        AbstractC165617oR.A1Y(arrayList2, map, map2);
        C1RM.A00(arrayList3);
        this.peerIdsOrdered = arrayList;
        this.explicitlyPinnedPeerIds = hashSet;
        this.orderingParameters = gridOrderingParameters;
        this.recencyQueue = arrayList2;
        this.groups = map;
        this.participantsToGroup = map2;
        this.newParticipantsDefaultGridGroupId = str;
        this.gridDominantSpeakerId = str2;
        this.operationalRaisedHandsQueueUserIds = arrayList3;
    }

    public static native GridModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GridModel) {
                GridModel gridModel = (GridModel) obj;
                if (this.peerIdsOrdered.equals(gridModel.peerIdsOrdered) && this.explicitlyPinnedPeerIds.equals(gridModel.explicitlyPinnedPeerIds) && this.orderingParameters.equals(gridModel.orderingParameters) && this.recencyQueue.equals(gridModel.recencyQueue) && this.groups.equals(gridModel.groups) && this.participantsToGroup.equals(gridModel.participantsToGroup)) {
                    String str = this.newParticipantsDefaultGridGroupId;
                    String str2 = gridModel.newParticipantsDefaultGridGroupId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.gridDominantSpeakerId;
                        String str4 = gridModel.gridDominantSpeakerId;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        if (this.operationalRaisedHandsQueueUserIds.equals(gridModel.operationalRaisedHandsQueueUserIds)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.operationalRaisedHandsQueueUserIds, (((((((AnonymousClass002.A03(this.recencyQueue, AnonymousClass002.A03(this.orderingParameters, AnonymousClass002.A03(this.explicitlyPinnedPeerIds, AnonymousClass002.A03(this.peerIdsOrdered, 527)))) + this.groups.hashCode()) * 31) + this.participantsToGroup.hashCode()) * 31) + C18P.A05(this.newParticipantsDefaultGridGroupId)) * 31) + AbstractC93734aB.A04(this.gridDominantSpeakerId)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridModel{peerIdsOrdered=");
        sbA0k.append(this.peerIdsOrdered);
        sbA0k.append(",explicitlyPinnedPeerIds=");
        sbA0k.append(this.explicitlyPinnedPeerIds);
        sbA0k.append(",orderingParameters=");
        sbA0k.append(this.orderingParameters);
        sbA0k.append(",recencyQueue=");
        sbA0k.append(this.recencyQueue);
        sbA0k.append(",groups=");
        sbA0k.append(this.groups);
        sbA0k.append(",participantsToGroup=");
        sbA0k.append(this.participantsToGroup);
        sbA0k.append(",newParticipantsDefaultGridGroupId=");
        sbA0k.append(this.newParticipantsDefaultGridGroupId);
        sbA0k.append(",gridDominantSpeakerId=");
        sbA0k.append(this.gridDominantSpeakerId);
        sbA0k.append(",operationalRaisedHandsQueueUserIds=");
        return AbstractC165637oT.A0v(this.operationalRaisedHandsQueueUserIds, sbA0k);
    }
}
