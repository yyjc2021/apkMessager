package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.ArH */
/* loaded from: classes6.dex */
public final class C22765ArH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22766ArI A01;
    public final BitSet A02;
    public final String[] A03;

    public C22765ArH(C41681s6 c41681s6, C22766ArI c22766ArI) {
        super(c22766ArI, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c22766ArI;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static C22766ArI A06(View.OnClickListener onClickListener, C22765ArH c22765ArH) {
        c22765ArH.A2Q(onClickListener);
        return c22765ArH.A2N();
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O */
    public C22766ArI A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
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
