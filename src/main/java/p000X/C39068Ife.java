package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Ife, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39068Ife extends C39071Ifh {
    public ImmutableList A00;
    public boolean A01;

    @Override // p000X.C39071Ifh, p000X.AbstractC39072Ifi
    public boolean A02() {
        return super.A02() || !A07().isEmpty();
    }

    public ImmutableList A07() {
        return ImmutableList.copyOf(AbstractC53412Zr.A01(new KJ7(this, 13), A05()));
    }

    public void A08(int i) {
        super.A06(AbstractC29311Iu.A00(new KJ9(this, i), ImmutableList.copyOf((Collection) this.A00).iterator()), 0);
    }
}
