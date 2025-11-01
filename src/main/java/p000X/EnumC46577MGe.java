package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MGe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class EnumC46577MGe {
    public static final /* synthetic */ EnumC46577MGe[] A00;
    public static final EnumC46577MGe A01;
    public static final EnumC46577MGe A02;
    public static final EnumC46577MGe A03;
    public static final EnumC46577MGe A04;
    public static final EnumC46577MGe A05;
    public static final EnumC46577MGe A06;
    public static final EnumC46577MGe A07;
    public static final EnumC46577MGe A08;
    public static final EnumC46577MGe A09;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC46577MGe EF93;

    static {
        EnumC46577MGe enumC46577MGe = new EnumC46577MGe("NUX", 0);
        A06 = enumC46577MGe;
        EnumC46577MGe enumC46577MGe2 = new EnumC46577MGe("CREATE", 1);
        A02 = enumC46577MGe2;
        EnumC46577MGe enumC46577MGe3 = new EnumC46577MGe("VERIFY", 2);
        A08 = enumC46577MGe3;
        EnumC46577MGe enumC46577MGe4 = new EnumC46577MGe("CHANGE", 3);
        A01 = enumC46577MGe4;
        EnumC46577MGe enumC46577MGe5 = new EnumC46577MGe("DELETE", 4);
        A03 = enumC46577MGe5;
        EnumC46577MGe enumC46577MGe6 = new EnumC46577MGe("DELETE_WITH_PASSWORD", 5);
        A04 = enumC46577MGe6;
        EnumC46577MGe enumC46577MGe7 = new EnumC46577MGe("RESET", 6);
        A07 = enumC46577MGe7;
        EnumC46577MGe enumC46577MGe8 = new EnumC46577MGe("FORGOT", 7);
        A05 = enumC46577MGe8;
        EnumC46577MGe enumC46577MGe9 = new EnumC46577MGe("VERIFY_ENABLED_PIN", 8);
        A09 = enumC46577MGe9;
        A00 = new EnumC46577MGe[]{enumC46577MGe, enumC46577MGe2, enumC46577MGe3, enumC46577MGe4, enumC46577MGe5, enumC46577MGe6, enumC46577MGe7, enumC46577MGe8, enumC46577MGe9, new C46323Lwj()};
    }

    public EnumC46577MGe(String str, int i) {
    }

    public static EnumC46577MGe valueOf(String str) {
        return (EnumC46577MGe) Enum.valueOf(EnumC46577MGe.class, str);
    }

    public static EnumC46577MGe[] values() {
        return (EnumC46577MGe[]) A00.clone();
    }
}
