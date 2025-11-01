package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.2HE */
/* loaded from: classes2.dex */
public final class C2HE extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2H9 A01;
    public final BitSet A02;
    public final String[] A03;

    public C2HE(C41681s6 c41681s6, C2H9 c2h9, int i) {
        super(c2h9, c41681s6, 0, i);
        this.A03 = new String[]{"colorScheme", "text", "textColor", "textStyle"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c2h9;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    public C2HE A2O(@Deprecated Layout.Alignment alignment) {
        this.A01.A0C = alignment;
        return this;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2P */
    public C2H9 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public final void A2Q() {
        A2O(Layout.Alignment.ALIGN_CENTER);
    }

    public final void A2R() {
        A2i(TextUtils.TruncateAt.END);
    }

    public final void A2S() {
        A2l(C29W.A02);
    }

    public final void A2T() {
        A2n(C29V.A0G);
    }

    public final void A2U() {
        A2n(C29V.A09);
    }

    public final void A2V() {
        A2n(C29V.A0B);
    }

    public final void A2W() {
        A2o(C29T.A04);
    }

    public final void A2X() {
        A2o(C29T.A0D);
    }

    public final void A2Y() {
        A2o(C29T.A08);
    }

    public final void A2Z() {
        A2o(C29T.A02);
    }

    public final void A2a() {
        A2o(C29T.A07);
    }

    public final void A2b() {
        A2o(C29T.A03);
    }

    public final void A2c() {
        A2o(C29T.A09);
    }

    public final void A2d() {
        A2o(C29T.A0C);
    }

    public void A2e(float f) {
        this.A01.A00 = super.A02.A01(f);
    }

    public void A2f(float f) {
        this.A01.A05 = super.A02.A01(f);
    }

    public void A2g(int i) {
        this.A01.A08 = i;
    }

    @NeverInline
    public void A2h(int i) {
        this.A01.A0R = super.A02.A0C(i);
        this.A02.set(1);
    }

    public void A2i(TextUtils.TruncateAt truncateAt) {
        this.A01.A0D = truncateAt;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2j */
    public void A1a(C89744Gn c89744Gn) {
        super.A1a(c89744Gn);
        this.A01.A0F = c89744Gn;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2k */
    public void A1g(C89744Gn c89744Gn) {
        super.A1g(c89744Gn);
        this.A01.A0G = c89744Gn;
    }

    public void A2l(C29W c29w) {
        this.A01.A0H = c29w;
    }

    public void A2m(EnumC49722Gy enumC49722Gy) {
        this.A01.A0I = enumC49722Gy;
    }

    public void A2n(U9Q u9q) {
        this.A01.A0L = u9q;
        this.A02.set(2);
    }

    public void A2o(C29T c29t) {
        this.A01.A0M = c29t;
        this.A02.set(3);
    }

    public void A2p(MigColorScheme migColorScheme) {
        this.A01.A0N = migColorScheme;
        this.A02.set(0);
    }

    public void A2q(CharSequence charSequence) {
        this.A01.A0R = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2r */
    public void A2D(boolean z) {
        super.A2D(z);
        this.A01.A0S = z;
    }

    public void A2s(boolean z) {
        this.A01.A0T = z;
    }

    public void A2t(boolean z) {
        this.A01.A0U = z;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2u */
    public void A2H(boolean z) {
        this.A01.A0V = z;
    }

    public void A2v(boolean z) {
        this.A01.A0Y = z;
    }

    public void A2w(Object[] objArr, int i) {
        this.A01.A0R = super.A02.A0D(i, objArr);
        this.A02.set(1);
    }
}
