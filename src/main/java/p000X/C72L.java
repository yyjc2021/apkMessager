package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.72L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72L {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C72L[] A01;
    public static final C72L A02;
    public static final C72L A03;
    public static final C72L A04;
    public final C72M ls1LCFeatureType;

    static {
        C72L c72l = new C72L(C72M.A02, "CAMERA", 0);
        A03 = c72l;
        C72L c72l2 = new C72L(C72M.A09, "MEDIA_PICKER", 1);
        A04 = c72l2;
        C72L c72l3 = new C72L(C72M.A01, "AUDIO_CLIP", 2);
        A02 = c72l3;
        C72L[] c72lArr = {c72l, c72l2, c72l3, new C72L(C72M.A06, "HOT_LIKE", 3)};
        A01 = c72lArr;
        A00 = AbstractC269016z.A00(c72lArr);
    }

    public C72L(C72M c72m, String str, int i) {
        this.ls1LCFeatureType = c72m;
    }

    public static C72L valueOf(String str) {
        return (C72L) Enum.valueOf(C72L.class, str);
    }

    public static C72L[] values() {
        return (C72L[]) A01.clone();
    }
}
