package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Peo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52183Peo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52183Peo[] A01;
    public static final EnumC52183Peo A02;
    public static final EnumC52183Peo A03;
    public static final EnumC52183Peo A04;
    public static final EnumC52183Peo A05;
    public static final EnumC52183Peo A06;
    public static final EnumC52183Peo A07;
    public static final EnumC52183Peo A08;
    public static final EnumC52183Peo A09;

    static {
        EnumC52183Peo enumC52183Peo = new EnumC52183Peo("EN", 0);
        A03 = enumC52183Peo;
        EnumC52183Peo enumC52183Peo2 = new EnumC52183Peo("ES", 1);
        A04 = enumC52183Peo2;
        EnumC52183Peo enumC52183Peo3 = new EnumC52183Peo("FR", 2);
        A05 = enumC52183Peo3;
        EnumC52183Peo enumC52183Peo4 = new EnumC52183Peo("DE", 3);
        A02 = enumC52183Peo4;
        EnumC52183Peo enumC52183Peo5 = new EnumC52183Peo("HI", 4);
        A06 = enumC52183Peo5;
        EnumC52183Peo enumC52183Peo6 = new EnumC52183Peo("IT", 5);
        A07 = enumC52183Peo6;
        EnumC52183Peo enumC52183Peo7 = new EnumC52183Peo("PT", 6);
        A08 = enumC52183Peo7;
        EnumC52183Peo enumC52183Peo8 = new EnumC52183Peo("VI", 7);
        A09 = enumC52183Peo8;
        EnumC52183Peo[] enumC52183PeoArr = {enumC52183Peo, enumC52183Peo2, enumC52183Peo3, enumC52183Peo4, enumC52183Peo5, enumC52183Peo6, enumC52183Peo7, enumC52183Peo8};
        A01 = enumC52183PeoArr;
        A00 = AbstractC269016z.A00(enumC52183PeoArr);
    }

    public EnumC52183Peo(String str, int i) {
    }

    public static EnumC52183Peo valueOf(String str) {
        return (EnumC52183Peo) Enum.valueOf(EnumC52183Peo.class, str);
    }

    public static EnumC52183Peo[] values() {
        return (EnumC52183Peo[]) A01.clone();
    }
}
