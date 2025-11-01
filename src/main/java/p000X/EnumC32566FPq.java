package p000X;

/* renamed from: X.FPq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32566FPq implements InterfaceC24470xs {
    IRIS(0),
    DIRECT_MQTT(1),
    PYLON(2),
    PUSH(3),
    RTI_CALLBACKS(4);

    public final int value;

    EnumC32566FPq(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
