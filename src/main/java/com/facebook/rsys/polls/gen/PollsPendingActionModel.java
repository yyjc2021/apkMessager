package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class PollsPendingActionModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(28);
    public static long sMcfTypeId;
    public final String actionId;
    public final int actionType;
    public final PollsCreateActionParams createActionParams;
    public final PollsRemoveActionParams removeActionParams;
    public final PollsRemoveVoteActionParams removeVoteActionParams;
    public final PollsVoteActionParams voteActionParams;

    public PollsPendingActionModel(String str, int i, PollsCreateActionParams pollsCreateActionParams, PollsRemoveActionParams pollsRemoveActionParams, PollsVoteActionParams pollsVoteActionParams, PollsRemoveVoteActionParams pollsRemoveVoteActionParams) {
        AbstractC165627oS.A1Q(str, i);
        this.actionId = str;
        this.actionType = i;
        this.createActionParams = pollsCreateActionParams;
        this.removeActionParams = pollsRemoveActionParams;
        this.voteActionParams = pollsVoteActionParams;
        this.removeVoteActionParams = pollsRemoveVoteActionParams;
    }

    public static native PollsPendingActionModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollsPendingActionModel) {
                PollsPendingActionModel pollsPendingActionModel = (PollsPendingActionModel) obj;
                if (this.actionId.equals(pollsPendingActionModel.actionId) && this.actionType == pollsPendingActionModel.actionType) {
                    PollsCreateActionParams pollsCreateActionParams = this.createActionParams;
                    PollsCreateActionParams pollsCreateActionParams2 = pollsPendingActionModel.createActionParams;
                    if (pollsCreateActionParams != null ? pollsCreateActionParams.equals(pollsCreateActionParams2) : pollsCreateActionParams2 == null) {
                        PollsRemoveActionParams pollsRemoveActionParams = this.removeActionParams;
                        PollsRemoveActionParams pollsRemoveActionParams2 = pollsPendingActionModel.removeActionParams;
                        if (pollsRemoveActionParams == null) {
                            if (pollsRemoveActionParams2 != null) {
                                return false;
                            }
                        } else if (pollsRemoveActionParams.equals(pollsRemoveActionParams2)) {
                        }
                        PollsVoteActionParams pollsVoteActionParams = this.voteActionParams;
                        PollsVoteActionParams pollsVoteActionParams2 = pollsPendingActionModel.voteActionParams;
                        if (pollsVoteActionParams == null) {
                            if (pollsVoteActionParams2 != null) {
                                return false;
                            }
                        } else if (pollsVoteActionParams.equals(pollsVoteActionParams2)) {
                        }
                        PollsRemoveVoteActionParams pollsRemoveVoteActionParams = this.removeVoteActionParams;
                        PollsRemoveVoteActionParams pollsRemoveVoteActionParams2 = pollsPendingActionModel.removeVoteActionParams;
                        if (pollsRemoveVoteActionParams == null) {
                            if (pollsRemoveVoteActionParams2 != null) {
                                return false;
                            }
                        } else if (pollsRemoveVoteActionParams.equals(pollsRemoveVoteActionParams2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AnonymousClass001.A04(this.actionId, 527) + this.actionType) * 31) + AnonymousClass001.A00(this.createActionParams)) * 31) + AnonymousClass001.A00(this.removeActionParams)) * 31) + AnonymousClass001.A00(this.voteActionParams)) * 31) + AbstractC93734aB.A02(this.removeVoteActionParams);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollsPendingActionModel{actionId=");
        sbA0k.append(this.actionId);
        sbA0k.append(",actionType=");
        sbA0k.append(this.actionType);
        sbA0k.append(",createActionParams=");
        sbA0k.append(this.createActionParams);
        sbA0k.append(",removeActionParams=");
        sbA0k.append(this.removeActionParams);
        sbA0k.append(",voteActionParams=");
        sbA0k.append(this.voteActionParams);
        sbA0k.append(",removeVoteActionParams=");
        return AbstractC165637oT.A0v(this.removeVoteActionParams, sbA0k);
    }
}
