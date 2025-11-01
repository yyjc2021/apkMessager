package p000X;

import java.util.Set;

/* renamed from: X.N8w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48529N8w {
    public static final Set A00 = AbstractC23750vr.A07('*', '_', '~', '`');

    public static final boolean A00(char c) {
        switch (Character.getType(c)) {
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 27:
            case 29:
            case 30:
                return true;
            case 26:
            case 28:
            default:
                return false;
        }
    }
}
