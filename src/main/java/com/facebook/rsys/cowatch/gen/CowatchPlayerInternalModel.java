package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchPlayerInternalModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(8);
    public static long sMcfTypeId;
    public final long audioUpdateCursor;
    public final String cowatchSessionID;
    public final boolean forceToSyncLatestState;
    public final CowatchLoggingModel log;
    public final long mediaPositionMsPerceivedDelta;
    public final String mediaUniqueID;
    public final int mutationSource;
    public final Long startWatchTimestampInMs;
    public final String suggestedContext;
    public final int swipeDirection;
    public final String tabSelectedFromAmdPlayNow;
    public final Map watchedHistory;

    public CowatchPlayerInternalModel(String str, int i, long j, String str2, long j2, boolean z, CowatchLoggingModel cowatchLoggingModel, Long l, String str3, int i2, String str4, Map map) {
        C1RM.A00(Integer.valueOf(i));
        AbstractC165647oU.A0m(j, j2);
        AbstractC165627oS.A1Q(Boolean.valueOf(z), i2);
        this.cowatchSessionID = str;
        this.mutationSource = i;
        this.mediaPositionMsPerceivedDelta = j;
        this.mediaUniqueID = str2;
        this.audioUpdateCursor = j2;
        this.forceToSyncLatestState = z;
        this.log = cowatchLoggingModel;
        this.startWatchTimestampInMs = l;
        this.tabSelectedFromAmdPlayNow = str3;
        this.swipeDirection = i2;
        this.suggestedContext = str4;
        this.watchedHistory = map;
    }

    public static native CowatchPlayerInternalModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchPlayerInternalModel) {
                CowatchPlayerInternalModel cowatchPlayerInternalModel = (CowatchPlayerInternalModel) obj;
                String str = this.cowatchSessionID;
                String str2 = cowatchPlayerInternalModel.cowatchSessionID;
                if (str != null ? str.equals(str2) : str2 == null) {
                    if (this.mutationSource == cowatchPlayerInternalModel.mutationSource && this.mediaPositionMsPerceivedDelta == cowatchPlayerInternalModel.mediaPositionMsPerceivedDelta) {
                        String str3 = this.mediaUniqueID;
                        String str4 = cowatchPlayerInternalModel.mediaUniqueID;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        if (this.audioUpdateCursor == cowatchPlayerInternalModel.audioUpdateCursor && this.forceToSyncLatestState == cowatchPlayerInternalModel.forceToSyncLatestState) {
                            CowatchLoggingModel cowatchLoggingModel = this.log;
                            CowatchLoggingModel cowatchLoggingModel2 = cowatchPlayerInternalModel.log;
                            if (cowatchLoggingModel == null) {
                                if (cowatchLoggingModel2 != null) {
                                    return false;
                                }
                            } else if (cowatchLoggingModel.equals(cowatchLoggingModel2)) {
                            }
                            Long l = this.startWatchTimestampInMs;
                            Long l2 = cowatchPlayerInternalModel.startWatchTimestampInMs;
                            if (l == null) {
                                if (l2 != null) {
                                    return false;
                                }
                            } else if (l.equals(l2)) {
                            }
                            String str5 = this.tabSelectedFromAmdPlayNow;
                            String str6 = cowatchPlayerInternalModel.tabSelectedFromAmdPlayNow;
                            if (str5 == null) {
                                if (str6 != null) {
                                    return false;
                                }
                            } else if (str5.equals(str6)) {
                            }
                            if (this.swipeDirection == cowatchPlayerInternalModel.swipeDirection) {
                                String str7 = this.suggestedContext;
                                String str8 = cowatchPlayerInternalModel.suggestedContext;
                                if (str7 == null) {
                                    if (str8 != null) {
                                        return false;
                                    }
                                } else if (str7.equals(str8)) {
                                }
                                Map map = this.watchedHistory;
                                Map map2 = cowatchPlayerInternalModel.watchedHistory;
                                if (map == null) {
                                    if (map2 != null) {
                                        return false;
                                    }
                                } else if (map.equals(map2)) {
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
        int iA01 = (((((((((((AnonymousClass002.A01(this.audioUpdateCursor, (AnonymousClass002.A01(this.mediaPositionMsPerceivedDelta, (((527 + C18P.A05(this.cowatchSessionID)) * 31) + this.mutationSource) * 31) + C18P.A05(this.mediaUniqueID)) * 31) + (this.forceToSyncLatestState ? 1 : 0)) * 31) + AnonymousClass001.A00(this.log)) * 31) + AnonymousClass001.A00(this.startWatchTimestampInMs)) * 31) + C18P.A05(this.tabSelectedFromAmdPlayNow)) * 31) + this.swipeDirection) * 31) + C18P.A05(this.suggestedContext)) * 31;
        Map map = this.watchedHistory;
        return iA01 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchPlayerInternalModel{cowatchSessionID=");
        sbA0k.append(this.cowatchSessionID);
        sbA0k.append(",mutationSource=");
        sbA0k.append(this.mutationSource);
        sbA0k.append(",mediaPositionMsPerceivedDelta=");
        sbA0k.append(this.mediaPositionMsPerceivedDelta);
        sbA0k.append(",mediaUniqueID=");
        sbA0k.append(this.mediaUniqueID);
        sbA0k.append(",audioUpdateCursor=");
        sbA0k.append(this.audioUpdateCursor);
        sbA0k.append(",forceToSyncLatestState=");
        sbA0k.append(this.forceToSyncLatestState);
        sbA0k.append(",log=");
        sbA0k.append(this.log);
        sbA0k.append(",startWatchTimestampInMs=");
        sbA0k.append(this.startWatchTimestampInMs);
        sbA0k.append(",tabSelectedFromAmdPlayNow=");
        sbA0k.append(this.tabSelectedFromAmdPlayNow);
        sbA0k.append(",swipeDirection=");
        sbA0k.append(this.swipeDirection);
        sbA0k.append(",suggestedContext=");
        sbA0k.append(this.suggestedContext);
        sbA0k.append(",watchedHistory=");
        return AbstractC165637oT.A0v(this.watchedHistory, sbA0k);
    }
}
