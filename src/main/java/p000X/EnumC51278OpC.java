package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.OpC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC51278OpC implements AnonymousClass088 {
    public static final /* synthetic */ EnumC51278OpC[] A00;
    public static final EnumC51278OpC A01;
    public final String mValue = "vpv_message_impression";

    static {
        EnumC51278OpC enumC51278OpC = new EnumC51278OpC();
        A01 = enumC51278OpC;
        A00 = new EnumC51278OpC[]{enumC51278OpC};
    }

    public static EnumC51278OpC valueOf(String str) {
        return (EnumC51278OpC) Enum.valueOf(EnumC51278OpC.class, str);
    }

    public static EnumC51278OpC[] values() {
        return (EnumC51278OpC[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
