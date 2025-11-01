package p000X;

/* renamed from: X.Fij, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33031Fij {
    public static final String A00(int i) {
        if (i == 0) {
            return "ALL";
        }
        if (i == 1) {
            return "MENTIONS_AND_REPLIES";
        }
        if (i == 2) {
            return "NONE";
        }
        if (i == 3) {
            return "SUGGESTED";
        }
        throw C18O.A0V("Invalid tag: ", i);
    }
}
