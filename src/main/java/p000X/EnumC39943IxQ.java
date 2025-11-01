package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39943IxQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39943IxQ[] A01;
    public static final EnumC39943IxQ A02;
    public static final EnumC39943IxQ A03;
    public static final EnumC39943IxQ A04;
    public final EnumC41571rt backgroundColor;
    public final EnumC41571rt foregroundColor;
    public final EnumC41571rt labelColor;
    public final EnumC39824IvV parentContentType;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A1b;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A1e;
        EnumC41571rt enumC41571rt3 = EnumC41571rt.A20;
        EnumC39824IvV enumC39824IvV = EnumC39824IvV.A07;
        EnumC39943IxQ enumC39943IxQ = new EnumC39943IxQ(enumC41571rt, enumC41571rt2, enumC41571rt3, enumC39824IvV, "PRIMARY", 0);
        A03 = enumC39943IxQ;
        EnumC39943IxQ enumC39943IxQ2 = new EnumC39943IxQ(EnumC41571rt.A1x, enumC41571rt2, enumC41571rt3, enumC39824IvV, "SECONDARY", 1);
        A04 = enumC39943IxQ2;
        EnumC39943IxQ enumC39943IxQ3 = new EnumC39943IxQ(EnumC41571rt.A1j, EnumC41571rt.A1i, EnumC41571rt.A22, EnumC39824IvV.A03, "ON_MEDIA", 2);
        A02 = enumC39943IxQ3;
        EnumC39943IxQ[] enumC39943IxQArr = {enumC39943IxQ, enumC39943IxQ2, enumC39943IxQ3, new EnumC39943IxQ(EnumC41571rt.A1h, EnumC41571rt.A1g, EnumC41571rt.A21, EnumC39824IvV.A02, "ON_COLOR", 3)};
        A01 = enumC39943IxQArr;
        A00 = AbstractC269016z.A00(enumC39943IxQArr);
    }

    public EnumC39943IxQ(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, EnumC41571rt enumC41571rt3, EnumC39824IvV enumC39824IvV, String str, int i) {
        this.foregroundColor = enumC41571rt;
        this.backgroundColor = enumC41571rt2;
        this.labelColor = enumC41571rt3;
        this.parentContentType = enumC39824IvV;
    }

    public static EnumC39943IxQ valueOf(String str) {
        return (EnumC39943IxQ) Enum.valueOf(EnumC39943IxQ.class, str);
    }

    public static EnumC39943IxQ[] values() {
        return (EnumC39943IxQ[]) A01.clone();
    }
}
