package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.9Jh */
/* loaded from: classes5.dex */
public final class C195349Jh extends AbstractC88894Cm {
    public C41681s6 A00;
    public C196989Pr A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C196989Pr A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(MigColorScheme migColorScheme) {
        this.A01.A01 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2Q */
    public void A2L(CharSequence charSequence) {
        this.A01.A02 = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2R */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A03 = z;
    }
}
