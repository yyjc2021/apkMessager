package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC50912Mu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC50912Mu[] A01;
    public static final EnumC50912Mu A02;
    public static final EnumC50912Mu A03;
    public final int dbValue;

    static {
        EnumC50912Mu enumC50912Mu = new EnumC50912Mu("WHITELIST", 0, 0);
        A03 = enumC50912Mu;
        EnumC50912Mu enumC50912Mu2 = new EnumC50912Mu("PUBLIC", 1, 1);
        A02 = enumC50912Mu2;
        EnumC50912Mu[] enumC50912MuArr = {enumC50912Mu, enumC50912Mu2};
        A01 = enumC50912MuArr;
        A00 = AbstractC269016z.A00(enumC50912MuArr);
    }

    public EnumC50912Mu(String str, int i, int i2) {
        this.dbValue = i2;
    }

    public static EnumC50912Mu valueOf(String str) {
        return (EnumC50912Mu) Enum.valueOf(EnumC50912Mu.class, str);
    }

    public static EnumC50912Mu[] values() {
        return (EnumC50912Mu[]) A01.clone();
    }
}
