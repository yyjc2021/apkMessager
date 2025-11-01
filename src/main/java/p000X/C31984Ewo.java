package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ewo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31984Ewo extends LithoView implements InterfaceC22316Ajd {
    public C8L0 A00;
    public boolean A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;

    public C31984Ewo(Context context) {
        super(context, (AttributeSet) null);
        Context context2 = getContext();
        this.A02 = C273318u.A01(context2, 66204);
        C273318u.A01(context2, 66203);
        this.A03 = AbstractC165607oQ.A0M();
        this.A04 = AnonymousClass016.A01(new EGH(this, 27));
        AbstractC272018e.A05(82462);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "AddParticipantsView");
        C18P.A1I(fbUserSessionA01, context2);
        C8L0 c8l0 = new C8L0(AbstractC165597oP.A00(126));
        c8l0.A00 = fbUserSessionA01;
        c8l0.A04 = C273518x.A00(65608);
        c8l0.A06 = C273518x.A00(16426);
        C273318u.A05(context2, 99817);
        GPr gPr = new GPr();
        gPr.A00 = context2;
        gPr.A02 = fbUserSessionA01;
        gPr.A05 = ECG.A0N();
        gPr.A08 = C273518x.A00(98664);
        gPr.A03 = C273518x.A00(99815);
        gPr.A04 = C273318u.A01(context2, 99814);
        gPr.A06 = C273318u.A01(context2, 69113);
        gPr.A07 = AbstractC22354AkF.A0O();
        gPr.A0A = AnonymousClass001.A0w();
        gPr.A09 = new C35276GpJ(gPr, 4);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8l0.A0B = gPr;
        C273418w.A0G(C273318u.A01(context2, 99818));
        F37 f37 = new F37();
        ((AbstractC35280GpN) f37).A00 = fbUserSessionA01;
        f37.A05 = C18N.A0c();
        f37.A06 = "";
        ((AbstractC35280GpN) f37).A04 = C18N.A0c();
        f37.A07 = AnonymousClass001.A0w();
        ((AbstractC35280GpN) f37).A01 = new C35278GpL();
        ((AbstractC35280GpN) f37).A02 = new F39(f37);
        ((AbstractC35280GpN) f37).A03 = new FDJ(f37, 7);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f37.A00 = context2;
        f37.A04 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 65714);
        f37.A02 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 98474);
        f37.A03 = C273318u.A01(context2, 66265);
        f37.A01 = fbUserSessionA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8l0.A0C = f37;
        c8l0.A03 = C273318u.A01(context2, 98665);
        c8l0.A01 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 68165);
        c8l0.A08 = C273318u.A01(context2, 68627);
        c8l0.A02 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 81992);
        c8l0.A07 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 66479);
        c8l0.A05 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 68177);
        c8l0.A0F = AnonymousClass001.A0t();
        c8l0.A0G = AnonymousClass001.A0t();
        c8l0.A0H = AnonymousClass001.A0w();
        c8l0.A0I = AnonymousClass001.A0w();
        c8l0.A0D = new C30228EDz(c8l0, 5);
        c8l0.A0A = new F35(c8l0, 0);
        C273418w.A0G(c8l0.A03);
        G3N g3n = new G3N();
        g3n.A01 = fbUserSessionA01;
        g3n.A00 = new AnonymousClass033(10);
        g3n.A02 = C273518x.A00(98664);
        AbstractC272018e.A05(115473);
        g3n.A03 = new C44811xz(null, new C30272EGa(g3n, 1));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8l0.A09 = g3n;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c8l0;
        AbstractC165627oS.A1J(new AnonymousClass209(((LithoView) this).A0A), this, false);
    }

    public static final void A05(C31984Ewo c31984Ewo) {
        InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(c31984Ewo.getContext());
        IBinder windowToken = c31984Ewo.getWindowToken();
        if (windowToken != null) {
            inputMethodManagerA07.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public final void A17(boolean z) {
        C8L0 c8l0;
        if (!this.A01 || (c8l0 = this.A00) == null || c8l0.A0J == z) {
            return;
        }
        c8l0.A0J = z;
        C8L0.A01(c8l0);
        if (c8l0.A0J) {
            return;
        }
        c8l0.A0I.put("suggestion_search", C18N.A0g());
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        C31905EvW c31905EvW;
        C1GB c1gbA2N;
        ADX adx = (ADX) interfaceC21880Abz;
        C24750yX.A0G(adx, 0);
        FbUserSession fbUserSession = (FbUserSession) this.A04.getValue();
        C41681s6 c41681s6 = ((LithoView) this).A0A;
        C24750yX.A0C(c41681s6);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(adx.A00);
        while (c4ggA0e.hasNext()) {
            ADU adu = (ADU) c4ggA0e.next();
            String str = adu.A01;
            C24750yX.A0C(str);
            C27789D4g c27789D4g = new C27789D4g();
            C0M4 c0m4 = this.A02.A00;
            c27789D4g.A03 = AbstractC22354AkF.A0i(c0m4);
            c27789D4g.A07 = true;
            c27789D4g.A06 = C18N.A0t(getContext(), 2132031971);
            builder.add((Object) c27789D4g.A01());
            ImmutableList immutableList = adu.A00;
            C24750yX.A0C(immutableList);
            if (!adx.A07 || adu.A02) {
                builder.addAll(immutableList);
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int iMin = Math.min(immutableList.size(), 10);
                for (int i = 0; i < iMin; i++) {
                    arrayListA0t.add(immutableList.get(i));
                }
                if (arrayListA0t.size() >= 10 && immutableList.size() > 10) {
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    c1083656wA0c.A08(getResources().getString(2132031970));
                    Integer num = C0RG.A00;
                    C109665Cj c109665Cj = new C109665Cj();
                    c109665Cj.A00 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1083656wA0c.A03 = c109665Cj;
                    c1083656wA0c.A05(AbstractC22354AkF.A0i(c0m4));
                    c1083656wA0c.A04 = new C35576Gud(str, this, 2);
                    arrayListA0t.add(AbstractC22353AkE.A0W(c1083656wA0c));
                }
                builder.addAll(arrayListA0t);
            }
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ECG.A1P(builder, builderA0x);
        ImmutableList immutableListM411of = adx.A03 ? ImmutableList.m411of((Object) new C52P(50, 56)) : ImmutableList.m410of();
        C24750yX.A0F(immutableListM411of);
        ImmutableList immutableListA02 = C1C4.A02(builderA0x, immutableListM411of);
        C26u c26uA00 = C26D.A00(c41681s6);
        boolean z = adx.A05;
        boolean z2 = adx.A04;
        boolean z3 = adx.A06;
        BZC bzcA05 = C25466Bx4.A05(c41681s6);
        bzcA05.A2P(fbUserSession);
        bzcA05.A0r(16.0f);
        Resources resources = getResources();
        bzcA05.A2Q(resources.getString(z3 ? 2132032180 : 2132031972));
        if (z) {
            Drawable drawableA0A = AbstractC165617oR.A0D(this.A03).A0A(EnumC34131dQ.A1h, AbstractC165627oS.A0o(this.A02).BCP());
            String string = resources.getString(2132031969);
            C25466Bx4 c25466Bx4 = bzcA05.A01;
            c25466Bx4.A06 = string;
            c25466Bx4.A00 = drawableA0A;
        }
        bzcA05.A01.A08 = z2;
        C25466Bx4 c25466Bx4A2O = bzcA05.A2N();
        C24750yX.A0C(c25466Bx4A2O);
        c26uA00.A2P(c25466Bx4A2O);
        String str2 = adx.A01;
        if (str2 == null) {
            c31905EvW = null;
        } else {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A02);
            C33872FxM c33872FxM = new C33872FxM(this);
            C18P.A1J(fbUserSession, migColorSchemeA0o);
            c31905EvW = new C31905EvW();
            c31905EvW.A00 = fbUserSession;
            c31905EvW.A03 = str2;
            c31905EvW.A02 = migColorSchemeA0o;
            c31905EvW.A01 = c33872FxM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c26uA00.A2P(c31905EvW);
        if (adx.A02) {
            C32009ExV c32009ExV = new C32009ExV();
            C31843EuI c31843EuI = new C31843EuI(c32009ExV, c41681s6, 0, 0);
            c31843EuI.A03 = new String[]{"searchHint", "searchListener"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(2);
            c31843EuI.A02 = bitSetA1D;
            c31843EuI.A01 = c32009ExV;
            c31843EuI.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA0k = AbstractC93744aC.A0k(resources, 2132032647);
            C32009ExV c32009ExV2 = c31843EuI.A01;
            c32009ExV2.A01 = strA0k;
            BitSet bitSet = c31843EuI.A02;
            bitSet.set(0);
            c31843EuI.A0L();
            c32009ExV2.A00 = new C33871FxL(this);
            bitSet.set(1);
            AbstractC88894Cm.A05(bitSet, c31843EuI.A03, 2);
            c31843EuI.A0D();
            c1gbA2N = c31843EuI.A01;
        } else {
            C480129k c480129kA05 = C29h.A05(c41681s6);
            c480129kA05.A2P(fbUserSession);
            c480129kA05.A2Q(new C35287GpU(this, 6));
            c480129kA05.A01.A0A = resources.getString(2132032647);
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A02);
            C24750yX.A0G(migColorSchemeA0o2, 0);
            AbstractC22356AkH.A1I(c480129kA05, migColorSchemeA0o2);
            c480129kA05.A0T();
            c480129kA05.A0y(8.0f);
            c480129kA05.A0L();
            c480129kA05.A0g(56.0f);
            c1gbA2N = c480129kA05.A2N();
        }
        C24750yX.A0C(c1gbA2N);
        c26uA00.A2P(c1gbA2N);
        C24750yX.A0G(fbUserSession, 1);
        C31883EvA c31883EvA = new C31883EvA();
        c31883EvA.A00 = fbUserSession;
        c31883EvA.A01 = immutableListA02;
        A10(AbstractC165617oR.A0G(c26uA00, c31883EvA));
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-2138336348);
        super.onAttachedToWindow();
        this.A01 = true;
        C8L0 c8l0 = this.A00;
        if (c8l0 != null) {
            c8l0.A0Z(this);
        }
        A17(false);
        C0DX.A0C(-827197181, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1032095039);
        A05(this);
        this.A01 = false;
        C8L0 c8l0 = this.A00;
        if (c8l0 != null) {
            c8l0.A0X();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(488534315, iA06);
    }
}
