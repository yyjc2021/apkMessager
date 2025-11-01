package p000X;

import com.facebook.inspiration.capture.layout.model.InspirationLayoutModeState;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QYY {
    public Pg8 A00;
    public ImmutableList A01;
    public Set A02;

    public QYY(InspirationLayoutModeState inspirationLayoutModeState) {
        this.A02 = AnonymousClass001.A0x();
        C2N6.A06(inspirationLayoutModeState);
        if (inspirationLayoutModeState == null) {
            throw AnonymousClass001.A0R("mSectionMedia");
        }
        this.A01 = inspirationLayoutModeState.A01;
        this.A00 = inspirationLayoutModeState.A00;
        this.A02 = C18N.A0y(inspirationLayoutModeState.A02);
    }

    public void A00(Pg8 pg8) {
        this.A00 = pg8;
        C2N6.A07(pg8, "selectedLayoutConfiguration");
        if (this.A02.contains("selectedLayoutConfiguration")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A02);
        this.A02 = hashSetA0y;
        hashSetA0y.add("selectedLayoutConfiguration");
    }

    public QYY() {
        this.A02 = AnonymousClass001.A0x();
        this.A01 = ImmutableList.m410of();
    }
}
