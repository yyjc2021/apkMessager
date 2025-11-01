package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC168787uq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC168787uq[] A01;
    public static final EnumC168787uq A02;
    public static final EnumC168787uq A03;
    public static final EnumC168787uq A04;

    static {
        EnumC168787uq enumC168787uq = new EnumC168787uq("NONE", 0);
        A04 = enumC168787uq;
        EnumC168787uq enumC168787uq2 = new EnumC168787uq("HOVER_LOCK", 1);
        A03 = enumC168787uq2;
        EnumC168787uq enumC168787uq3 = new EnumC168787uq("HOVER_CANCEL", 2);
        A02 = enumC168787uq3;
        EnumC168787uq[] enumC168787uqArr = {enumC168787uq, enumC168787uq2, enumC168787uq3};
        A01 = enumC168787uqArr;
        A00 = AbstractC269016z.A00(enumC168787uqArr);
    }

    public EnumC168787uq(String str, int i) {
    }

    public static EnumC168787uq valueOf(String str) {
        return (EnumC168787uq) Enum.valueOf(EnumC168787uq.class, str);
    }

    public static EnumC168787uq[] values() {
        return (EnumC168787uq[]) A01.clone();
    }
}
