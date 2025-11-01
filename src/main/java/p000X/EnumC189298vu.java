package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC189298vu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC189298vu[] A01;
    public static final EnumC189298vu A02;
    public static final EnumC189298vu A03;
    public static final EnumC189298vu A04;
    public static final EnumC189298vu A05;
    public static final EnumC189298vu A06;

    static {
        EnumC189298vu enumC189298vu = new EnumC189298vu("IFU", 0);
        A02 = enumC189298vu;
        EnumC189298vu enumC189298vu2 = new EnumC189298vu("TOFU", 1);
        A05 = enumC189298vu2;
        EnumC189298vu enumC189298vu3 = new EnumC189298vu("VDD", 2);
        A06 = enumC189298vu3;
        EnumC189298vu enumC189298vu4 = new EnumC189298vu("THREAD_VIEW_MSGR", 3);
        A04 = enumC189298vu4;
        EnumC189298vu enumC189298vu5 = new EnumC189298vu("NONE", 4);
        A03 = enumC189298vu5;
        EnumC189298vu[] enumC189298vuArr = {enumC189298vu, enumC189298vu2, enumC189298vu3, enumC189298vu4, enumC189298vu5};
        A01 = enumC189298vuArr;
        A00 = AbstractC269016z.A00(enumC189298vuArr);
    }

    public EnumC189298vu(String str, int i) {
    }

    public static EnumC189298vu valueOf(String str) {
        return (EnumC189298vu) Enum.valueOf(EnumC189298vu.class, str);
    }

    public static EnumC189298vu[] values() {
        return (EnumC189298vu[]) A01.clone();
    }
}
