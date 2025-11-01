package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class EnumC38061kp {
    public static final /* synthetic */ EnumC38061kp[] A00;
    public static final EnumC38061kp A01;
    public static final EnumC38061kp A02;
    public static final EnumC38061kp A03;

    static {
        EnumC38061kp enumC38061kp = new EnumC38061kp() { // from class: X.1kq
            @Override // p000X.EnumC38061kp
            public boolean A00(boolean z) {
                return !z;
            }
        };
        A01 = enumC38061kp;
        EnumC38061kp enumC38061kp2 = new EnumC38061kp() { // from class: X.1kr
        };
        A03 = enumC38061kp2;
        EnumC38061kp enumC38061kp3 = new EnumC38061kp() { // from class: X.1ks
        };
        A02 = enumC38061kp3;
        A00 = new EnumC38061kp[]{enumC38061kp, enumC38061kp2, enumC38061kp3};
    }

    public EnumC38061kp(String str, int i) {
    }

    public static EnumC38061kp valueOf(String str) {
        return (EnumC38061kp) Enum.valueOf(EnumC38061kp.class, str);
    }

    public static EnumC38061kp[] values() {
        return (EnumC38061kp[]) A00.clone();
    }

    public boolean A00(boolean z) {
        return !(this instanceof C38091ks);
    }
}
