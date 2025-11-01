package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.90l, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90l {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C90l[] A01;
    public static final C90l A02;
    public static final C90l A03;
    public static final C90l A04;
    public final String[] permissions;

    static {
        C90l c90l = new C90l(0, "MICROPHONE", new String[]{"android.permission.RECORD_AUDIO"});
        A03 = c90l;
        C90l c90l2 = new C90l(1, "CAMERA", new String[]{"android.permission.CAMERA"});
        A02 = c90l2;
        C90l c90l3 = new C90l(2, "MICROPHONE_AND_CAMERA", new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"});
        A04 = c90l3;
        C90l[] c90lArr = {c90l, c90l2, c90l3};
        A01 = c90lArr;
        A00 = AbstractC269016z.A00(c90lArr);
    }

    public C90l(int i, String str, String[] strArr) {
        this.permissions = strArr;
    }

    public static C90l valueOf(String str) {
        return (C90l) Enum.valueOf(C90l.class, str);
    }

    public static C90l[] values() {
        return (C90l[]) A01.clone();
    }
}
