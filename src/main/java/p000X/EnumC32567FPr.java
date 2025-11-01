package p000X;

/* renamed from: X.FPr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32567FPr implements InterfaceC24470xs {
    UNKNOWN_DIRECTIVE_TYPE(0),
    ADD_ACTIONS(1),
    CLEAR_ACTIONS(2),
    ADD_RANGES(3),
    INVOKE_NATIVE_AGENT(4),
    MUTATE_FLOW_STATE(5);

    public final int value;

    EnumC32567FPr(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
