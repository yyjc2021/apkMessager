package p000X;

import android.net.Uri;
import com.mapbox.mapboxsdk.style.layers.Property;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.7as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157937as {
    public static final C157937as A00 = new C157937as();

    public final C194969Hl A00(C153517Fq c153517Fq) {
        String strA0X;
        C7A9 c7a9A0H = AbstractC93764aE.A0H(c153517Fq, C153507Fp.class, "latex_image");
        Uri uriA04 = null;
        if (c7a9A0H != null && (strA0X = AbstractC93764aE.A0X(c7a9A0H, C272118f.A01(284))) != null) {
            try {
                uriA04 = C0C4.A04(strA0X);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        String strA0B = c153517Fq.A0B("latex_expression");
        C7A9 c7a9A0H2 = AbstractC93764aE.A0H(c153517Fq, C153507Fp.class, "latex_image");
        Integer numA0X = c7a9A0H2 != null ? AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_HEIGHT, c7a9A0H2.A00) : null;
        AbstractC187648sH abstractC187648sHA02 = c153517Fq.A02(C153507Fp.class, "latex_image");
        Integer numA0X2 = abstractC187648sHA02 != null ? AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_WIDTH, new C7A9(abstractC187648sHA02.A00).A00) : null;
        JSONObject jSONObject = c153517Fq.A00;
        Long lA0Z = AbstractC93744aC.A0Z("attachment_fbid", jSONObject);
        Float fA0U = AbstractC93744aC.A0U("font_height", jSONObject);
        Float fA0U2 = AbstractC93744aC.A0U("padding", jSONObject);
        C40344JAn c40344JAn = new C40344JAn();
        c40344JAn.A06 = "MsgrRichResponseBlockLatexComponent";
        c40344JAn.A07 = strA0B;
        c40344JAn.A00 = uriA04;
        c40344JAn.A03 = numA0X;
        c40344JAn.A04 = numA0X2;
        c40344JAn.A05 = lA0Z;
        c40344JAn.A01 = fA0U;
        c40344JAn.A02 = fA0U2;
        J94 j94 = new J94();
        j94.A00 = c40344JAn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C194969Hl(j94, 0);
    }
}
