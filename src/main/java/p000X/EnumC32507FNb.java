package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FNb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32507FNb implements AnonymousClass088 {
    public static final /* synthetic */ EnumC32507FNb[] A00;
    public static final EnumC32507FNb A01;
    public final String mValue = "thread_open";

    static {
        EnumC32507FNb enumC32507FNb = new EnumC32507FNb();
        A01 = enumC32507FNb;
        A00 = new EnumC32507FNb[]{enumC32507FNb};
    }

    public static EnumC32507FNb valueOf(String str) {
        return (EnumC32507FNb) Enum.valueOf(EnumC32507FNb.class, str);
    }

    public static EnumC32507FNb[] values() {
        return (EnumC32507FNb[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
