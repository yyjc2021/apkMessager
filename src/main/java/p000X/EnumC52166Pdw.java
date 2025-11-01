package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52166Pdw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52166Pdw[] A01;
    public static final EnumC52166Pdw A02;
    public static final EnumC52166Pdw A03;

    static {
        EnumC52166Pdw enumC52166Pdw = new EnumC52166Pdw("BUFFERS", 0);
        A02 = enumC52166Pdw;
        EnumC52166Pdw enumC52166Pdw2 = new EnumC52166Pdw("SURFACE", 1);
        A03 = enumC52166Pdw2;
        EnumC52166Pdw[] enumC52166PdwArr = {enumC52166Pdw, enumC52166Pdw2};
        A01 = enumC52166PdwArr;
        A00 = AbstractC269016z.A00(enumC52166PdwArr);
    }

    public EnumC52166Pdw(String str, int i) {
    }

    public static EnumC52166Pdw valueOf(String str) {
        return (EnumC52166Pdw) Enum.valueOf(EnumC52166Pdw.class, str);
    }

    public static EnumC52166Pdw[] values() {
        return (EnumC52166Pdw[]) A01.clone();
    }
}
