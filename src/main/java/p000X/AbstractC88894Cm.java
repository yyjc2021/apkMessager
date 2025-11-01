package p000X;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.ViewOutlineProvider;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* renamed from: X.4Cm */
/* loaded from: classes3.dex */
public abstract class AbstractC88894Cm {
    public AbstractC63432tz A00;
    public final C41681s6 A01;
    public final C41731sB A02;

    public AbstractC88894Cm(C1GB c1gb, C41681s6 c41681s6, int i, int i2) {
        if (c41681s6 == null) {
            C06D.A02(c41681s6);
            throw C0RU.createAndThrow();
        }
        this.A02 = c41681s6.A0E;
        AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
        this.A00 = abstractC63432tz;
        this.A01 = c41681s6;
        if (c41681s6.A02 != null) {
            abstractC63432tz.A01 = c41681s6.A0O();
        }
        if (i != 0 || i2 != 0) {
            AbstractC63432tz abstractC63432tz2 = this.A00;
            AnonymousClass205 anonymousClass205A0J = abstractC63432tz2.A0J();
            anonymousClass205A0J.A00 = i;
            anonymousClass205A0J.A01 = i2;
            try {
                c41681s6.A00 = i;
                c41681s6.A01 = i2;
                abstractC63432tz2.A0p(c41681s6);
                c41681s6.A00 = 0;
                c41681s6.A01 = 0;
            } catch (Exception e) {
                C82753sd.A01(c1gb, c41681s6, e);
            }
        }
        Context context = c41681s6.A0C;
        this.A00.mBuilderContextName = C1GB.getBuilderContextName(context);
    }

    public static void A00(BitSet bitSet, String[] strArr) {
        A05(bitSet, strArr, 2);
    }

    public static void A01(BitSet bitSet, String[] strArr) {
        A05(bitSet, strArr, 1);
    }

    public static void A02(BitSet bitSet, String[] strArr) {
        A05(bitSet, strArr, 4);
    }

    public static void A03(BitSet bitSet, String[] strArr) {
        A05(bitSet, strArr, 3);
    }

    public static void A04(BitSet bitSet, String[] strArr) {
        A05(bitSet, strArr, 5);
    }

