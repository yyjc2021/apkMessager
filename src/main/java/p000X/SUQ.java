package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUQ[] A01;
    public static final SUQ A02;
    public static final SUQ A03;
    public static final SUQ A04;
    public static final SUQ A05;
    public static final SUQ A06;
    public static final SUQ A07;
    public static final SUQ A08;

    static {
        SUQ suq = new SUQ("Paragraph", 0);
        A04 = suq;
        SUQ suq2 = new SUQ("Span", 1);
        A05 = suq2;
        SUQ suq3 = new SUQ("VerbatimTts", 2);
        A08 = suq3;
        SUQ suq4 = new SUQ("Url", 3);
        A07 = suq4;
        SUQ suq5 = new SUQ("Link", 4);
        A03 = suq5;
        SUQ suq6 = new SUQ("Clickable", 5);
        A02 = suq6;
        SUQ suq7 = new SUQ("String", 6);
        A06 = suq7;
        SUQ[] suqArr = {suq, suq2, suq3, suq4, suq5, suq6, suq7};
        A01 = suqArr;
        A00 = AbstractC269016z.A00(suqArr);
    }

    public SUQ(String str, int i) {
    }

    public static SUQ valueOf(String str) {
        return (SUQ) Enum.valueOf(SUQ.class, str);
    }

    public static SUQ[] values() {
        return (SUQ[]) A01.clone();
    }
}
