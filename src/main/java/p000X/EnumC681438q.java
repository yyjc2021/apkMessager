package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC681438q {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC681438q[] A01;
    public static final EnumC681438q A02;
    public static final EnumC681438q A03;
    public static final EnumC681438q A04;
    public static final EnumC681438q A05;
    public final long value;

    static {
        EnumC681438q enumC681438q = new EnumC681438q("DISCOVERABLE_PUBLIC_CHANNEL", 0, 34L);
        A03 = enumC681438q;
        EnumC681438q enumC681438q2 = new EnumC681438q("DISCOVERABLE_PUBLIC_BROADCAST_CHANNEL", 1, 35L);
        A02 = enumC681438q2;
        EnumC681438q enumC681438q3 = new EnumC681438q("DISCOVERABLE_PUBLIC_CHANNEL_V2", 2, 36L);
        A04 = enumC681438q3;
        EnumC681438q enumC681438q4 = new EnumC681438q("NON_CHANNEL_THREAD", 3, -1L);
        A05 = enumC681438q4;
        EnumC681438q[] enumC681438qArr = {enumC681438q, enumC681438q2, enumC681438q3, enumC681438q4};
        A01 = enumC681438qArr;
        A00 = AbstractC269016z.A00(enumC681438qArr);
    }

    public EnumC681438q(String str, int i, long j) {
        this.value = j;
    }

    public static EnumC681438q valueOf(String str) {
        return (EnumC681438q) Enum.valueOf(EnumC681438q.class, str);
    }

    public static EnumC681438q[] values() {
        return (EnumC681438q[]) A01.clone();
    }
}
