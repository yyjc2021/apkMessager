package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC189228vn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC189228vn[] A01;
    public static final EnumC189228vn A02;
    public static final EnumC189228vn A03;

    static {
        EnumC189228vn enumC189228vn = new EnumC189228vn("LEFT", 0);
        A02 = enumC189228vn;
        EnumC189228vn enumC189228vn2 = new EnumC189228vn("RIGHT", 1);
        A03 = enumC189228vn2;
        EnumC189228vn[] enumC189228vnArr = {enumC189228vn, enumC189228vn2};
        A01 = enumC189228vnArr;
        A00 = AbstractC269016z.A00(enumC189228vnArr);
    }

    public EnumC189228vn(String str, int i) {
    }

    public static EnumC189228vn valueOf(String str) {
        return (EnumC189228vn) Enum.valueOf(EnumC189228vn.class, str);
    }

    public static EnumC189228vn[] values() {
        return (EnumC189228vn[]) A01.clone();
    }
}
