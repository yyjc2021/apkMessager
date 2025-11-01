package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52156Pdg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52156Pdg[] A01;
    public static final EnumC52156Pdg A02;
    public static final EnumC52156Pdg A03;

    static {
        EnumC52156Pdg enumC52156Pdg = new EnumC52156Pdg("GET", 0);
        A02 = enumC52156Pdg;
        EnumC52156Pdg enumC52156Pdg2 = new EnumC52156Pdg("POST", 1);
        A03 = enumC52156Pdg2;
        EnumC52156Pdg[] enumC52156PdgArr = {enumC52156Pdg, enumC52156Pdg2};
        A01 = enumC52156PdgArr;
        A00 = AbstractC269016z.A00(enumC52156PdgArr);
    }

    public EnumC52156Pdg(String str, int i) {
    }

    public static EnumC52156Pdg valueOf(String str) {
        return (EnumC52156Pdg) Enum.valueOf(EnumC52156Pdg.class, str);
    }

    public static EnumC52156Pdg[] values() {
        return (EnumC52156Pdg[]) A01.clone();
    }
}
