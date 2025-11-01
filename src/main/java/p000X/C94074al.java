package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.4al */
/* loaded from: classes4.dex */
public final class C94074al extends AbstractC88894Cm {
    public C41681s6 A00;
    public C94064ak A01;
    public final BitSet A02;
    public final String[] A03;

    public C94074al(C41681s6 c41681s6, C94064ak c94064ak) {
        super(c94064ak, c41681s6, 0, 0);
        this.A03 = new String[]{"backgroundProp", "fbUserSession", "text", "textColor"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c94064ak;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C94064ak A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P() {
        this.A01.A03 = super.A02.A05(C01882._name_removed__res_0x7f19000e);
    }

    @NeverInline
    public void A2Q() {
        this.A01.A08 = super.A02.A01(20.0f);
    }

    public void A2R(float f) {
        this.A01.A02 = super.A02.A01(f);
    }

    public void A2S(float f) {
        this.A01.A03 = super.A02.A01(f);
    }

    public void A2T(float f) {
        this.A01.A04 = super.A02.A01(f);
    }

    public void A2U(int i) {
        this.A01.A0B = super.A02.A00.getDrawable(i);
        this.A02.set(0);
    }

    public void A2V(int i) {
        this.A01.A02 = super.A02.A05(i);
    }

    public void A2W(int i) {
        this.A01.A09 = i;
        this.A02.set(3);
    }

    public void A2X(Drawable drawable) {
        this.A01.A0B = drawable;
        this.A02.set(0);
    }

    public void A2Y(FbUserSession fbUserSession) {
        this.A01.A0F = fbUserSession;
        this.A02.set(1);
    }

    public void A2Z(C2IH c2ih) {
        this.A01.A0J = c2ih;
    }

    public void A2a(C2I4 c2i4) {
        this.A01.A0L = c2i4;
    }

    public void A2b(CharSequence charSequence) {
        this.A01.A0N = charSequence;
        this.A02.set(2);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2c */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0P = z;
    }

    public void A2d(boolean z) {
        this.A01.A0Q = z;
    }
}
