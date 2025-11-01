package p000X;

/* renamed from: X.9Zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public enum EnumC198559Zm implements InterfaceC24470xs {
    IDLE(0),
    TYPING(1),
    LLM_STREAMING(2),
    LLM_DONE(3),
    OVERALL_DONE(4),
    SEARCHING(5),
    IMAGINING(6);

    public final int value;

    EnumC198559Zm(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
