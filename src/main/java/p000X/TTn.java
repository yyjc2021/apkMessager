package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class TTn {
    public final FbUserSession A00;
    public final String A01;
    public final String A02;
    public final JSONObject A03;
    public final /* synthetic */ C58365TBr A04;

    public /* synthetic */ TTn(FbUserSession fbUserSession, C58365TBr c58365TBr, String str, String str2) {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        this.A04 = c58365TBr;
        this.A00 = fbUserSession;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = jSONObjectA15;
    }

    public static void A00(TTn tTn, int i, int i2, boolean z) {
        tTn.A05("legacy_table_source", "messenger_legacy_chat_head_events");
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            tTn.A05("headcount", numValueOf.toString());
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            tTn.A05("popupspace_open", boolValueOf.toString());
        }
        Integer numValueOf2 = Integer.valueOf(i2);
        if (numValueOf2 != null) {
            tTn.A05("device_rotation", numValueOf2.toString());
        }
    }

    public static void A01(TTn tTn, ThreadKey threadKey, String str, String str2, boolean z) {
        String strA00 = AbstractC93724aA.A00(154);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            tTn.A05(strA00, boolValueOf.toString());
        }
        tTn.A05("legacy_event_name", str);
        tTn.A05("thread_type", threadKey.A06.toString());
        tTn.A05(TraceFieldType.TransportType, str2);
        tTn.A03();
    }

    public static void A02(String str, String str2, JSONObject jSONObject) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messaging_floating_notifications");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, "CHAT_HEAD");
            c62112rgA0A.A7f("action", str);
            c62112rgA0A.A7f("action_trigger", str2);
            String strA03 = C24750yX.A03(jSONObject);
            if (strA03.length() > 0) {
                c62112rgA0A.A7f("extra_info", strA03);
            }
            c62112rgA0A.Beo();
        }
    }

    public final void A03() {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messaging_floating_notifications");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, "CHAT_HEAD");
            c62112rgA0A.A7f("action", this.A01);
            c62112rgA0A.A7f("action_trigger", this.A02);
            String strA03 = C24750yX.A03(this.A03);
            if (strA03.length() > 0) {
                c62112rgA0A.A7f("extra_info", strA03);
            }
            c62112rgA0A.Beo();
        }
    }

    public final void A04(ThreadKey threadKey) {
        Long lValueOf;
        String str;
        if (threadKey != null) {
            if (ThreadKey.A0m(threadKey) || threadKey.A1P()) {
                lValueOf = Long.valueOf(threadKey.A04);
                str = "thread_fbid";
            } else {
                lValueOf = Long.valueOf(threadKey.A02);
                str = "user_key";
            }
            if (lValueOf != null) {
                A05(str, lValueOf.toString());
            }
        }
    }

    public final void A05(String str, String str2) {
        if (str2 != null) {
            this.A03.put(str, str2);
        }
    }
}
