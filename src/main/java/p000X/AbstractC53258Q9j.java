package p000X;

/* renamed from: X.Q9j, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53258Q9j {
    public static final boolean A00(CKN ckn) {
        if (ckn == null) {
            return false;
        }
        switch (ckn.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 7:
                return false;
            case 3:
            case 5:
            case 6:
                return true;
            default:
                throw C18N.A16();
        }
    }
}
