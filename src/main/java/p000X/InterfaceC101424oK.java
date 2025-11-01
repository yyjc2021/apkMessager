package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.4oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC101424oK {
    public static final C101184nw[] A00 = {new C101184nw("_id", "INTEGER", null, null, null, null, null, null, null, null, false, true, true, false, false), new C101184nw(TraceFieldType.MsgId, "TEXT", null, null, null, null, "messages", TraceFieldType.MsgId, "NO ACTION", "CASCADE", true, false, false, false, false), new C101184nw("user_key", "TEXT", null, null, null, null, null, null, null, null, true, false, false, false, false), new C101184nw("reaction", "TEXT", null, null, null, null, null, null, null, null, true, false, false, false, false), new C101184nw("reaction_timestamp", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, null, null, "com.facebook.crudolib.sqliteproc.annotations.DefaultDataMigrator", null, null, null, null, false, false, false, false, true), new C101184nw("reaction_style", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, null, null, "com.facebook.crudolib.sqliteproc.annotations.DefaultDataMigrator", null, null, null, null, false, false, false, false, true)};
    public static final C101194nx[] A01 = {new C101194nx(new String[]{TraceFieldType.MsgId, "user_key"}, new String[]{"", ""}, true)};
}
