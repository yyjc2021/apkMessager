package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25894CIo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25894CIo[] A01;
    public static final EnumC25894CIo A02;
    public static final EnumC25894CIo A03;

    static {
        EnumC25894CIo enumC25894CIo = new EnumC25894CIo("INBOX", 0);
        A02 = enumC25894CIo;
        EnumC25894CIo enumC25894CIo2 = new EnumC25894CIo("INTEROP_FOLDER", 1);
        A03 = enumC25894CIo2;
        EnumC25894CIo[] enumC25894CIoArr = {enumC25894CIo, enumC25894CIo2};
        A01 = enumC25894CIoArr;
        A00 = AbstractC269016z.A00(enumC25894CIoArr);
    }

    public EnumC25894CIo(String str, int i) {
    }

    public static EnumC25894CIo valueOf(String str) {
        return (EnumC25894CIo) Enum.valueOf(EnumC25894CIo.class, str);
    }

    public static EnumC25894CIo[] values() {
        return (EnumC25894CIo[]) A01.clone();
    }
}
