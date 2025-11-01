package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC170457xd {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC170457xd[] A01;
    public static final EnumC170457xd A02;
    public static final EnumC170457xd A03;
    public static final EnumC170457xd A04;
    public final C2ON entryPoint;
    public final long loggingEntrypoint;
    public final EnumC170477xf sharingFeature;

    static {
        C2ON c2on = C2ON.A0G;
        EnumC170477xf enumC170477xf = EnumC170477xf.A09;
        EnumC170457xd enumC170457xd = new EnumC170457xd(c2on, enumC170477xf, "UNREAD_DIVIDER", 0, 2L);
        A04 = enumC170457xd;
        EnumC170457xd enumC170457xd2 = new EnumC170457xd(C2ON.A0F, enumC170477xf, "INBOX_TAG", 1, 10L);
        A02 = enumC170457xd2;
        EnumC170457xd enumC170457xd3 = new EnumC170457xd(C2ON.A0E, enumC170477xf, "IN_THREAD_PILL", 2, 4L);
        A03 = enumC170457xd3;
        EnumC170457xd[] enumC170457xdArr = {enumC170457xd, enumC170457xd2, enumC170457xd3};
        A01 = enumC170457xdArr;
        A00 = AbstractC269016z.A00(enumC170457xdArr);
    }

    public EnumC170457xd(C2ON c2on, EnumC170477xf enumC170477xf, String str, int i, long j) {
        this.entryPoint = c2on;
        this.sharingFeature = enumC170477xf;
        this.loggingEntrypoint = j;
    }

    public static EnumC170457xd valueOf(String str) {
        return (EnumC170457xd) Enum.valueOf(EnumC170457xd.class, str);
    }

    public static EnumC170457xd[] values() {
        return (EnumC170457xd[]) A01.clone();
    }
}
