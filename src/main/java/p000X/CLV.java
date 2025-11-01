package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLV[] A01;

    /* renamed from: id */
    public final int f1143id = 10;
    public final String displayName = "Subtitle + Custom Component";

    static {
        CLV[] clvArr = {new CLV()};
        A01 = clvArr;
        A00 = AbstractC269016z.A00(clvArr);
    }

    public static CLV valueOf(String str) {
        return (CLV) Enum.valueOf(CLV.class, str);
    }

    public static CLV[] values() {
        return (CLV[]) A01.clone();
    }
}
