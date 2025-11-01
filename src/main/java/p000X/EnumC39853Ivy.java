package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39853Ivy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39853Ivy[] A01;
    public static final EnumC39853Ivy A02;
    public final EnumC39859Iw4 color;

    static {
        EnumC39853Ivy enumC39853Ivy = new EnumC39853Ivy(EnumC39859Iw4.A03, "PRIMARY", 0);
        A02 = enumC39853Ivy;
        EnumC39853Ivy[] enumC39853IvyArr = {enumC39853Ivy, new EnumC39853Ivy(EnumC39859Iw4.A02, "ACCENT", 1)};
        A01 = enumC39853IvyArr;
        A00 = AbstractC269016z.A00(enumC39853IvyArr);
    }

    public EnumC39853Ivy(EnumC39859Iw4 enumC39859Iw4, String str, int i) {
        this.color = enumC39859Iw4;
    }

    public static EnumC39853Ivy valueOf(String str) {
        return (EnumC39853Ivy) Enum.valueOf(EnumC39853Ivy.class, str);
    }

    public static EnumC39853Ivy[] values() {
        return (EnumC39853Ivy[]) A01.clone();
    }
}
