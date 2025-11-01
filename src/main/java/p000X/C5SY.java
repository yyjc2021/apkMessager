package p000X;

/* renamed from: X.5SY, reason: invalid class name */
/* loaded from: classes4.dex */
public enum C5SY implements InterfaceC24470xs {
    ADMIN(1),
    THREAD_CREATOR(2),
    SUPER_ADMIN(3),
    MODERATOR(4),
    COLLABORATOR(5),
    CHAT_CAPTAIN(6),
    ADMIN_VIA_PAGE(7),
    MARKETPLACE_BUYER(8),
    MARKETPLACE_SELLER(9);

    public final int value;

    C5SY(int i) {
        this.value = i;
    }

    public static C5SY A00(int i) {
        switch (i) {
            case 1:
                return ADMIN;
            case 2:
                return THREAD_CREATOR;
            case 3:
                return SUPER_ADMIN;
            case 4:
                return MODERATOR;
            case 5:
                return COLLABORATOR;
            case 6:
                return CHAT_CAPTAIN;
            case 7:
                return ADMIN_VIA_PAGE;
            case 8:
                return MARKETPLACE_BUYER;
            case 9:
                return MARKETPLACE_SELLER;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
