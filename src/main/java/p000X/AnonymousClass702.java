package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.702, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass702 {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ AnonymousClass702[] A02;
    public static final AnonymousClass702 A03;
    public static final AnonymousClass702 A04;
    public final EnumC34141dR migButtonIconName;
    public final EnumC34131dQ migIconName;
    public final EnumC34131dQ migOutlineIconName;

    static {
        AnonymousClass702 anonymousClass702 = new AnonymousClass702(EnumC34141dR.A0Q, EnumC34131dQ.A0t, EnumC34131dQ.A0u, "AVATARS", 0);
        A04 = anonymousClass702;
        AnonymousClass702 anonymousClass7022 = new AnonymousClass702(EnumC34141dR.A0P, EnumC34131dQ.A0s, EnumC34131dQ.A0v, "AVATAR", 1);
        A03 = anonymousClass7022;
        AnonymousClass702[] anonymousClass702Arr = {anonymousClass702, anonymousClass7022};
        A02 = anonymousClass702Arr;
        A01 = AbstractC269016z.A00(anonymousClass702Arr);
        A00 = AnonymousClass016.A01(AnonymousClass703.A00);
    }

    public AnonymousClass702(EnumC34141dR enumC34141dR, EnumC34131dQ enumC34131dQ, EnumC34131dQ enumC34131dQ2, String str, int i) {
        this.migIconName = enumC34131dQ;
        this.migOutlineIconName = enumC34131dQ2;
        this.migButtonIconName = enumC34141dR;
    }

    public static AnonymousClass702 valueOf(String str) {
        return (AnonymousClass702) Enum.valueOf(AnonymousClass702.class, str);
    }

    public static AnonymousClass702[] values() {
        return (AnonymousClass702[]) A02.clone();
    }
}
