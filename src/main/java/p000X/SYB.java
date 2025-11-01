package p000X;

/* loaded from: classes11.dex */
public enum SYB implements InterfaceC24470xs {
    OneToOne(1),
    Group(2),
    CommunityChannel(3);

    public final int value;

    SYB(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
