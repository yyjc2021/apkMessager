package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.4Zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC93634Zy {
    public static final C101184nw[] A00 = {new C101184nw("_id", "INTEGER", null, null, null, null, null, null, null, null, false, true, true, false, false), new C101184nw("thread_key", "TEXT", null, null, null, null, "threads", "thread_key", "NO ACTION", "CASCADE", true, false, false, false, false), AbstractC76803hP.A08("user_key", "TEXT"), AbstractC76803hP.A08("phone", "TEXT"), AbstractC76803hP.A08("sms_participant_fbid", "TEXT"), new C101184nw("type", "TEXT", null, null, null, null, null, null, null, null, false, false, false, false, false), AbstractC76803hP.A08("last_read_receipt_time", "INTEGER"), AbstractC76803hP.A08("last_read_receipt_watermark_time", "INTEGER"), AbstractC76803hP.A08("last_delivered_receipt_time", "INTEGER"), AbstractC76803hP.A08("last_delivered_receipt_id", "TEXT"), AbstractC76803hP.A08("is_admin", "INTEGER"), new C101184nw("admin_type", "INTEGER", "-1", null, null, null, null, null, null, null, true, false, false, false, false), AbstractC76803hP.A08("request_timestamp_ms", "INTEGER"), new C101184nw("can_viewer_message", "INTEGER", ConstantsKt.CAMERA_ID_BACK, null, null, null, null, null, null, null, true, false, false, false, false), AbstractC76803hP.A08("inviter_user_key", "TEXT"), AbstractC76803hP.A08("request_source", "INTEGER")};
    public static final C101194nx[] A01 = {new C101194nx(new String[]{"thread_key", "user_key", "type"}, new String[]{"", "", ""}, true)};
}
