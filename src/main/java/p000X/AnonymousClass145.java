package p000X;

import android.text.TextUtils;
import java.util.EnumSet;

/* renamed from: X.145, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass145 {
    public final /* synthetic */ C14F A00;

    public AnonymousClass145(C14F c14f) {
        this.A00 = c14f;
    }

    public void A00(int i) {
        if (i >= 0) {
            C14F c14f = this.A00;
            EnumSet enumSet = C14F.A0h;
            ((AnonymousClass123) c14f.A0B.A05(AnonymousClass124.class)).A03(new String[]{c14f.A0f, "m", "r", "b"}, i);
        }
    }

    public void A01(int i) {
        if (i >= 0) {
            C14F c14f = this.A00;
            EnumSet enumSet = C14F.A0h;
            ((AnonymousClass123) c14f.A0B.A05(AnonymousClass124.class)).A03(new String[]{c14f.A0f, "m", MDp.__redex_internal_original_name, "b"}, i);
        }
    }

    public void A02(String str, int i) {
        C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        ((AnonymousClass123) c14f.A0B.A05(AnonymousClass124.class)).A03(new String[]{c14f.A0f, "m", MDp.__redex_internal_original_name, "c"}, 1L);
        C0EU.A02.A00(i, true);
        C13H c13h = c14f.A0c;
        if (c13h != null) {
            c13h.A02.A0N.Cqa(i, str, true);
        }
    }

    public void A03(String str, String str2, int i) {
        C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        C255811u c255811u = c14f.A0B;
        ((AnonymousClass123) c255811u.A05(AnonymousClass124.class)).A03(new String[]{c14f.A0f, "m", "r", "c"}, 1L);
        C0EU.A02.A00(i, false);
        c255811u.A06(str, str2, c14f.A0f, true);
        c14f.A08.A00();
        C13H c13h = c14f.A0c;
        if (c13h != null) {
            if (!TextUtils.isEmpty(str2)) {
                str = str2;
            }
            c13h.A02.A0N.Cqa(i, str, false);
        }
    }
}
