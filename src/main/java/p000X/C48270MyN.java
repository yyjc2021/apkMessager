package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.papaya.mldw.DataValue;
import com.facebook.papaya.mldw.Event;
import com.facebook.papaya.mldw.Host;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableMap;
import java.util.Random;

/* renamed from: X.MyN */
/* loaded from: classes9.dex */
public final class C48270MyN {
    public final C273418w A00 = C18N.A0L();

    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(FbUserSession fbUserSession, Host host, String str) {
        String str2;
        AbstractC93764aE.A13(fbUserSession, host, str);
        boolean zA1Z = ECH.A1Z((new Random().nextDouble() > 0.3d ? 1 : (new Random().nextDouble() == 0.3d ? 0 : -1)));
        long jCurrentTimeMillis = System.currentTimeMillis();
        double dNextDouble = new Random().nextDouble();
        String str3 = dNextDouble <= 0.58d ? "message_url_clicked" : dNextDouble <= 0.74d ? "warning_card_shown" : dNextDouble <= 0.81d ? "warning_go_back_selected" : dNextDouble <= 0.93d ? "warning_proceed_selected" : dNextDouble <= 0.98d ? "warning_settings_toggle_off" : "warning_settings_toggle_on";
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "mwb_safe_browsing_fa_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5N("is_employee", Boolean.valueOf(zA1Z));
            c62112rgA0A.A7f("country", "USA");
            c62112rgA0A.A7f("major_app_version", "367");
            c62112rgA0A.A7f("device_os_version", "15.6");
            c62112rgA0A.A7f("device_os_type", "android");
            c62112rgA0A.A7f(AnonymousClass000.A00(29), "235ED1D4-101A-4A98-B43E-B9CFDDFF");
            c62112rgA0A.A7f("conformed_interface", "messenger_android");
            c62112rgA0A.A6X("timestamp", Long.valueOf(jCurrentTimeMillis));
            switch (str3.hashCode()) {
                case -1293965025:
                    str2 = "message_url_clicked";
                    if (!str3.equals(str2)) {
                        str2 = "warning_learn_more_clicked";
                        break;
                    }
                    break;
                case -1271798875:
                    str2 = "warning_card_shown";
                    if (!str3.equals(str2)) {
                    }
                    break;
                case -1236977121:
                    str2 = "warning_go_back_selected";
                    if (!str3.equals(str2)) {
                    }
                    break;
                case -693511555:
                    str2 = "warning_settings_toggle_off";
                    if (!str3.equals(str2)) {
                    }
                    break;
                case 808912657:
                    str2 = "warning_settings_toggle_on";
                    if (!str3.equals(str2)) {
                    }
                    break;
                case 1491454287:
                    str2 = "warning_proceed_selected";
                    if (!str3.equals(str2)) {
                    }
                    break;
            }
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str2);
            c62112rgA0A.A7f("thread_type", "encrypted");
            c62112rgA0A.A7f("population", "test");
            c62112rgA0A.A7f("executor_name_2", str);
            c62112rgA0A.Beo();
        }
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.CkB(C1DM.A6i, jCurrentTimeMillis);
        c48cA0A.commit();
        Event event = Event.$redex_init_class;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        DataValue dataValue = DataValue.$redex_init_class;
        builderA0O.put("confirmed_interface", AbstractC44811L6q.A0J(builderA0O, "device_os_version", AbstractC44811L6q.A0J(builderA0O, "device_id", AbstractC44811L6q.A0J(builderA0O, "app_major_version", AbstractC44811L6q.A0J(builderA0O, "country", AbstractC44811L6q.A0J(builderA0O, "is_employee", new DataValue(Long.valueOf(zA1Z ? 1L : 0L)), "USA"), "367"), "235ED1D4-101A-4A98-B43E-B9CFDDFF"), "15.6"), "messenger_android"));
        builderA0O.put("timestamp_ms", new DataValue(Long.valueOf(jCurrentTimeMillis)));
        builderA0O.put("url", new DataValue("https://messenger.com"));
        host.log(new Event(24L, ECF.A16(builderA0O, "action", AbstractC44811L6q.A0J(builderA0O, TraceFieldType.AdhocEventName, AbstractC44811L6q.A0J(builderA0O, "iab_session_id", new DataValue("235ED1D4-101A-4A98-B43E-B9CF980D"), "mwb_safe_browsing_event"), str3))));
    }
}
