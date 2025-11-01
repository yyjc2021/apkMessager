package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC65362xd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC65362xd[] A01;
    public static final EnumC65362xd A02;
    public static final EnumC65362xd A03;
    public final int priority;

    static {
        EnumC65362xd enumC65362xd = new EnumC65362xd("DISAPPEARING_MODE", 0, 1);
        A02 = enumC65362xd;
        EnumC65362xd enumC65362xd2 = new EnumC65362xd("SEARCH_IN_CHAT", 1, 2);
        A03 = enumC65362xd2;
        EnumC65362xd[] enumC65362xdArr = {enumC65362xd, enumC65362xd2};
        A01 = enumC65362xdArr;
        A00 = AbstractC269016z.A00(enumC65362xdArr);
    }

    public EnumC65362xd(String str, int i, int i2) {
        this.priority = i2;
    }

    public static EnumC65362xd valueOf(String str) {
        return (EnumC65362xd) Enum.valueOf(EnumC65362xd.class, str);
    }

    public static EnumC65362xd[] values() {
        return (EnumC65362xd[]) A01.clone();
    }
}
