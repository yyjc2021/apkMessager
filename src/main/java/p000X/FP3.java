package p000X;

/* loaded from: classes7.dex */
public enum FP3 implements InterfaceC24470xs {
    EMAIL_SHARED_IN_THREAD(0),
    PHONE_NUMBER_SHARED_IN_THREAD(1);

    public final int value;

    FP3(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
