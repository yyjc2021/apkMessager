package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39844Ivp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39844Ivp[] A01;
    public static final EnumC39844Ivp A02;
    public static final EnumC39844Ivp A03;
    public static final EnumC39844Ivp A04;
    public static final EnumC39844Ivp A05;
    public static final EnumC39844Ivp A06;
    public static final EnumC39844Ivp A07;
    public static final EnumC39844Ivp A08;
    public static final EnumC39844Ivp A09;
    public static final EnumC39844Ivp A0A;
    public static final EnumC39844Ivp A0B;
    public static final EnumC39844Ivp A0C;

    static {
        EnumC39844Ivp enumC39844Ivp = new EnumC39844Ivp("Text", 0);
        A0C = enumC39844Ivp;
        EnumC39844Ivp enumC39844Ivp2 = new EnumC39844Ivp("Number", 1);
        A08 = enumC39844Ivp2;
        EnumC39844Ivp enumC39844Ivp3 = new EnumC39844Ivp("Email", 2);
        A07 = enumC39844Ivp3;
        EnumC39844Ivp enumC39844Ivp4 = new EnumC39844Ivp("Phone", 3);
        A0B = enumC39844Ivp4;
        EnumC39844Ivp enumC39844Ivp5 = new EnumC39844Ivp("Password", 4);
        A0A = enumC39844Ivp5;
        EnumC39844Ivp enumC39844Ivp6 = new EnumC39844Ivp("Passcode", 5);
        A09 = enumC39844Ivp6;
        EnumC39844Ivp enumC39844Ivp7 = new EnumC39844Ivp("Amount", 6);
        A02 = enumC39844Ivp7;
        EnumC39844Ivp enumC39844Ivp8 = new EnumC39844Ivp("Date", 7);
        A06 = enumC39844Ivp8;
        EnumC39844Ivp enumC39844Ivp9 = new EnumC39844Ivp("CapWords", 8);
        A05 = enumC39844Ivp9;
        EnumC39844Ivp enumC39844Ivp10 = new EnumC39844Ivp("CapSentences", 9);
        A04 = enumC39844Ivp10;
        EnumC39844Ivp enumC39844Ivp11 = new EnumC39844Ivp("CapLetters", 10);
        A03 = enumC39844Ivp11;
        EnumC39844Ivp[] enumC39844IvpArr = {enumC39844Ivp, enumC39844Ivp2, enumC39844Ivp3, enumC39844Ivp4, enumC39844Ivp5, enumC39844Ivp6, enumC39844Ivp7, enumC39844Ivp8, enumC39844Ivp9, enumC39844Ivp10, enumC39844Ivp11, new EnumC39844Ivp("TextNoSuggestions", 11)};
        A01 = enumC39844IvpArr;
        A00 = AbstractC269016z.A00(enumC39844IvpArr);
    }

    public EnumC39844Ivp(String str, int i) {
    }

    public static EnumC39844Ivp valueOf(String str) {
        return (EnumC39844Ivp) Enum.valueOf(EnumC39844Ivp.class, str);
    }

    public static EnumC39844Ivp[] values() {
        return (EnumC39844Ivp[]) A01.clone();
    }
}
