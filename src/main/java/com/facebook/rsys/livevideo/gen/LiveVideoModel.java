package com.facebook.rsys.livevideo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class LiveVideoModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(17);
    public static long sMcfTypeId;
    public final ArrayList acceptedUsers;
    public final Long broadcastId;
    public final LiveVideoCancelCreatedNotStartedParameters cancelCreatedNotStartedParameters;
    public final LiveVideoCreationParameters creationParameters;
    public final LiveVideoEndParameters endParameters;
    public final Long errorCode;
    public final int liveStreamStatus;
    public final boolean livestreamStateSyncTopicInitialized;
    public final LiveVideoMetadata metadata;
    public final boolean needsStateSyncUnsubscribe;
    public final String negotiationToken;
    public final LiveStreamOptInInfo optInInfo;
    public final LiveVideoStartParameters startParameters;
    public final boolean userAcknowledged;
    public final String videoId;

    public LiveVideoModel(int i, Long l, boolean z, String str, LiveStreamOptInInfo liveStreamOptInInfo, ArrayList arrayList, Long l2, String str2, boolean z2, LiveVideoCreationParameters liveVideoCreationParameters, LiveVideoStartParameters liveVideoStartParameters, LiveVideoEndParameters liveVideoEndParameters, LiveVideoCancelCreatedNotStartedParameters liveVideoCancelCreatedNotStartedParameters, LiveVideoMetadata liveVideoMetadata, boolean z3) {
        AbstractC165627oS.A1S(Integer.valueOf(i), z);
        AbstractC165627oS.A1S(Boolean.valueOf(z2), z3);
        this.liveStreamStatus = i;
        this.errorCode = l;
        this.userAcknowledged = z;
        this.negotiationToken = str;
        this.optInInfo = liveStreamOptInInfo;
        this.acceptedUsers = arrayList;
        this.broadcastId = l2;
        this.videoId = str2;
        this.needsStateSyncUnsubscribe = z2;
        this.creationParameters = liveVideoCreationParameters;
        this.startParameters = liveVideoStartParameters;
        this.endParameters = liveVideoEndParameters;
        this.cancelCreatedNotStartedParameters = liveVideoCancelCreatedNotStartedParameters;
        this.metadata = liveVideoMetadata;
        this.livestreamStateSyncTopicInitialized = z3;
    }

    public static native LiveVideoModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveVideoModel) {
                LiveVideoModel liveVideoModel = (LiveVideoModel) obj;
                if (this.liveStreamStatus == liveVideoModel.liveStreamStatus) {
                    Long l = this.errorCode;
                    Long l2 = liveVideoModel.errorCode;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        if (this.userAcknowledged == liveVideoModel.userAcknowledged) {
                            String str = this.negotiationToken;
                            String str2 = liveVideoModel.negotiationToken;
                            if (str == null) {
                                if (str2 != null) {
                                    return false;
                                }
                            } else if (str.equals(str2)) {
                            }
                            LiveStreamOptInInfo liveStreamOptInInfo = this.optInInfo;
                            LiveStreamOptInInfo liveStreamOptInInfo2 = liveVideoModel.optInInfo;
                            if (liveStreamOptInInfo == null) {
                                if (liveStreamOptInInfo2 != null) {
                                    return false;
                                }
                            } else if (liveStreamOptInInfo.equals(liveStreamOptInInfo2)) {
                            }
                            ArrayList arrayList = this.acceptedUsers;
                            ArrayList arrayList2 = liveVideoModel.acceptedUsers;
                            if (arrayList == null) {
                                if (arrayList2 != null) {
                                    return false;
                                }
                            } else if (arrayList.equals(arrayList2)) {
                            }
                            Long l3 = this.broadcastId;
                            Long l4 = liveVideoModel.broadcastId;
                            if (l3 == null) {
                                if (l4 != null) {
                                    return false;
                                }
                            } else if (l3.equals(l4)) {
                            }
                            String str3 = this.videoId;
                            String str4 = liveVideoModel.videoId;
                            if (str3 == null) {
                                if (str4 != null) {
                                    return false;
                                }
                            } else if (str3.equals(str4)) {
                            }
                            if (this.needsStateSyncUnsubscribe == liveVideoModel.needsStateSyncUnsubscribe) {
                                LiveVideoCreationParameters liveVideoCreationParameters = this.creationParameters;
                                LiveVideoCreationParameters liveVideoCreationParameters2 = liveVideoModel.creationParameters;
                                if (liveVideoCreationParameters == null) {
                                    if (liveVideoCreationParameters2 != null) {
                                        return false;
                                    }
                                } else if (liveVideoCreationParameters.equals(liveVideoCreationParameters2)) {
                                }
                                LiveVideoStartParameters liveVideoStartParameters = this.startParameters;
                                LiveVideoStartParameters liveVideoStartParameters2 = liveVideoModel.startParameters;
                                if (liveVideoStartParameters == null) {
                                    if (liveVideoStartParameters2 != null) {
                                        return false;
                                    }
                                } else if (liveVideoStartParameters.equals(liveVideoStartParameters2)) {
                                }
                                LiveVideoEndParameters liveVideoEndParameters = this.endParameters;
                                LiveVideoEndParameters liveVideoEndParameters2 = liveVideoModel.endParameters;
                                if (liveVideoEndParameters == null) {
                                    if (liveVideoEndParameters2 != null) {
                                        return false;
                                    }
                                } else if (liveVideoEndParameters.equals(liveVideoEndParameters2)) {
                                }
                                LiveVideoCancelCreatedNotStartedParameters liveVideoCancelCreatedNotStartedParameters = this.cancelCreatedNotStartedParameters;
                                LiveVideoCancelCreatedNotStartedParameters liveVideoCancelCreatedNotStartedParameters2 = liveVideoModel.cancelCreatedNotStartedParameters;
                                if (liveVideoCancelCreatedNotStartedParameters == null) {
                                    if (liveVideoCancelCreatedNotStartedParameters2 != null) {
                                        return false;
                                    }
                                } else if (liveVideoCancelCreatedNotStartedParameters.equals(liveVideoCancelCreatedNotStartedParameters2)) {
                                }
                                LiveVideoMetadata liveVideoMetadata = this.metadata;
                                LiveVideoMetadata liveVideoMetadata2 = liveVideoModel.metadata;
                                if (liveVideoMetadata == null) {
                                    if (liveVideoMetadata2 != null) {
                                        return false;
                                    }
                                } else if (liveVideoMetadata.equals(liveVideoMetadata2)) {
                                }
                                if (this.livestreamStateSyncTopicInitialized == liveVideoModel.livestreamStateSyncTopicInitialized) {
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
        return ((((((((((((((((((((((((((((527 + this.liveStreamStatus) * 31) + AnonymousClass001.A00(this.errorCode)) * 31) + (this.userAcknowledged ? 1 : 0)) * 31) + C18P.A05(this.negotiationToken)) * 31) + AnonymousClass001.A00(this.optInInfo)) * 31) + AnonymousClass001.A00(this.acceptedUsers)) * 31) + AnonymousClass001.A00(this.broadcastId)) * 31) + C18P.A05(this.videoId)) * 31) + (this.needsStateSyncUnsubscribe ? 1 : 0)) * 31) + AnonymousClass001.A00(this.creationParameters)) * 31) + AnonymousClass001.A00(this.startParameters)) * 31) + AnonymousClass001.A00(this.endParameters)) * 31) + AnonymousClass001.A00(this.cancelCreatedNotStartedParameters)) * 31) + AbstractC93734aB.A02(this.metadata)) * 31) + (this.livestreamStateSyncTopicInitialized ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LiveVideoModel{liveStreamStatus=");
        sbA0k.append(this.liveStreamStatus);
        sbA0k.append(",errorCode=");
        sbA0k.append(this.errorCode);
        sbA0k.append(",userAcknowledged=");
        sbA0k.append(this.userAcknowledged);
        sbA0k.append(",negotiationToken=");
        sbA0k.append(this.negotiationToken);
        sbA0k.append(",optInInfo=");
        sbA0k.append(this.optInInfo);
        sbA0k.append(",acceptedUsers=");
        sbA0k.append(this.acceptedUsers);
        sbA0k.append(",broadcastId=");
        sbA0k.append(this.broadcastId);
        sbA0k.append(",videoId=");
        sbA0k.append(this.videoId);
        sbA0k.append(",needsStateSyncUnsubscribe=");
        sbA0k.append(this.needsStateSyncUnsubscribe);
        sbA0k.append(",creationParameters=");
        sbA0k.append(this.creationParameters);
        sbA0k.append(",startParameters=");
        sbA0k.append(this.startParameters);
        sbA0k.append(",endParameters=");
        sbA0k.append(this.endParameters);
        sbA0k.append(",cancelCreatedNotStartedParameters=");
        sbA0k.append(this.cancelCreatedNotStartedParameters);
        sbA0k.append(",metadata=");
        sbA0k.append(this.metadata);
        sbA0k.append(",livestreamStateSyncTopicInitialized=");
        return AbstractC165647oU.A0c(sbA0k, this.livestreamStateSyncTopicInitialized);
    }
}
