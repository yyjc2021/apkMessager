package p000X;

/* renamed from: X.Fmm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33272Fmm {
    public static final Long A00(String str) {
        Long lValueOf = null;
        if (str == null) {
            return null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (NumberFormatException e) {
            C18960nH.A0K("SpeakeasyLogger", "Failed to parse value into a long: %s", e, str);
            return lValueOf;
        }
    }
}
