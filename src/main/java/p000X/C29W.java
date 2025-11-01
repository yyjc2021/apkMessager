package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.29W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C29W {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C29W[] A01;
    public static final C29W A02;
    public static final C29W A03;
    public static final C29W A04;
    public static final C29W A05;
    public static final C29W A06;
    public static final C29W A07;
    public static final C29W A08;

    static {
        C29W c29w = new C29W("TEXT_START", 0);
        A08 = c29w;
        C29W c29w2 = new C29W("TEXT_END", 1);
        A07 = c29w2;
        C29W c29w3 = new C29W("CENTER", 2);
        A02 = c29w3;
        C29W c29w4 = new C29W("LAYOUT_START", 3);
        A04 = c29w4;
        C29W c29w5 = new C29W("LAYOUT_END", 4);
        A03 = c29w5;
        C29W c29w6 = new C29W("LEFT", 5);
        A05 = c29w6;
        C29W c29w7 = new C29W("RIGHT", 6);
        A06 = c29w7;
        C29W[] c29wArr = {c29w, c29w2, c29w3, c29w4, c29w5, c29w6, c29w7};
        A01 = c29wArr;
        A00 = AbstractC269016z.A00(c29wArr);
    }

    public C29W(String str, int i) {
    }

    public static C29W valueOf(String str) {
        return (C29W) Enum.valueOf(C29W.class, str);
    }

    public static C29W[] values() {
        return (C29W[]) A01.clone();
    }
}
