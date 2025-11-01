package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLY[] A01;
    public static final CLY A02;
    public static final CLY A03;
    public final int buttonId;
    public final int stringResId;

    static {
        CLY cly = new CLY("SAVE", 0, 0, 2132032558);
        A03 = cly;
        CLY cly2 = new CLY("HIDE", 1, 2, 2132023526);
        A02 = cly2;
        CLY[] clyArr = {cly, cly2, new CLY("SETTINGS", 2, 1, 2132032938)};
        A01 = clyArr;
        A00 = AbstractC269016z.A00(clyArr);
    }

    public CLY(String str, int i, int i2, int i3) {
        this.buttonId = i2;
        this.stringResId = i3;
    }

    public static CLY valueOf(String str) {
        return (CLY) Enum.valueOf(CLY.class, str);
    }

    public static CLY[] values() {
        return (CLY[]) A01.clone();
    }
}
