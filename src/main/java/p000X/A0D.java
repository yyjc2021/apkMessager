package p000X;

import java.util.Set;

/* loaded from: classes5.dex */
public abstract class A0D {
    public static final Set A01 = AbstractC23750vr.A07(5, 7);
    public static final Set A00 = AbstractC23750vr.A07(AbstractC165637oT.A1b(4));

    public static final String A00(Integer num, String str) {
        if (C24750yX.A04("AI_GENERATED_CONTENT").equals(str)) {
            return "media_label";
        }
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 5) {
            return "post_cover";
        }
        if (iIntValue == 7) {
            return "warning_screens";
        }
        if (iIntValue == 4) {
            return "media_label";
        }
        if (iIntValue == 6) {
            return "post_label";
        }
        return null;
    }
}
