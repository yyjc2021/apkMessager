package p000X;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.perftest.base.PerfTestConfigBase;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.base.Supplier;
import java.util.BitSet;
import java.util.Random;

/* renamed from: X.HxI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37777HxI extends C62082rd implements InterfaceC83863v3 {
    public static final String __redex_internal_original_name = "NativeTemplatesDefaultFragment";
    public C38020I4n A00;
    public FbUserSession A02;
    public LithoView A03;
    public LithoView A04;
    public LithoView A05;
    public String A01 = "";
    public final C0M4 A09 = new C27801Bb(this, 100731);
    public final C0M4 A06 = C271818c.A00(115282);
    public final C0M4 A07 = C271918d.A00(115287);
    public final C0M4 A08 = C271918d.A00(431);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1X(C38020I4n c38020I4n) {
        C124755u4 c124755u4A0r;
        C124755u4 c124755u4A0r2;
        C124755u4 c124755u4A0r3;
        C0M4 c0m4;
        View viewFindViewById;
        boolean zA03 = AbstractC41929Jru.A03(getActivity());
        String strA0t = c38020I4n.A0t(2036780306);
        String strA0t2 = c38020I4n.A0t(1811035779);
        String str = strA0t;
        int color = 0;
        if (!zA03 || strA0t2 == null) {
            if (strA0t != null) {
            }
            c124755u4A0r = AbstractC36435HSq.A0r(c38020I4n, -801074910);
            if (c124755u4A0r == null) {
                String strA0q = AbstractC36436HSr.A0q(c124755u4A0r);
                if (strA0q != null) {
                    C18N.A0V(((C40905JXi) this.A06.get()).A00).markerAnnotate(12845071, this.A01.hashCode(), "logging_id", strA0q);
                    ((C4QR) this.A07.get()).A00 = strA0q;
                }
                LithoView lithoView = this.A03;
                IJX ijxA05 = C38675IUq.A05(AbstractC36437HSs.A0j(this));
                FbUserSession fbUserSession = this.A02;
                AnonymousClass066.A00(fbUserSession);
                C38675IUq c38675IUq = ijxA05.A01;
                c38675IUq.A01 = fbUserSession;
                BitSet bitSet = ijxA05.A02;
                bitSet.set(0);
                c38675IUq.A02 = c124755u4A0r;
                bitSet.set(1);
                boolean booleanValue = c38020I4n.getBooleanValue(550107647);
                FragmentActivity activity = getActivity();
                C37554Hsn c37554Hsn = null;
                if (activity != null && (viewFindViewById = activity.findViewById(R.id._name_removed__res_0x7f0b0f96)) != null) {
                    if (booleanValue) {
                        viewFindViewById.setEnabled(true);
                        c37554Hsn = new C37554Hsn(viewFindViewById, this, 1);
                    } else {
                        viewFindViewById.setEnabled(false);
                    }
                }
                C38675IUq c38675IUq2 = ijxA05.A01;
                c38675IUq2.A00 = c37554Hsn;
                c38675IUq2.A03 = new C40861JVn(this);
                if (!zA03) {
                    strA0t2 = strA0t;
                }
                c38675IUq2.A06 = strA0t2;
                c38675IUq2.A04 = new JO9(this);
                lithoView.A10(ijxA05.A2N());
                this.A03.setVisibility(0);
            } else {
                this.A03.setVisibility(8);
            }
            c124755u4A0r2 = AbstractC36435HSq.A0r(c38020I4n, -1826141158);
            LithoView lithoView2 = this.A05;
            if (c124755u4A0r2 == null) {
                C38393IJq c38393IJqA05 = C38677IUs.A05(AbstractC36437HSs.A0j(this));
                c38393IJqA05.A2P(c124755u4A0r2);
                c38393IJqA05.A15(color);
                lithoView2.A10(c38393IJqA05.A2N());
            } else {
                lithoView2.setVisibility(8);
            }
            c124755u4A0r3 = AbstractC36435HSq.A0r(c38020I4n, -1873731800);
            LithoView lithoView3 = this.A04;
            if (c124755u4A0r3 == null) {
                C38393IJq c38393IJqA052 = C38677IUs.A05(AbstractC36437HSs.A0j(this));
                c38393IJqA052.A2P(c124755u4A0r3);
                c38393IJqA052.A15(color);
                lithoView3.A10(c38393IJqA052.A2N());
            } else {
                lithoView3.setVisibility(8);
            }
            c0m4 = this.A09;
            if (c0m4.get() != null) {
                InterfaceC50571OZg interfaceC50571OZg = (InterfaceC50571OZg) ((Supplier) c0m4.get()).get();
                C124755u4 c124755u4A0r4 = AbstractC36435HSq.A0r(c38020I4n, -583365809);
                if (c124755u4A0r4 != null && (interfaceC50571OZg instanceof LegacyNavigationBar)) {
                    C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(this);
                    LithoView lithoViewA0h = AbstractC36438HSt.A0h(C38393IJq.A06(c41681s6A0j, c124755u4A0r4), c41681s6A0j);
                    LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) interfaceC50571OZg;
                    Parcelable.Creator creator = TitleBarButtonSpec.CREATOR;
                    JUQ juq = new JUQ();
                    juq.A04 = lithoViewA0h;
                    TitleBarButtonSpec titleBarButtonSpec = new TitleBarButtonSpec(juq);
                    JXM jxm = legacyNavigationBar.A03;
                    if (jxm != null) {
                        jxm.A00(titleBarButtonSpec, false);
                    }
                    legacyNavigationBar.A0E.requestLayout();
                }
            }
            this.A00 = c38020I4n;
        }
        str = strA0t2;
        color = Color.parseColor(AnonymousClass001.A0Z(str, "#", AnonymousClass001.A0k()));
        c124755u4A0r = AbstractC36435HSq.A0r(c38020I4n, -801074910);
        if (c124755u4A0r == null) {
        }
        c124755u4A0r2 = AbstractC36435HSq.A0r(c38020I4n, -1826141158);
        LithoView lithoView22 = this.A05;
        if (c124755u4A0r2 == null) {
        }
        c124755u4A0r3 = AbstractC36435HSq.A0r(c38020I4n, -1873731800);
        LithoView lithoView32 = this.A04;
        if (c124755u4A0r3 == null) {
        }
        c0m4 = this.A09;
        if (c0m4.get() != null) {
        }
        this.A00 = c38020I4n;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        C38020I4n c38020I4n = this.A00;
        if (c38020I4n != null) {
            return c38020I4n.A0t(-135387835);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        int iA02 = C0DX.A02(-2144641423);
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setOrientation(1);
        FragmentActivity activity = getActivity();
        C07550Bi c07550BiA00 = AnonymousClass051.A00(AnonymousClass050.defaultInstance);
        AbstractC272018e.A0F(AbstractC36435HSq.A0t(this.A08));
        try {
            AbstractC272018e.A0F((C61612qq) C273418w.A0D(C273318u.A00(16922)));
            try {
                C272118f.A01(16474);
                Random random = (Random) AbstractC272018e.A05(131137);
                boolean zA1U = AnonymousClass001.A1U(C272118f.A01(131145));
                AbstractC272018e.A0D();
                AbstractC77993jo abstractC77993jo = (AbstractC77993jo) this.A07.get();
                C24750yX.A0G(abstractC77993jo, 0);
                C24750yX.A0G(C1BN.A02(), 0);
                if (AbstractC28351Dx.A01) {
                    z = PerfTestConfigBase.A01;
                } else {
                    z = true;
                    if (!zA1U && !C18N.A1X(C1CO.A08(), 36320206255177801L) && random.nextInt(5000) != 0) {
                        z = false;
                    }
                }
                if (!z) {
                    abstractC77993jo = null;
                }
                c07550BiA00.A02 = abstractC77993jo;
                c07550BiA00.A06 = __redex_internal_original_name;
                C41681s6 c41681s6 = new C41681s6(activity, AbstractC41741sC.A00(activity, null, c07550BiA00.A00()), null);
                this.A05 = new LithoView(c41681s6);
                this.A03 = new LithoView(c41681s6);
                this.A04 = new LithoView(c41681s6);
                linearLayout.addView(this.A05, -1, new LinearLayout.LayoutParams(-1, -2));
                linearLayout.addView(this.A03, -1, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                linearLayout.addView(this.A04, -1, new LinearLayout.LayoutParams(-1, -2));
                C38020I4n c38020I4n = this.A00;
                if (c38020I4n != null) {
                    A1X(c38020I4n);
                }
                C0DX.A08(-2097625817, iA02);
                return linearLayout;
            } finally {
                AbstractC272018e.A0D();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
