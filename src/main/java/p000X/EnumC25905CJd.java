package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25905CJd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25905CJd[] A01;
    public static final EnumC25905CJd A02;
    public static final EnumC25905CJd A03;
    public static final EnumC25905CJd A04;

    static {
        EnumC25905CJd enumC25905CJd = new EnumC25905CJd("TEXT", 0);
        A02 = enumC25905CJd;
        EnumC25905CJd enumC25905CJd2 = new EnumC25905CJd("VOICE", 1);
        A03 = enumC25905CJd2;
        EnumC25905CJd enumC25905CJd3 = new EnumC25905CJd("VOICE_HYBRID", 2);
        A04 = enumC25905CJd3;
        EnumC25905CJd[] enumC25905CJdArr = {enumC25905CJd, enumC25905CJd2, enumC25905CJd3};
        A01 = enumC25905CJdArr;
        A00 = AbstractC269016z.A00(enumC25905CJdArr);
    }

    public EnumC25905CJd(String str, int i) {
    }

    public static EnumC25905CJd valueOf(String str) {
        return (EnumC25905CJd) Enum.valueOf(EnumC25905CJd.class, str);
    }

    public static EnumC25905CJd[] values() {
        return (EnumC25905CJd[]) A01.clone();
    }
}
