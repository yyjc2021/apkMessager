package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1HB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1HB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C1HB[] A01;
    public static final C1HB A02;
    public static final C1HB A03;
    public static final C1HB A04;
    public final String[] events;

    static {
        C1HB c1hb = new C1HB(0, "ALL", "Litho.Resolve.ComponentRendered", "RenderCore.RenderUnit.Mounted", "Litho.ComponentTree.Resolve", "Litho.ComponentTree.Layout");
        A02 = c1hb;
        C1HB c1hb2 = new C1HB(1, "MIN", "Litho.ComponentTree.Resolve", "Litho.ComponentTree.Layout");
        A03 = c1hb2;
        C1HB c1hb3 = new C1HB(2, "OFF", new String[0]);
        A04 = c1hb3;
        C1HB[] c1hbArr = {c1hb, c1hb2, c1hb3};
        A01 = c1hbArr;
        A00 = AbstractC269016z.A00(c1hbArr);
    }

    public C1HB(int i, String str, String... strArr) {
        this.events = strArr;
    }

    public static C1HB valueOf(String str) {
        return (C1HB) Enum.valueOf(C1HB.class, str);
    }

    public static C1HB[] values() {
        return (C1HB[]) A01.clone();
    }
}
