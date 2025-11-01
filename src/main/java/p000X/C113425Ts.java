package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.5Ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C113425Ts extends AbstractC88894Cm {
    public C41681s6 A00;
    public C113415Tr A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C113415Tr A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A05 = super.A02.A0C(i);
    }

    public void A2Q(int i) {
        this.A01.A07 = super.A02.A0C(i);
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A04 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(CharSequence charSequence) {
        this.A01.A07 = charSequence;
        this.A02.set(1);
    }
}
