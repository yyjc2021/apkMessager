package p000X;

import com.facebook.inspiration.model.InspirationFontModel;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QYZ {
    public InspirationFont A00;
    public ImmutableList A01;
    public Set A02;

    public QYZ(InspirationFontModel inspirationFontModel) {
        this.A02 = AnonymousClass001.A0x();
        C2N6.A06(inspirationFontModel);
        if (inspirationFontModel == null) {
            throw AnonymousClass001.A0R("mCustomFonts");
        }
        this.A01 = inspirationFontModel.A01;
        this.A00 = inspirationFontModel.A00;
        this.A02 = C18N.A0y(inspirationFontModel.A02);
    }

    public void A00(InspirationFont inspirationFont) {
        this.A00 = inspirationFont;
        C2N6.A07(inspirationFont, "selectedFont");
        if (this.A02.contains("selectedFont")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A02);
        this.A02 = hashSetA0y;
        hashSetA0y.add("selectedFont");
    }

    public QYZ() {
        this.A02 = AnonymousClass001.A0x();
        this.A01 = ImmutableList.m410of();
    }
}
