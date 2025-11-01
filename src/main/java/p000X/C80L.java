package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.80L, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C80L {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C80L[] A01;
    public static final C80L A02;
    public static final C80L A03;
    public static final C80L A04;
    public static final C80L A05;
    public static final C80L A06;
    public static final C80L A07;
    public static final C80L A08;

    static {
        C80L c80l = new C80L("TEXT", 0);
        A08 = c80l;
        C80L c80l2 = new C80L("AUDIO", 1);
        A03 = c80l2;
        C80L c80l3 = new C80L("CAMERA", 2);
        A04 = c80l3;
        C80L c80l4 = new C80L("GALLERY", 3);
        A05 = c80l4;
        C80L c80l5 = new C80L("STICKER", 4);
        A07 = c80l5;
        C80L c80l6 = new C80L("GIF", 5);
        A06 = c80l6;
        C80L c80l7 = new C80L("ATTACHMENT_PREVIEW", 6);
        A02 = c80l7;
        C80L[] c80lArr = {c80l, c80l2, c80l3, c80l4, c80l5, c80l6, c80l7};
        A01 = c80lArr;
        A00 = AbstractC269016z.A00(c80lArr);
    }

    public C80L(String str, int i) {
    }

    public static C80L valueOf(String str) {
        return (C80L) Enum.valueOf(C80L.class, str);
    }

    @NeverInline
    public static C80L[] values() {
        return (C80L[]) A01.clone();
    }
}
