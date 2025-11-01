package p000X;

import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.informationalmessagebottomsheet.C0197xfb783ffb;
import java.util.Map;
import kotlinx.serialization.Serializable;

@Serializable
/* renamed from: X.Erh */
/* loaded from: classes7.dex */
public final class C31742Erh extends C0JW {
    public static final C47R[] A04;
    public static final C0197xfb783ffb Companion = new C0197xfb783ffb();
    public float A00;
    public String A01;
    public String A02;
    public Map A03;

    static {
        C5IV c5iv = C5IV.A01;
        A04 = new C47R[]{null, null, null, new C111075It(c5iv, c5iv)};
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ActionContentBlob(bottom_sheet_pct_height=");
        sbA0k.append(this.A00);
        sbA0k.append(", content_type=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC22351AkC.A00(219));
        sbA0k.append(this.A02);
        sbA0k.append(", extra_data=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
