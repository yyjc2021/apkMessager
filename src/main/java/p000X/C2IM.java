package p000X;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.2IM */
/* loaded from: classes2.dex */
public final class C2IM extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2IK A01;
    public final BitSet A02;
    public final String[] A03;

    public C2IM(C41681s6 c41681s6, C2IK c2ik, int i) {
        super(c2ik, c41681s6, 0, i);
        this.A03 = new String[]{"text"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c2ik;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C2IK A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P() {
        this.A01.A0I = super.A02.A05(C01882._name_removed__res_0x7f190021);
    }

    public final void A2Q() {
        A30(C29W.A02);
    }

    public final void A2R() {
        A2x(TextUtils.TruncateAt.END);
    }

    public final void A2S() {
        A2Z(0.0f);
    }

    public final void A2T() {
        A2l(Integer.MAX_VALUE);
    }

    public final void A2U() {
        A2n(-7829368);
    }

    public final void A2V() {
        A2h(1.0f);
    }

    public final void A2W() {
        A2w(Layout.Alignment.ALIGN_CENTER);
    }

    public final void A2X() {
        A31(EnumC49722Gy.A04);
    }

    public void A2Y(float f) {
        this.A01.A00 = f;
    }

    public void A2Z(float f) {
        this.A01.A02 = f;
    }

    public void A2a(float f) {
        this.A01.A03 = super.A02.A02(f);
    }

    public void A2b(float f) {
        this.A01.A04 = f;
    }

    public void A2c(float f) {
        this.A01.A05 = f;
    }

    public void A2d(float f) {
        this.A01.A06 = super.A02.A01(f);
    }

    public void A2e(float f) {
        this.A01.A06 = f;
    }

    public void A2f(float f) {
        this.A01.A07 = super.A02.A01(f);
    }

    public void A2g(float f) {
        this.A01.A07 = f;
    }

    public void A2h(float f) {
        this.A01.A08 = f;
    }

    public void A2i(float f) {
        this.A01.A0Q = super.A02.A01(f);
    }

    public void A2j(float f) {
        this.A01.A0Q = super.A02.A02(f);
    }

    public void A2k(int i) {
        this.A01.A09 = i;
    }

    public void A2l(int i) {
        this.A01.A0H = i;
    }

    public void A2m(int i) {
        this.A01.A0K = i;
    }

    public void A2n(int i) {
        this.A01.A0O = i;
    }

    public void A2o(int i) {
        this.A01.A0P = i;
    }

    public void A2p(int i) {
        this.A01.A0P = super.A02.A08(i, 0);
    }

    public void A2q(int i) {
        this.A01.A0P = super.A02.A03(i);
    }

    public void A2r(int i) {
        this.A01.A0d = super.A02.A0C(i);
        this.A02.set(0);
    }

    public void A2s(int i) {
        this.A01.A0Q = i;
    }

    public void A2t(int i) {
        this.A01.A0Q = super.A02.A05(i);
    }

    public void A2u(int i) {
        this.A01.A0R = i;
    }

    public void A2v(Typeface typeface) {
        this.A01.A0T = typeface;
    }

    public void A2w(Layout.Alignment alignment) {
        this.A01.A0U = alignment;
    }

    public void A2x(TextUtils.TruncateAt truncateAt) {
        this.A01.A0V = truncateAt;
    }

    public void A2y(InterfaceC90634Ku interfaceC90634Ku) {
        this.A01.A0W = interfaceC90634Ku;
    }

    public void A2z(C45441zC c45441zC) {
        this.A01.A0X = c45441zC;
    }

    public void A30(C29W c29w) {
        this.A01.A0Y = c29w;
    }

    public void A31(EnumC49722Gy enumC49722Gy) {
        this.A01.A0Z = enumC49722Gy;
    }

    public void A32(InterfaceC44461Kx3 interfaceC44461Kx3) {
        this.A01.A0a = interfaceC44461Kx3;
    }

    public void A33(InterfaceC44335Kuv interfaceC44335Kuv) {
        this.A01.A0b = interfaceC44335Kuv;
    }

    public void A34(CharSequence charSequence) {
        this.A01.A0d = charSequence;
        this.A02.set(0);
    }

    public void A35(boolean z) {
        this.A01.A0e = z;
    }

    public void A36(boolean z) {
        this.A01.A0f = z;
    }

    public void A37(boolean z) {
        this.A01.A0g = z;
    }

    public void A38(boolean z) {
        this.A01.A0h = z;
    }

    public void A39(boolean z) {
        this.A01.A0i = z;
    }
}
