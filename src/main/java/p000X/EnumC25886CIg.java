package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25886CIg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25886CIg[] A01;
    public static final EnumC25886CIg A02;
    public static final EnumC25886CIg A03;

    static {
        EnumC25886CIg enumC25886CIg = new EnumC25886CIg("ROLE", 0);
        A02 = enumC25886CIg;
        EnumC25886CIg enumC25886CIg2 = new EnumC25886CIg("TRAIT", 1);
        A03 = enumC25886CIg2;
        EnumC25886CIg[] enumC25886CIgArr = {enumC25886CIg, enumC25886CIg2};
        A01 = enumC25886CIgArr;
        A00 = AbstractC269016z.A00(enumC25886CIgArr);
    }

    public EnumC25886CIg(String str, int i) {
    }

    public static EnumC25886CIg valueOf(String str) {
        return (EnumC25886CIg) Enum.valueOf(EnumC25886CIg.class, str);
    }

    public static EnumC25886CIg[] values() {
        return (EnumC25886CIg[]) A01.clone();
    }
}
