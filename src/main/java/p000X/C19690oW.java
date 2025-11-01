package p000X;

import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.0oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19690oW {
    public static final C19690oW A02;
    public static final C19690oW A03;
    public static final C19690oW A04;
    public static final C19690oW A05;
    public static final C19690oW A06;
    public static final C19690oW A07;
    public static final C19690oW A08;
    public static final C19690oW A09;
    public static final C19690oW A0A;
    public static final Set A0B;
    public String A00;
    public String A01;

    public String toString() {
        return this.A00;
    }

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A0B = hashSetA0x;
        C19690oW c19690oW = new C19690oW();
        c19690oW.A00 = "anr_report_file";
        c19690oW.A01 = "__";
        hashSetA0x.add("anr_report_file");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c19690oW;
        C19690oW c19690oW2 = new C19690oW();
        c19690oW2.A00 = "minidump_file";
        c19690oW2.A01 = "";
        A0B.add("minidump_file");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A08 = c19690oW2;
        A03 = new C19690oW("APP_PROCESS_FILE", "");
        A04 = new C19690oW("CORE_DUMP", "");
        A05 = new C19690oW("FAT_MINIDUMP", "");
        A06 = new C19690oW("fury_traces_file", "_r_");
        A07 = new C19690oW("logcat_file", "");
        A09 = new C19690oW("msys_crash_reporter_file", "");
        A0A = new C19690oW("report_source_file", "");
    }

    public C19690oW(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
