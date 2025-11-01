package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1jp */
/* loaded from: classes2.dex */
public final class C37611jp {
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public static final C28061Ce A08;
    public static final C28061Ce A09;
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A01 = C273518x.A00(65663);

    static {
        C28061Ce c28061Ce = C1DM.A6u;
        A08 = c28061Ce.A06("pymk_inbox_section_num_times_impression");
        A04 = c28061Ce.A06("pymk_inbox_section_impression_time_ms");
        A06 = c28061Ce.A06("pymk_inbox_section_num_times_click");
        A02 = c28061Ce.A06("pymk_inbox_section_click_time_ms");
        A09 = c28061Ce.A06("pymk_inbox_section_num_times_no_click");
        A05 = c28061Ce.A06("pymk_inbox_section_no_click_time_ms");
        A07 = c28061Ce.A06("pymk_inbox_section_num_times_hidden");
        A03 = c28061Ce.A06("pymk_inbox_section_hidden_time_ms");
    }

    public static final FbSharedPreferences A00(C37611jp c37611jp) {
        return (FbSharedPreferences) c37611jp.A01.A00.get();
    }

    public final void A01() {
        C18P.A13(this.A00.A00, C18O.A0J(this), A02);
        C48c c48cA0J = C18O.A0J(this);
        C28061Ce c28061Ce = A06;
        C18O.A1H(c48cA0J, c28061Ce, C18N.A05(A00(this), c28061Ce));
    }

    public final void A02() {
        C18P.A13(this.A00.A00, C18O.A0J(this), A04);
        C18O.A1H(C18O.A0J(this), A08, C18N.A05(A00(this), A06));
    }

    public final boolean A03() {
        C37601jo c37601jo = (C37601jo) C272118f.A01(66943);
        if (((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).Ac4(36322985100398220L)) {
            return false;
        }
        int[] iArr = {0, (int) ((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).AxI(36604460077358274L), (int) ((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).AxI(36604460077423811L), (int) ((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).AxI(36604460077292737L), (int) ((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).AxI(36604460077227200L), (int) ((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).AxI(36604460077161663L)};
        int iAtr = A00(this).Atr(A07, 0);
        if (iAtr > 0) {
            return iAtr >= 6 || ((InterfaceC17960lN) this.A00.A00.get()).now() - A00(this).AxM(A03, 0L) < ((long) iArr[iAtr]) * 86400000;
        }
        return false;
    }
}
