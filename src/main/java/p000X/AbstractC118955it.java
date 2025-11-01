package p000X;

import android.net.Uri;

/* renamed from: X.5it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC118955it {
    public static final C28051Cd A00 = C18O.A0K(C1DM.A2X, "proactive_warning/");

    public static final C28051Cd A00(String str, String str2, int i) {
        C4JC c4jcA06 = A00.A06(str).A06(AbstractC10760Rg.A0N(Uri.encode(str2), '/')).A06(AbstractC10760Rg.A08('/', i)).A06("/dismissed");
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28051Cd A01(String str, String str2, int i) {
        C4JC c4jcA06 = A00.A06(str).A06(AbstractC10760Rg.A0N(Uri.encode(str2), '/')).A06(AbstractC10760Rg.A08('/', i)).A06("/dismissedtime");
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }
}
