package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class SnapshotModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(34);
    public static long sMcfTypeId;
    public final String actorUserId;
    public final int captureEntryPoint;
    public final int captureExitPoint;
    public final ArrayList commands;
    public final String displayedSnapshotURI;
    public final int notificationType;
    public final String notificationUuid;
    public final SnapshotPendingSnapshot pendingSnapshot;
    public final int snapshotDeleteState;
    public final boolean snapshotPreviewIsExpanded;
    public final int snapshotSaveState;
    public final int snapshotSendState;
    public final int snapshotState;
    public final int snapshotViewState;

    public SnapshotModel(ArrayList arrayList, int i, String str, int i2, int i3, int i4, int i5, SnapshotPendingSnapshot snapshotPendingSnapshot, boolean z, String str2, String str3, int i6, int i7, int i8) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        AbstractC165627oS.A1Q(Integer.valueOf(i3), i4);
        C1RM.A00(Integer.valueOf(i5));
        AbstractC165627oS.A1Q(Boolean.valueOf(z), i6);
        AbstractC165627oS.A1Q(Integer.valueOf(i7), i8);
        this.commands = arrayList;
        this.snapshotViewState = i;
        this.displayedSnapshotURI = str;
        this.snapshotState = i2;
        this.snapshotSaveState = i3;
        this.snapshotSendState = i4;
        this.snapshotDeleteState = i5;
        this.pendingSnapshot = snapshotPendingSnapshot;
        this.snapshotPreviewIsExpanded = z;
        this.actorUserId = str2;
        this.notificationUuid = str3;
        this.notificationType = i6;
        this.captureEntryPoint = i7;
        this.captureExitPoint = i8;
    }

    public static native SnapshotModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SnapshotModel) {
                SnapshotModel snapshotModel = (SnapshotModel) obj;
                ArrayList arrayList = this.commands;
                ArrayList arrayList2 = snapshotModel.commands;
                if (arrayList != null ? arrayList.equals(arrayList2) : arrayList2 == null) {
                    if (this.snapshotViewState == snapshotModel.snapshotViewState) {
                        String str = this.displayedSnapshotURI;
                        String str2 = snapshotModel.displayedSnapshotURI;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        if (this.snapshotState == snapshotModel.snapshotState && this.snapshotSaveState == snapshotModel.snapshotSaveState && this.snapshotSendState == snapshotModel.snapshotSendState && this.snapshotDeleteState == snapshotModel.snapshotDeleteState) {
                            SnapshotPendingSnapshot snapshotPendingSnapshot = this.pendingSnapshot;
                            SnapshotPendingSnapshot snapshotPendingSnapshot2 = snapshotModel.pendingSnapshot;
                            if (snapshotPendingSnapshot == null) {
                                if (snapshotPendingSnapshot2 != null) {
                                    return false;
                                }
                            } else if (snapshotPendingSnapshot.equals(snapshotPendingSnapshot2)) {
                            }
                            if (this.snapshotPreviewIsExpanded == snapshotModel.snapshotPreviewIsExpanded) {
                                String str3 = this.actorUserId;
                                String str4 = snapshotModel.actorUserId;
                                if (str3 == null) {
                                    if (str4 != null) {
                                        return false;
                                    }
                                } else if (str3.equals(str4)) {
                                }
                                String str5 = this.notificationUuid;
                                String str6 = snapshotModel.notificationUuid;
                                if (str5 == null) {
                                    if (str6 != null) {
                                        return false;
                                    }
                                } else if (str5.equals(str6)) {
                                }
                                if (this.notificationType != snapshotModel.notificationType || this.captureEntryPoint != snapshotModel.captureEntryPoint || this.captureExitPoint != snapshotModel.captureExitPoint) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((527 + AnonymousClass001.A00(this.commands)) * 31) + this.snapshotViewState) * 31) + C18P.A05(this.displayedSnapshotURI)) * 31) + this.snapshotState) * 31) + this.snapshotSaveState) * 31) + this.snapshotSendState) * 31) + this.snapshotDeleteState) * 31) + AnonymousClass001.A00(this.pendingSnapshot)) * 31) + (this.snapshotPreviewIsExpanded ? 1 : 0)) * 31) + C18P.A05(this.actorUserId)) * 31) + AbstractC93734aB.A04(this.notificationUuid)) * 31) + this.notificationType) * 31) + this.captureEntryPoint) * 31) + this.captureExitPoint;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SnapshotModel{commands=");
        sbA0k.append(this.commands);
        sbA0k.append(",snapshotViewState=");
        sbA0k.append(this.snapshotViewState);
        sbA0k.append(",displayedSnapshotURI=");
        sbA0k.append(this.displayedSnapshotURI);
        sbA0k.append(",snapshotState=");
        sbA0k.append(this.snapshotState);
        sbA0k.append(",snapshotSaveState=");
        sbA0k.append(this.snapshotSaveState);
        sbA0k.append(",snapshotSendState=");
        sbA0k.append(this.snapshotSendState);
        sbA0k.append(",snapshotDeleteState=");
        sbA0k.append(this.snapshotDeleteState);
        sbA0k.append(",pendingSnapshot=");
        sbA0k.append(this.pendingSnapshot);
        sbA0k.append(",snapshotPreviewIsExpanded=");
        sbA0k.append(this.snapshotPreviewIsExpanded);
        sbA0k.append(",actorUserId=");
        sbA0k.append(this.actorUserId);
        sbA0k.append(",notificationUuid=");
        sbA0k.append(this.notificationUuid);
        sbA0k.append(AbstractC165597oP.A00(263));
        sbA0k.append(this.notificationType);
        sbA0k.append(",captureEntryPoint=");
        sbA0k.append(this.captureEntryPoint);
        sbA0k.append(",captureExitPoint=");
        sbA0k.append(this.captureExitPoint);
        return C18O.A0n(sbA0k);
    }
}
