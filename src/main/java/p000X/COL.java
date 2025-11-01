package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COL implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COL[] A01;
    public static final COL A02;
    public final String text;

    static {
        COL col = new COL("OPEN_GALLERY", 0, "open_gallery");
        A02 = col;
        COL[] colArr = {col, new COL("SELECT_MEDIA", 1, "select_media")};
        A01 = colArr;
        A00 = AbstractC269016z.A00(colArr);
    }

    public COL(String str, int i, String str2) {
        this.text = str2;
    }

    public static COL valueOf(String str) {
        return (COL) Enum.valueOf(COL.class, str);
    }

    public static COL[] values() {
        return (COL[]) A01.clone();
    }
}
