package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC198509Zh implements InterfaceC22275Aiv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC198509Zh[] A01;

    /* renamed from: id */
    public final int f705id = 1;
    public final String _name = "voice_recording";
    public final int iconDrawable = -1;

    static {
        EnumC198509Zh[] enumC198509ZhArr = {new EnumC198509Zh()};
        A01 = enumC198509ZhArr;
        A00 = AbstractC269016z.A00(enumC198509ZhArr);
    }

    public static EnumC198509Zh valueOf(String str) {
        return (EnumC198509Zh) Enum.valueOf(EnumC198509Zh.class, str);
    }

    public static EnumC198509Zh[] values() {
        return (EnumC198509Zh[]) A01.clone();
    }

    @Override // p000X.InterfaceC22275Aiv
    public int As4() {
        return this.iconDrawable;
    }
}
