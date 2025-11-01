package p000X;

import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC16650im {
    public static C0HG A00;
    public static final Object A01 = AnonymousClass001.A0S();

    /* JADX WARN: Removed duplicated region for block: B:20:0x0084 A[Catch: Exception -> 0x0138, TryCatch #0 {Exception -> 0x0138, blocks: (B:3:0x0008, B:5:0x0018, B:7:0x001e, B:9:0x0026, B:11:0x002c, B:14:0x006e, B:16:0x0074, B:18:0x007e, B:20:0x0084, B:21:0x0089, B:23:0x0095, B:25:0x009b, B:26:0x00a0, B:27:0x00ca, B:29:0x00d0, B:30:0x00d5, B:32:0x00db, B:34:0x00e1, B:49:0x012b, B:50:0x0131, B:35:0x00eb, B:37:0x00f1, B:38:0x00fb, B:40:0x0101, B:42:0x0107, B:46:0x0116, B:43:0x010e, B:47:0x011d, B:12:0x0069, B:48:0x0124, B:51:0x0132), top: B:56:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0HF A00(JSONObject jSONObject) throws JSONException {
        InterfaceC16630ik c0hd;
        InterfaceC16630ik c0hd2;
        try {
            int i = jSONObject.getInt("op");
            String string = jSONObject.getString("matcher");
            if (string == null || string.isEmpty()) {
                AbstractC16560id.A01("ExperimentConfigurator", "Matcher is null or empty, skipping config");
                return null;
            }
            for (C0HB c0hb : C0HB.values()) {
                if (c0hb.value == i) {
                    boolean zOptBoolean = jSONObject.optBoolean("executable_only", false);
                    boolean zOptBoolean2 = jSONObject.optBoolean("non_executable_only", false);
                    boolean zOptBoolean3 = jSONObject.optBoolean("force_read_only", false);
                    boolean zOptBoolean4 = jSONObject.optBoolean("match_package_name", true);
                    boolean zOptBoolean5 = jSONObject.optBoolean("bg_undo", false);
                    boolean zOptBoolean6 = jSONObject.optBoolean("lm_undo", false);
                    boolean zOptBoolean7 = jSONObject.optBoolean("redo_bg", false);
                    boolean zOptBoolean8 = jSONObject.optBoolean("redo_lm", false);
                    int iOptInt = jSONObject.optInt("matcher_type", 0);
                    for (C0HC c0hc : C0HC.values()) {
                        if (c0hc.value == iOptInt) {
                            if (jSONObject.has("start") || jSONObject.has("p_start")) {
                                if (jSONObject.has("p_start")) {
                                    c0hd = new C0HE(jSONObject.getInt("p_start"));
                                } else if (jSONObject.has("start")) {
                                    int i2 = jSONObject.getInt("start");
                                    if (i2 < 0) {
                                        throw AnonymousClass001.A0L("start value must be non-negative");
                                    }
                                    c0hd = new C0HD(i2);
                                } else {
                                    c0hd = new C0HD(0);
                                }
                            }
                            int i3 = 100;
                            if (jSONObject.has("size") || jSONObject.has("p_size")) {
                                if (jSONObject.has("p_size")) {
                                    i3 = jSONObject.getInt("p_size");
                                } else if (jSONObject.has("size")) {
                                    if (jSONObject.getInt("size") < 0) {
                                        throw AnonymousClass001.A0L("size value must be non-negative");
                                    }
                                    c0hd2 = new C0HD(jSONObject.getInt("size"));
                                }
                                c0hd2 = new C0HE(i3);
                            } else {
                                c0hd2 = new C0HE(i3);
                            }
                            C0HF c0hf = new C0HF();
                            c0hf.A02 = c0hb;
                            c0hf.A03 = c0hc;
                            c0hf.A04 = string;
                            c0hf.A05 = "com.facebook.orca";
                            c0hf.A09 = zOptBoolean4;
                            c0hf.A01 = c0hd;
                            c0hf.A00 = c0hd2;
                            c0hf.A07 = zOptBoolean;
                            c0hf.A08 = zOptBoolean3;
                            c0hf.A0B = zOptBoolean2;
                            c0hf.A06 = zOptBoolean5;
                            c0hf.A0A = zOptBoolean6;
                            c0hf.A0C = zOptBoolean7;
                            c0hf.A0D = zOptBoolean8;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c0hf;
                        }
                    }
                    throw AnonymousClass001.A0L("Invalid PathMatcherType value");
                }
            }
            throw AnonymousClass001.A0L("Invalid OP value");
        } catch (Exception e) {
            AbstractC16560id.A03("ExperimentConfigurator", "Error parsing json object: %s", e.getMessage());
            return null;
        }
    }
}
