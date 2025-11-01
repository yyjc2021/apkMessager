package p000X;

import android.os.Build;

/* renamed from: X.25l */
/* loaded from: classes2.dex */
public final class C471425l {
    public Integer A00() {
        return Build.VERSION.SDK_INT >= 33 ? C0RG.A0j : C0RG.A01;
    }

    public void A01(Integer num, Integer num2, int i) {
        C24750yX.A0H(num, 1, num2);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A01(), C1OD.A04, "messenger_android_alert_dialog_events");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("feature_name", "notifications_system_permission_dialog");
            c62112rgA00.A7f("event_type", "action");
            int iIntValue = num.intValue();
            c62112rgA00.A7f("action_type", iIntValue != 0 ? iIntValue != 1 ? "cancel" : "negative" : "positive");
            c62112rgA00.A7f("action_stage", num2.intValue() != 0 ? "post_login" : "pre_login");
            c62112rgA00.A6X("reshow_times", C18N.A0l(i));
            c62112rgA00.Beo();
        }
    }
}
