package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YS[] A01;
    public static final C9YS A02;
    public static final C9YS A03;
    public static final C9YS A04;
    public final String value;

    static {
        C9YS c9ys = new C9YS("INTERNAL_STICKERS", 0, "237759909591655");
        A03 = c9ys;
        C9YS c9ys2 = new C9YS("GIPHY_APP_ID", 1, "406655189415060");
        A02 = c9ys2;
        C9YS c9ys3 = new C9YS("TENOR_APP_ID", 2, "374882289330575");
        A04 = c9ys3;
        C9YS[] c9ysArr = {c9ys, c9ys2, c9ys3};
        A01 = c9ysArr;
        A00 = AbstractC269016z.A00(c9ysArr);
    }

    public C9YS(String str, int i, String str2) {
        this.value = str2;
    }

    public static C9YS valueOf(String str) {
        return (C9YS) Enum.valueOf(C9YS.class, str);
    }

    public static C9YS[] values() {
        return (C9YS[]) A01.clone();
    }
}
