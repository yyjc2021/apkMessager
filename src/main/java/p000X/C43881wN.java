package p000X;

/* renamed from: X.1wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43881wN implements InterfaceC93234Yj {
    public static final C43881wN A00 = new C43881wN();

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    @Override // p000X.InterfaceC93234Yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AEv(CharSequence charSequence, int i) {
        int i2 = 2;
        for (int i3 = 0; i3 < i && i2 == 2; i3++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i3));
            i2 = 1;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            i2 = 2;
                            break;
                    }
                } else {
                    i2 = 0;
                }
            }
        }
        return i2;
    }
}
