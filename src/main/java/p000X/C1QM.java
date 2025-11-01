package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1QM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1QM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C1QM[] A01;
    public static final C1QM A02;
    public static final C1QM A03;
    public final String type;

    static {
        C1QM c1qm = new C1QM("NULL", 0, StrictModeDI.empty);
        A03 = c1qm;
        C1QM c1qm2 = new C1QM("DEVICEIDFALLBACK", 1, "deviceidfallback");
        A02 = c1qm2;
        C1QM[] c1qmArr = {c1qm, c1qm2};
        A01 = c1qmArr;
        A00 = AbstractC269016z.A00(c1qmArr);
    }

    public C1QM(String str, int i, String str2) {
        this.type = str2;
    }

    public static C1QM valueOf(String str) {
        return (C1QM) Enum.valueOf(C1QM.class, str);
    }

    public static C1QM[] values() {
        return (C1QM[]) A01.clone();
    }
}
