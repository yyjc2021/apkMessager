package p000X;

import android.os.Bundle;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A07' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.0Q7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Q7 {
    public static final /* synthetic */ C0Q7[] A00;
    public static final C0Q7 A01;
    public static final C0Q7 A02;
    public static final C0Q7 A03;
    public static final C0Q7 A04;
    public static final C0Q7 A05;
    public static final C0Q7 A06;
    public static final C0Q7 A07;
    public static final C0Q7 A08;
    public static final C0Q7 A09;
    public static final C0Q7 A0A;
    public static final C0Q7 A0B;
    public static final C0Q7 A0C;
    public final String mPrefKey;
    public final C0Q8 mWrapper;

    static {
        C0Q8 c0q8 = C0Q8.A03;
        C0Q7 c0q7 = new C0Q7(c0q8, "BLOCKED_COUNTRIES_HOSTNAME", "host_name_ipv6", 0);
        A07 = c0q7;
        C0Q7 c0q72 = new C0Q7(c0q8, "BLOCKED_COUNTRIES_ANALYTICS_ENDPOINT", "analytics_endpoint", 1);
        A05 = c0q72;
        C0Q8 c0q82 = C0Q8.A02;
        C0Q7 c0q73 = new C0Q7(c0q82, "BLOCKED_COUNTRIES_HN_TIMESTAMP", "bc_host_name_timestamp", 2);
        A06 = c0q73;
        C0Q7 c0q74 = new C0Q7(c0q8, "ANALYTIC_FB_UID", "fb_uid", 3);
        A01 = c0q74;
        C0Q7 c0q75 = new C0Q7(c0q8, "ANALYTIC_UID", "user_id", 4);
        A03 = c0q75;
        C0Q8 c0q83 = C0Q8.A00;
        C0Q7 c0q76 = new C0Q7(c0q83, "ANALYTIC_IS_EMPLOYEE", "is_employee", 5);
        A02 = c0q76;
        C0Q8 c0q84 = C0Q8.A01;
        C0Q7 c0q77 = new C0Q7(c0q84, "ANALYTIC_YEAR_CLASS", "year_class", 6);
        A04 = c0q77;
        C0Q7 c0q78 = new C0Q7(c0q84, "LOGGING_HEALTH_STATS_SAMPLE_RATE", "logging_health_stats_sample_rate", 7);
        A08 = c0q78;
        C0Q7 c0q79 = new C0Q7(c0q83, "LOG_ANALYTICS_EVENTS", "log_analytic_events", 8);
        A09 = c0q79;
        C0Q7 c0q710 = new C0Q7(c0q84, "LOG_SR", "log_sr", 9);
        A0A = c0q710;
        C0Q7 c0q711 = new C0Q7(c0q8, "MQTT_DEVICE_ID", "/settings/mqtt/id/mqtt_device_id", 10);
        A0B = c0q711;
        C0Q7 c0q712 = new C0Q7(c0q8, "MQTT_DEVICE_SECRET", "/settings/mqtt/id/mqtt_device_secret", 11);
        A0C = c0q712;
        A00 = new C0Q7[]{c0q7, c0q72, c0q73, c0q74, c0q75, c0q76, c0q77, c0q78, c0q79, c0q710, c0q711, c0q712, new C0Q7(c0q82, "MQTT_DEVICE_CREDENTIALS_TIMESTAMP", "/settings/mqtt/id/timestamp", 12)};
    }

    public static C0Q7 valueOf(String str) {
        return (C0Q7) Enum.valueOf(C0Q7.class, str);
    }

    public static C0Q7[] values() {
        return (C0Q7[]) A00.clone();
    }

    public void A00(Bundle bundle, Object obj) {
        if (obj == null || this.mWrapper.A00().isInstance(obj)) {
            this.mWrapper.A02(bundle, obj, name());
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(obj, "Cannot cast", sbA0k);
            throw new ClassCastException(sbA0k.toString());
        }
    }

    public void A01(C11S c11s, Object obj) {
        if (obj == null || this.mWrapper.A00().isInstance(obj)) {
            this.mWrapper.A03(c11s, obj, name());
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(obj, "Cannot cast", sbA0k);
            throw new ClassCastException(sbA0k.toString());
        }
    }

    public C0Q7(C0Q8 c0q8, String str, String str2, int i) {
        this.mPrefKey = str2;
        this.mWrapper = c0q8;
    }
}
