package p000X;

/* renamed from: X.Ooa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC51253Ooa implements InterfaceC55761Ro5 {
    ACQUIRE(0),
    RELEASE(1),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51253Ooa(int i) {
        this.value = i;
    }

    public static EnumC51253Ooa forNumber(int i) {
        if (i == 0) {
            return ACQUIRE;
        }
        if (i != 1) {
            return null;
        }
        return RELEASE;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
