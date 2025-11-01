package p000X;

/* loaded from: classes7.dex */
public enum FPS implements InterfaceC24470xs {
    NO_INTEGRATION(0),
    DISCOVERED_THIRD_PARTY_PLATFORM(1),
    UNDISCOVERED_THIRD_PARTY_PLATFORM(2);

    public final int value;

    FPS(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
