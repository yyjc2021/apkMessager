package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.81a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC1720081a implements InterfaceC22144AgU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1720081a[] A01;
    public static final EnumC1720081a A02;
    public static final EnumC1720081a A03;
    public static final EnumC1720081a A04;
    public static final EnumC1720081a A05;
    public static final EnumC1720081a A06;
    public static final EnumC1720081a A07;
    public static final EnumC1720081a A08;
    public static final EnumC1720081a A09;
    public static final EnumC1720081a A0A;
    public static final EnumC1720081a A0B;
    public final String soundName;
    public final float volume;

    static {
        EnumC1720081a enumC1720081a = new EnumC1720081a("INCOMING_HOT_LIKE_SMALL_MESSAGE", "incoming_hot_like_small_message", 0.3f, 0);
        A04 = enumC1720081a;
        EnumC1720081a enumC1720081a2 = new EnumC1720081a("INCOMING_HOT_LIKE_MEDIUM_MESSAGE", "incoming_hot_like_medium_message", 1.0f, 1);
        A03 = enumC1720081a2;
        EnumC1720081a enumC1720081a3 = new EnumC1720081a("INCOMING_HOT_LIKE_LARGE_MESSAGE", "incoming_hot_like_large_message", 1.0f, 2);
        A02 = enumC1720081a3;
        EnumC1720081a enumC1720081a4 = new EnumC1720081a("INCOMING_LIKE_MESSAGE", "incoming_like_message", 1.0f, 3);
        A05 = enumC1720081a4;
        EnumC1720081a enumC1720081a5 = new EnumC1720081a("INCOMING_STICKER_MESSAGE", "incoming_sticker_message", 1.0f, 4);
        A06 = enumC1720081a5;
        EnumC1720081a enumC1720081a6 = new EnumC1720081a("SENT", "sent", 1.0f, 5);
        A0A = enumC1720081a6;
        EnumC1720081a enumC1720081a7 = new EnumC1720081a("SEEN", "seen", 1.0f, 6);
        A09 = enumC1720081a7;
        EnumC1720081a enumC1720081a8 = new EnumC1720081a("TYPING", "typing", 1.0f, 7);
        A0B = enumC1720081a8;
        EnumC1720081a enumC1720081a9 = new EnumC1720081a("REACTIONS_REVEAL", "reactions_reveal", 0.3f, 8);
        A07 = enumC1720081a9;
        EnumC1720081a enumC1720081a10 = new EnumC1720081a("REACTIONS_SELECT", "reactions_select", 0.5f, 9);
        A08 = enumC1720081a10;
        EnumC1720081a[] enumC1720081aArr = {enumC1720081a, enumC1720081a2, enumC1720081a3, enumC1720081a4, enumC1720081a5, enumC1720081a6, enumC1720081a7, enumC1720081a8, enumC1720081a9, enumC1720081a10};
        A01 = enumC1720081aArr;
        A00 = AbstractC269016z.A00(enumC1720081aArr);
    }

    public EnumC1720081a(String str, String str2, float f, int i) {
        this.soundName = str2;
        this.volume = f;
    }

    public static EnumC1720081a valueOf(String str) {
        return (EnumC1720081a) Enum.valueOf(EnumC1720081a.class, str);
    }

    public static EnumC1720081a[] values() {
        return (EnumC1720081a[]) A01.clone();
    }

    @Override // p000X.InterfaceC22144AgU
    public String BEn() {
        return this.soundName;
    }

    @Override // p000X.InterfaceC22144AgU
    public float BOO() {
        return this.volume;
    }
}
