package p000X;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A02' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.0QZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0QZ {
    public static final /* synthetic */ C0QZ[] A00;
    public static final C0QZ A01;
    public static final C0QZ A02;
    public static final C0QZ A03;
    public static final C0QZ A04;
    public static final C0QZ A05;
    public String mName;
    public EnumC10510Qa mType;

    static {
        EnumC10510Qa enumC10510Qa = EnumC10510Qa.A01;
        C0QZ c0qz = new C0QZ(enumC10510Qa, "TRIM_MEMORY_SYSTEM_RUNNING_CRITICAL", "system_running_critical", 0);
        A02 = c0qz;
        C0QZ c0qz2 = new C0QZ(enumC10510Qa, "TRIM_MEMORY_SYSTEM_RUNNING_MODERATE", "system_running_moderate", 1);
        A05 = c0qz2;
        C0QZ c0qz3 = new C0QZ(enumC10510Qa, "TRIM_MEMORY_SYSTEM_RUNNING_LOW", "system_running_low", 2);
        A03 = c0qz3;
        C0QZ c0qz4 = new C0QZ(enumC10510Qa, "TRIM_MEMORY_SYSTEM_RUNNING_LOW_BACKGROUND", "system_running_low_bg", 3);
        A04 = c0qz4;
        C0QZ c0qz5 = new C0QZ(enumC10510Qa, "TRIM_MEMORY_JAVA_HEAP_ALMOST_FULL", "java_heap_almost_full", 4);
        A01 = c0qz5;
        A00 = new C0QZ[]{c0qz, c0qz2, c0qz3, c0qz4, c0qz5, new C0QZ(enumC10510Qa, "TRIM_MEMORY_ON_BACKGROUND", "on_app_backgrounded", 5)};
    }

    public static C0QZ valueOf(String str) {
        return (C0QZ) Enum.valueOf(C0QZ.class, str);
    }

    public static C0QZ[] values() {
        return (C0QZ[]) A00.clone();
    }

    public C0QZ(EnumC10510Qa enumC10510Qa, String str, String str2, int i) {
        this.mName = str2;
        this.mType = enumC10510Qa;
    }
}
