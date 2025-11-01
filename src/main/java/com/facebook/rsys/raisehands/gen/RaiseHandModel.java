package com.facebook.rsys.raisehands.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class RaiseHandModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(69);
    public static long sMcfTypeId;
    public final boolean isEnabled;
    public final boolean isRaised;
    public final int lowerHandReminderState;
    public final ArrayList operationalRaisedHandsQueue;
    public final ArrayList pendingActions;
    public final ArrayList raisedHandsQueue;

    public RaiseHandModel(boolean z, boolean z2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i) {
        Object objValueOf = Boolean.valueOf(z);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z2)) == null) {
            C1RM.A00(objValueOf);
        } else if (arrayList == null) {
            C1RM.A00(arrayList);
        } else if (arrayList2 == null) {
            C1RM.A00(arrayList2);
        } else if (arrayList3 != null) {
            objValueOf = Integer.valueOf(i);
            if (objValueOf != null) {
                this.isEnabled = z;
                this.isRaised = z2;
                this.raisedHandsQueue = arrayList;
                this.operationalRaisedHandsQueue = arrayList2;
                this.pendingActions = arrayList3;
                this.lowerHandReminderState = i;
                return;
            }
            C1RM.A00(objValueOf);
        } else {
            C1RM.A00(arrayList3);
        }
        throw C0RU.createAndThrow();
    }

    public static native RaiseHandModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RaiseHandModel) {
                RaiseHandModel raiseHandModel = (RaiseHandModel) obj;
                if (this.isEnabled != raiseHandModel.isEnabled || this.isRaised != raiseHandModel.isRaised || !this.raisedHandsQueue.equals(raiseHandModel.raisedHandsQueue) || !this.operationalRaisedHandsQueue.equals(raiseHandModel.operationalRaisedHandsQueue) || !this.pendingActions.equals(raiseHandModel.pendingActions) || this.lowerHandReminderState != raiseHandModel.lowerHandReminderState) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.pendingActions, AnonymousClass002.A03(this.operationalRaisedHandsQueue, AnonymousClass002.A03(this.raisedHandsQueue, (((527 + (this.isEnabled ? 1 : 0)) * 31) + (this.isRaised ? 1 : 0)) * 31))) + this.lowerHandReminderState;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RaiseHandModel{isEnabled=");
        sbA0k.append(this.isEnabled);
        sbA0k.append(",isRaised=");
        sbA0k.append(this.isRaised);
        sbA0k.append(",raisedHandsQueue=");
        sbA0k.append(this.raisedHandsQueue);
        sbA0k.append(",operationalRaisedHandsQueue=");
        sbA0k.append(this.operationalRaisedHandsQueue);
        sbA0k.append(",pendingActions=");
        sbA0k.append(this.pendingActions);
        sbA0k.append(",lowerHandReminderState=");
        sbA0k.append(this.lowerHandReminderState);
        return C18O.A0n(sbA0k);
    }
}
