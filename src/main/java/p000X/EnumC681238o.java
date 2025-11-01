package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC681238o {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC681238o[] A01;
    public static final EnumC681238o A02;
    public static final EnumC681238o A03;
    public static final EnumC681238o A04;
    public final long value;

    static {
        EnumC681238o enumC681238o = new EnumC681238o("NONE", 0, 0L);
        A03 = enumC681238o;
        EnumC681238o enumC681238o2 = new EnumC681238o("INBOX_ENTER", 1, 1L);
        A02 = enumC681238o2;
        EnumC681238o enumC681238o3 = new EnumC681238o("THREAD_ENTER", 2, 2L);
        A04 = enumC681238o3;
        EnumC681238o[] enumC681238oArr = {enumC681238o, enumC681238o2, enumC681238o3};
        A01 = enumC681238oArr;
        A00 = AbstractC269016z.A00(enumC681238oArr);
    }

    public EnumC681238o(String str, int i, long j) {
        this.value = j;
    }

    public static EnumC681238o valueOf(String str) {
        return (EnumC681238o) Enum.valueOf(EnumC681238o.class, str);
    }

    public static EnumC681238o[] values() {
        return (EnumC681238o[]) A01.clone();
    }
}
