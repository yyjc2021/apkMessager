package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC78943li {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC78943li[] A01;
    public static final EnumC78943li A02;
    public static final EnumC78943li A03;
    public static final EnumC78943li A04;
    public static final EnumC78943li A05;
    public final int variant;

    static {
        EnumC78943li enumC78943li = new EnumC78943li("NotEligible", 0, 0);
        A02 = enumC78943li;
        EnumC78943li enumC78943li2 = new EnumC78943li("Variant1QuickRelease", 1, 1);
        A03 = enumC78943li2;
        EnumC78943li enumC78943li3 = new EnumC78943li("Variant2MultiSoftBlock", 2, 2);
        A04 = enumC78943li3;
        EnumC78943li enumC78943li4 = new EnumC78943li("Variant3QuickReleaseWithFbContent", 3, 3);
        A05 = enumC78943li4;
        EnumC78943li[] enumC78943liArr = {enumC78943li, enumC78943li2, enumC78943li3, enumC78943li4};
        A01 = enumC78943liArr;
        A00 = AbstractC269016z.A00(enumC78943liArr);
    }

    public EnumC78943li(String str, int i, int i2) {
        this.variant = i2;
    }

    public static EnumC78943li valueOf(String str) {
        return (EnumC78943li) Enum.valueOf(EnumC78943li.class, str);
    }

    public static EnumC78943li[] values() {
        return (EnumC78943li[]) A01.clone();
    }
}
