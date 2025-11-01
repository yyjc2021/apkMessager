package p000X;

/* renamed from: X.FPo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32564FPo implements InterfaceC24470xs {
    ACTION_INVALID(0),
    ACTION_ARCHIVED(1),
    ACTION_UNARCHIVED(2),
    ACTION_PAGE_FOLLOWUP(3),
    ACTION_PAGE_FOLLOWUP_REMOVE(4);

    public final int value;

    EnumC32564FPo(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
