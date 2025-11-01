package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IzF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40039IzF implements AnonymousClass088 {
    public static final /* synthetic */ EnumC40039IzF[] A00;
    public static final EnumC40039IzF A01;
    public final String mValue = "ai_generated";

    static {
        EnumC40039IzF enumC40039IzF = new EnumC40039IzF();
        A01 = enumC40039IzF;
        A00 = new EnumC40039IzF[]{enumC40039IzF};
    }

    public static EnumC40039IzF valueOf(String str) {
        return (EnumC40039IzF) Enum.valueOf(EnumC40039IzF.class, str);
    }

    public static EnumC40039IzF[] values() {
        return (EnumC40039IzF[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
