package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5WF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C5WF[] A01;
    public static final C5WF A02;
    public static final C5WF A03;
    public final int priority;

    static {
        C5WF c5wf = new C5WF("FULL_THROW", 0, 0);
        A02 = c5wf;
        C5WF c5wf2 = new C5WF("NONE", 1, 1);
        A03 = c5wf2;
        C5WF[] c5wfArr = {c5wf, c5wf2};
        A01 = c5wfArr;
        A00 = AbstractC269016z.A00(c5wfArr);
    }

    public C5WF(String str, int i, int i2) {
        this.priority = i2;
    }

    public static C5WF valueOf(String str) {
        return (C5WF) Enum.valueOf(C5WF.class, str);
    }

    public static C5WF[] values() {
        return (C5WF[]) A01.clone();
    }
}