    public static void A05(BitSet bitSet, String[] strArr, int i) {
        if (bitSet != null) {
            if (bitSet.nextClearBit(0) < i) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (int i2 = 0; i2 < i; i2++) {
                    if (!bitSet.get(i2)) {
                        arrayListA0t.add(strArr[i2]);
                    }
                }
                throw C18O.A0W("The following props are not marked as optional and were not supplied: ", Arrays.toString(arrayListA0t.toArray()));
            }
        }
    }

    public void A0C() {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 2;
        c2g8A01.A0N = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D() {
        AnonymousClass205 anonymousClass205;
        C42051so c42051so;
        boolean z;
        if (!AnonymousClass050.isZeroAlphaLoggingEnabled || (anonymousClass205 = this.A00.A00) == null || (c42051so = anonymousClass205.A08) == null) {
            return;
        }
        Float fValueOf = Float.valueOf(c42051so.A00);
        boolean z2 = true;
        if (fValueOf != null) {
            z = fValueOf.floatValue() <= 0.0f;
        }
        if (c42051so.A0K == null && c42051so.A0O == null && c42051so.A0Z == null && c42051so.A0N == null) {
            z2 = false;
        }
        if (z && z2) {
            AbstractC82113rT.A00(C1HA.A06, "ZeroAlphaComponent", new AW8(this, 0), -1);
        }
    }

    public void A0E() {
        this.A00.A0J().A0A = true;
    }

    public final void A0F() {
        A1o(C28u.FLEX_START);
    }

    public final void A0G() {
        A1o(C28u.CENTER);
    }

    public final void A0H() {
        A1o(C28u.FLEX_END);
    }

    public final void A0I() {
        A14(R.attr.selectableItemBackground);
    }

    public final void A0J() {
        A0W(1.0f);
    }

    public final void A0K() {
        A0Y(1.0f);
    }

    public final void A0L() {
        A0Z(0.0f);
    }

    public final void A0M() {
        A0Z(1.0f);
    }

    public final void A0N() {
        A0b(100.0f);
    }

    public final void A0O() {
        A1s(AnonymousClass277.HORIZONTAL, 16.0f);
    }

    public final void A0P() {
        A1t(AnonymousClass277.HORIZONTAL, 16.0f);
    }

    public final void A0Q() {
        A22(AnonymousClass277.ALL, 0);
    }

    public final void A0R() {
        A25(C2GD.ABSOLUTE);
    }

    public final void A0S() {
        A1n(EnumC51922Rv.GLOBAL);
    }

    public final void A0T() {
        A0q(100.0f);
    }

    public void A0U(float f) {
        this.A00.A0J().A0E(f);
    }

    public void A0V(float f) {
        this.A00.A0J().A03(f);
    }

    public void A0W(float f) {
        this.A00.A0J().A04(f);
    }

    public void A0X(float f) {
        A18(this.A02.A01(f));
    }

    public void A0Y(float f) {
        this.A00.A0J().A06(f);
    }

    public void A0Z(float f) {
        this.A00.A0J().A07(f);
    }

    public void A0a(float f) {
        A19(this.A02.A01(f));
    }

    public void A0b(float f) {
        this.A00.A0J().A08(f);
    }

    public void A0c(float f) {
        A1C(this.A02.A01(f));
    }

    public void A0d(float f) {
        this.A00.A0J().A09(f);
    }

    public void A0e(float f) {
        A1D(this.A02.A01(f));
    }

    public void A0f(float f) {
        this.A00.A0J().A0A(f);
    }

    public void A0g(float f) {
        A1F(this.A02.A01(f));
    }

    public void A0h(float f) {
        A1H(this.A02.A01(f));
    }

    public void A0i(float f) {
        this.A00.A0J().A0C(f);
    }

    public void A0j(float f) {
        this.A00.A0J().A0F(f);
    }

    public void A0k(float f) {
        this.A00.A0J().A0G(f);
    }

    public void A0l(float f) {
        A0m(this.A02.A01(f));
    }

    public void A0m(float f) {
        this.A00.A0J().A0H(f);
    }

    public void A0n(float f) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        c2g8A01.A00 = f;
    }

    public void A0o(float f) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 4096;
        c2g8A01.A01 = f;
    }

    public void A0p(float f) {
        A1J(this.A02.A01(f));
    }

    public void A0q(float f) {
        this.A00.A0J().A0D(f);
    }

    public final void A0r(float f) {
        A1s(AnonymousClass277.BOTTOM, f);
    }

    public final void A0s(float f) {
        A1s(AnonymousClass277.TOP, f);
    }

    public final void A0t(float f) {
        A1s(AnonymousClass277.END, f);
    }

    public final void A0u(float f) {
        A1s(AnonymousClass277.HORIZONTAL, f);
    }

    public final void A0v(float f) {
        A1s(AnonymousClass277.VERTICAL, f);
    }

    public final void A0w(float f) {
        A1s(AnonymousClass277.START, f);
    }

    public final void A0x(float f) {
        A1t(AnonymousClass277.BOTTOM, f);
    }

    public final void A0y(float f) {
        A1t(AnonymousClass277.TOP, f);
    }

    public final void A0z(float f) {
        A1t(AnonymousClass277.ALL, f);
    }

    public final void A10(float f) {
        A1t(AnonymousClass277.HORIZONTAL, f);
    }

    public final void A11(float f) {
        A1t(AnonymousClass277.VERTICAL, f);
    }

    public final void A12(float f) {
        A1v(AnonymousClass277.BOTTOM, f);
    }

    public final void A13(float f) {
        A1v(AnonymousClass277.TOP, f);
    }

    public void A14(int i) {
        A16(this.A02.A07(i));
    }

    public void A15(int i) {
        A1Q(new C480229l(i));
    }

    public void A16(int i) {
        A1Q(i == 0 ? null : this.A01.A0C.getDrawable(i));
    }

    public void A17(int i) {
        A2L(this.A01.A0C.getResources().getString(i));
    }

    public void A18(int i) {
        this.A00.A0J().A0I(i);
    }

    public void A19(int i) {
        this.A00.A0J().A0J(i);
    }

    public void A1A(int i) {
        A19(this.A02.A05(i));
    }

    public void A1B(int i) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 1;
        c2g8A01.A02 = i;
    }

    public void A1C(int i) {
        this.A00.A0J().A0L(i);
    }

    public void A1D(int i) {
        this.A00.A0J().A0M(i);
    }

    public void A1E(int i) {
        A1D(this.A02.A05(i));
    }

    public void A1F(int i) {
        this.A00.A0J().A0N(i);
    }

    public void A1G(int i) {
        A1F(this.A02.A05(i));
    }

    public void A1H(int i) {
        this.A00.A0J().A0O(i);
    }

    public void A1I(int i) {
        A1H(this.A02.A05(i));
    }

    public void A1J(int i) {
        this.A00.A0J().A0P(i);
    }

    public void A1K(int i) {
        A1J(this.A02.A05(i));
    }

    public final void A1L(int i) {
        A1z(AnonymousClass277.HORIZONTAL, i);
    }

    public final void A1M(int i) {
        A1z(AnonymousClass277.BOTTOM, i);
    }

    public final void A1N(int i) {
        A21(AnonymousClass277.TOP, i);
    }

    public final void A1O(int i) {
        A21(AnonymousClass277.VERTICAL, i);
    }

    public final void A1P(int i) {
        A21(AnonymousClass277.ALL, i);
    }

    public void A1Q(Drawable drawable) {
        this.A00.A0J().A0Q(drawable);
    }

    public void A1R(Drawable drawable) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 4;
        c2g8A01.A07 = drawable;
    }

    public void A1S(SparseArray sparseArray) {
        this.A00.A0J().A0R(sparseArray);
    }

    public void A1T(ViewOutlineProvider viewOutlineProvider) {
        this.A00.A0J().A0S(viewOutlineProvider);
    }

    public void A1U(C1287664v c1287664v) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        if (c1287664v != null) {
            c2g8A01.A04 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            c2g8A01.A08 = c1287664v;
        }
    }

    public void A1V(C45441zC c45441zC) {
        this.A00.A0I().put(1, c45441zC);
    }

    public void A1W(C45441zC c45441zC) {
        this.A00.A0I().put(9, c45441zC);
    }

    public void A1X(C45441zC c45441zC) {
        this.A00.A0I().put(5, c45441zC);
    }

    public void A1Y(C45441zC c45441zC) {
        this.A00.A0I().put(2, c45441zC);
    }

    public void A1Z(C45441zC c45441zC) {
        this.A00.A0I().put(3, c45441zC);
    }

    public void A1a(C89744Gn c89744Gn) {
        this.A00.A0J().A0U(c89744Gn);
    }

    public void A1b(C89744Gn c89744Gn) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 131072;
        c42051soA02.A0M = c89744Gn;
    }

    public void A1c(C89744Gn c89744Gn) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 16;
        c2g8A01.A0A = c89744Gn;
    }

    public void A1d(C89744Gn c89744Gn) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 32;
        c2g8A01.A0B = c89744Gn;
    }

    public void A1e(C89744Gn c89744Gn) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 262144;
        c42051soA02.A0N = c89744Gn;
    }

    public void A1f(C89744Gn c89744Gn) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 64;
        c2g8A01.A0C = c89744Gn;
    }

    public void A1g(C89744Gn c89744Gn) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 16;
        c42051soA02.A0O = c89744Gn;
    }

    public void A1h(C89744Gn c89744Gn) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 256;
        c42051soA02.A0Q = c89744Gn;
    }

    public void A1i(C89744Gn c89744Gn) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 32;
        c42051soA02.A0Z = c89744Gn;
    }

    public void A1j(C89744Gn c89744Gn) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 128;
        c2g8A01.A0D = c89744Gn;
    }

    public void A1k(C89744Gn c89744Gn) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 65536;
        c2g8A01.A0E = c89744Gn;
    }

    public void A1l(C89744Gn c89744Gn) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 8;
        c2g8A01.A0F = c89744Gn;
    }

    public void A1m(C57162hE c57162hE) {
        this.A00.mHandle = c57162hE;
    }

    public void A1n(EnumC51922Rv enumC51922Rv) {
        C2G8 c2g8A01 = AnonymousClass205.A01(this.A00.A0J());
        c2g8A01.A04 |= 131072;
        c2g8A01.A0G = enumC51922Rv;
    }

    public void A1o(C28u c28u) {
        this.A00.A0J().A0W(c28u);
    }

    public void A1p(C2H0 c2h0) {
        this.A00.A0J().A0K(AbstractC49732Gz.A00(c2h0));
    }

    public void A1q(AnonymousClass277 anonymousClass277) {
        this.A00.A0J().A0X(anonymousClass277);
    }

    public final void A1r(AnonymousClass277 anonymousClass277) {
        A21(anonymousClass277, C01882._name_removed__res_0x7f19001b);
    }

    public void A1s(AnonymousClass277 anonymousClass277, float f) {
        A1y(anonymousClass277, this.A02.A01(f));
    }

    public void A1t(AnonymousClass277 anonymousClass277, float f) {
        A20(anonymousClass277, this.A02.A01(f));
    }

    public void A1u(AnonymousClass277 anonymousClass277, float f) {
        this.A00.A0J().A0Z(anonymousClass277, f);
    }

    public void A1v(AnonymousClass277 anonymousClass277, float f) {
        A22(anonymousClass277, this.A02.A01(f));
    }

    public void A1w(AnonymousClass277 anonymousClass277, float f) {
        this.A00.A0J().A0a(anonymousClass277, f);
    }

    public void A1x(AnonymousClass277 anonymousClass277, float f) {
        A24(anonymousClass277, this.A02.A01(f));
    }

    public void A1y(AnonymousClass277 anonymousClass277, int i) {
        this.A00.A0J().A0b(anonymousClass277, i);
    }

    public void A1z(AnonymousClass277 anonymousClass277, int i) {
        A1y(anonymousClass277, this.A02.A05(i));
    }

    public void A20(AnonymousClass277 anonymousClass277, int i) {
        this.A00.A0J().CgP(anonymousClass277, i);
    }

    public void A21(AnonymousClass277 anonymousClass277, int i) {
        A20(anonymousClass277, this.A02.A05(i));
    }

    public void A22(AnonymousClass277 anonymousClass277, int i) {
        this.A00.A0J().A0c(anonymousClass277, i);
    }

    public void A23(AnonymousClass277 anonymousClass277, int i) {
        A22(anonymousClass277, this.A02.A05(i));
    }

    public void A24(AnonymousClass277 anonymousClass277, int i) {
        this.A00.A0J().A0d(anonymousClass277, i);
    }

    public void A25(C2GD c2gd) {
        this.A00.A0J().A0f(c2gd);
    }

    public void A26(CharSequence charSequence) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 16777216;
        c42051soA02.A0e = charSequence;
    }

    public void A27(Object obj) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 2;
        c42051soA02.A0l = obj;
    }

    public void A28(String str) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 4194304;
        c42051soA02.A0m = str;
    }

    public void A29(String str) {
        if (str == null) {
            C1GB c1gb = this.A01.A02;
            C2Nt.A00(C0RG.A01, C1GB.NULL_KEY_SET, AbstractC10760Rg.A0k("Setting a null key from ", c1gb != null ? c1gb.getSimpleName() : "unknown component", " which is usually a mistake! If it is not, explicitly set the String 'null'"));
            str = StrictModeDI.empty;
        }
        this.A00.setKey(str);
    }

    public void A2A(String str) {
        AnonymousClass205 anonymousClass205A0J = this.A00.A0J();
        anonymousClass205A0J.A02 |= 2;
        anonymousClass205A0J.A09 = str;
    }

    public void A2B(String str) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 8589934592L;
        c42051soA02.A0n = str;
    }

    public void A2C(String str) {
        AbstractC63432tz abstractC63432tz = this.A00;
        AnonymousClass205 anonymousClass205A0J = abstractC63432tz.A0J();
        String str2 = abstractC63432tz.A01;
        C2G8 c2g8A01 = AnonymousClass205.A01(anonymousClass205A0J);
        c2g8A01.A04 |= 512;
        c2g8A01.A0H = str;
        c2g8A01.A0I = str2;
        C2G8 c2g8 = abstractC63432tz.A0J().A07;
        if (c2g8 == null || c2g8.A0G == null) {
            A1n(AbstractC51872Rq.A04);
        }
    }

    public void A2D(boolean z) {
        AnonymousClass205.A02(this.A00.A0J()).A09 = z ? 1 : 2;
    }

    public void A2E(boolean z) {
        AnonymousClass205.A02(this.A00.A0J()).A0A = z ? 1 : 2;
    }

    public void A2F(boolean z) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 8388608;
        c42051soA02.A0p = z;
    }

    public void A2G(boolean z) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED;
        c42051soA02.A0q = z;
    }

    public void A2H(boolean z) {
        AnonymousClass205.A02(this.A00.A0J()).A0C = z ? 1 : 2;
    }

    public void A2I(boolean z) {
        AnonymousClass205.A02(this.A00.A0J()).A0F = z ? 1 : 2;
    }

    public void A2J(boolean z) {
        AnonymousClass205.A02(this.A00.A0J()).A0G = z ? 1 : 2;
    }

    public void A2K(Object[] objArr, int i) {
        A2L(this.A01.A0C.getResources().getString(i, objArr));
    }

    public void A2L(CharSequence charSequence) {
        C42051so c42051soA02 = AnonymousClass205.A02(this.A00.A0J());
        c42051soA02.A0H |= 1;
        c42051soA02.A0g = charSequence;
    }

    public void A2M(boolean z) {
        AnonymousClass205.A02(this.A00.A0J()).A0B = z ? 1 : 2;
    }

    public C1GB A2N() {
        if (this instanceof C78993ln) {
            return ((C78993ln) this).A2O();
        }
        if (this instanceof C4QL) {
            C4QL c4ql = (C4QL) this;
            A01(c4ql.A02, c4ql.A03);
            c4ql.A0D();
            return c4ql.A01;
        }
        if (this instanceof C869942w) {
            C869942w c869942w = (C869942w) this;
            A01(c869942w.A02, c869942w.A03);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c869942w.A0D();
            }
            return c869942w.A01;
        }
        if (this instanceof C79063lu) {
            return ((C79063lu) this).A2O();
        }
        if (this instanceof C82613sP) {
            C82613sP c82613sP = (C82613sP) this;
            A00(c82613sP.A02, c82613sP.A03);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c82613sP.A0D();
            }
            return c82613sP.A01;
        }
        if (this instanceof C869442r) {
            C869442r c869442r = (C869442r) this;
            A05(c869442r.A02, c869442r.A03, 8);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c869442r.A0D();
            }
            return c869442r.A01;
        }
        if (this instanceof C79783nE) {
            C79783nE c79783nE = (C79783nE) this;
            A04(c79783nE.A02, c79783nE.A03);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c79783nE.A0D();
            }
            return c79783nE.A01;
        }
        if (this instanceof C79843nK) {
            C79843nK c79843nK = (C79843nK) this;
            A03(c79843nK.A02, c79843nK.A03);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c79843nK.A0D();
            }
            return c79843nK.A01;
        }
        if (this instanceof C79863nM) {
            C79863nM c79863nM = (C79863nM) this;
            A02(c79863nM.A02, c79863nM.A03);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c79863nM.A0D();
            }
            return c79863nM.A01;
        }
        if (!(this instanceof C79763nC)) {
            return this instanceof C77813jS ? ((C77813jS) this).A2O() : ((C79083lw) this).A2O();
        }
        C79763nC c79763nC = (C79763nC) this;
        A03(c79763nC.A02, c79763nC.A03);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c79763nC.A0D();
        }
        return c79763nC.A01;
    }
}
