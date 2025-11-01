package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39877IwM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39877IwM[] A01;
    public static final EnumC39877IwM A02;
    public static final EnumC39877IwM A03;
    public static final EnumC39877IwM A04;
    public final C29W textAlignment;

    static {
        EnumC39877IwM enumC39877IwM = new EnumC39877IwM(C29W.A04, "LEFT", 0);
        A03 = enumC39877IwM;
        EnumC39877IwM enumC39877IwM2 = new EnumC39877IwM(C29W.A02, "CENTER", 1);
        A02 = enumC39877IwM2;
        EnumC39877IwM enumC39877IwM3 = new EnumC39877IwM(C29W.A03, "RIGHT", 2);
        A04 = enumC39877IwM3;
        EnumC39877IwM[] enumC39877IwMArr = {enumC39877IwM, enumC39877IwM2, enumC39877IwM3};
        A01 = enumC39877IwMArr;
        A00 = AbstractC269016z.A00(enumC39877IwMArr);
    }

    public EnumC39877IwM(C29W c29w, String str, int i) {
        this.textAlignment = c29w;
    }

    public static EnumC39877IwM valueOf(String str) {
        return (EnumC39877IwM) Enum.valueOf(EnumC39877IwM.class, str);
    }

    public static EnumC39877IwM[] values() {
        return (EnumC39877IwM[]) A01.clone();
    }
}
