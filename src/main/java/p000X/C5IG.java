package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5IG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5IG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C5IG[] A01;
    public static final C5IG A02;
    public static final C5IG A03;
    public static final C5IG A04;
    public static final C5IG A05;
    public final char begin;
    public final char end;

    static {
        C5IG c5ig = new C5IG("OBJ", '{', '}', 0);
        A04 = c5ig;
        C5IG c5ig2 = new C5IG("LIST", '[', ']', 1);
        A02 = c5ig2;
        C5IG c5ig3 = new C5IG("MAP", '{', '}', 2);
        A03 = c5ig3;
        C5IG c5ig4 = new C5IG("POLY_OBJ", '[', ']', 3);
        A05 = c5ig4;
        C5IG[] c5igArr = {c5ig, c5ig2, c5ig3, c5ig4};
        A01 = c5igArr;
        A00 = AbstractC269016z.A00(c5igArr);
    }

    public C5IG(String str, char c, char c2, int i) {
        this.begin = c;
        this.end = c2;
    }

    public static C5IG valueOf(String str) {
        return (C5IG) Enum.valueOf(C5IG.class, str);
    }

    public static C5IG[] values() {
        return (C5IG[]) A01.clone();
    }
}
