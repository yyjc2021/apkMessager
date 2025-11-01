package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Fm1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33225Fm1 {
    public static final String A00(Integer num) {
        if (num == null) {
            return XplatRemoteAsset.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return null;
        }
        return iIntValue == 1 ? "reminder_disabled" : iIntValue == 2 ? "sender_blocked" : iIntValue == 3 ? "thread_not_present" : iIntValue == 4 ? AbstractC22351AkC.A00(159) : iIntValue == 5 ? "already_presented_reply_reminder" : iIntValue == 6 ? "thread_hidden_deleted" : iIntValue == 7 ? "thread_not_in_inbox" : iIntValue == 8 ? "thread_muted" : iIntValue == 9 ? "message_hidden_deleted" : iIntValue == 10 ? "message_type_not_eligible" : iIntValue == 11 ? "message_sent_by_self" : iIntValue == 12 ? "message_earlier_than_timestamp" : iIntValue == 14 ? "no_unread_thread_found" : iIntValue == 15 ? "mc_off" : iIntValue == 16 ? "invalid_payload" : iIntValue == 17 ? "already_replied_to_thread" : iIntValue == 18 ? "is_unread" : XplatRemoteAsset.UNKNOWN;
    }
}
