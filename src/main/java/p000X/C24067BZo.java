package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.BZo */
/* loaded from: classes6.dex */
public final class C24067BZo extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25457Bwv A01;
    public BitSet A02;
    public String[] A03;

    public static C25457Bwv A06(View.OnClickListener onClickListener, C24067BZo c24067BZo) {
        c24067BZo.A2Q(onClickListener);
        return c24067BZo.A2N();
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O */
    public C25457Bwv A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A08 = AbstractC22352AkD.A0p(this, i);
        this.A02.set(1);
    }

    public void A2Q(View.OnClickListener onClickListener) {
        this.A01.A01 = onClickListener;
    }

    @NeverInline
    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A06 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2S */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A07 = charSequence;
    }

    @NeverInline
    public void A2T(CharSequence charSequence) {
        this.A01.A08 = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2U */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A09 = z;
    }
}
