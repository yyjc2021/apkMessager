package p000X;

import android.graphics.drawable.Drawable;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZO extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25328Buq A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A1Q(Drawable drawable) {
        this.A01.A02 = drawable;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A1a(C89744Gn c89744Gn) {
        this.A01.A04 = c89744Gn;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A28(String str) {
        this.A01.A06 = str;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2L(CharSequence charSequence) {
        this.A01.A05 = charSequence;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }
}
