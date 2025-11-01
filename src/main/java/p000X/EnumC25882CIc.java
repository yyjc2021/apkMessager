package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25882CIc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25882CIc[] A01;
    public static final EnumC25882CIc A02;
    public static final EnumC25882CIc A03;

    static {
        EnumC25882CIc enumC25882CIc = new EnumC25882CIc("THREAD_VIEW", 0);
        A03 = enumC25882CIc;
        EnumC25882CIc enumC25882CIc2 = new EnumC25882CIc("HIGHLIGHTS_TAB", 1);
        A02 = enumC25882CIc2;
        EnumC25882CIc[] enumC25882CIcArr = {enumC25882CIc, enumC25882CIc2};
        A01 = enumC25882CIcArr;
        A00 = AbstractC269016z.A00(enumC25882CIcArr);
    }

    public EnumC25882CIc(String str, int i) {
    }

    public static EnumC25882CIc valueOf(String str) {
        return (EnumC25882CIc) Enum.valueOf(EnumC25882CIc.class, str);
    }

    public static EnumC25882CIc[] values() {
        return (EnumC25882CIc[]) A01.clone();
    }
}
