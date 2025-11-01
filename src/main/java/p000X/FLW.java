package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes7.dex */
public enum FLW {
    TURN_ON_JOINABLE_BY_OWNER("turn_on_joinable_by_owner"),
    TURN_ON_JOINABLE_BY_USER("turn_on_joinable_by_user"),
    TURN_OFF_JOINABLE_BY_OWNER("turn_off_joinable_by_owner"),
    TURN_OFF_ON_LAST_OWNER_UNSUBSCRIBED("turn_off_on_last_owner_unsubscribed"),
    TURN_OFF_ON_LAST_OWNER_REMOVED("turn_off_on_last_owner_removed"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public final String serverEventName;

    FLW(String str) {
        this.serverEventName = str;
    }
}
