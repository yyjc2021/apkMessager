package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.21n, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C21n {
    public static final C21n[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C21n[] A02;
    public static final C21n A03;
    public static final C21n A04;
    public static final C21n A05;
    public static final C21n A06;
    public final int status;

    static {
        C21n c21n = new C21n("NO_BACKUPS_PRESENT", 0, 2);
        A06 = c21n;
        C21n c21n2 = new C21n("DEVICE_ONBOARDED", 1, 3);
        A04 = c21n2;
        C21n c21n3 = new C21n("DEVICE_NOT_ONBOARDED", 2, 4);
        A03 = c21n3;
        C21n c21n4 = new C21n("FETCH_BACKUP_STATUS_ERROR", 3, -1);
        A05 = c21n4;
        C21n[] c21nArr = {c21n, c21n2, c21n3, c21n4};
        A02 = c21nArr;
        A01 = AbstractC269016z.A00(c21nArr);
        A00 = values();
    }

    public C21n(String str, int i, int i2) {
        this.status = i2;
    }

    public static C21n valueOf(String str) {
        return (C21n) Enum.valueOf(C21n.class, str);
    }

    public static C21n[] values() {
        return (C21n[]) A02.clone();
    }
}
