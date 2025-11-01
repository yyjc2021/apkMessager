package p000X;

import android.R;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;

/* loaded from: classes8.dex */
public final class KZI implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarStatefulItems$createStatefulBackgroundDrawable$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ EnumC39816IvN A02;
    public final /* synthetic */ InterfaceC881248q A03;
    public final /* synthetic */ C62O A04;
    public final /* synthetic */ C03G A05;

    public KZI(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, EnumC39816IvN enumC39816IvN, InterfaceC881248q interfaceC881248q, C62O c62o, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A05 = c03g;
        this.A02 = enumC39816IvN;
        this.A03 = interfaceC881248q;
        this.A00 = c41922Jrn;
        this.A04 = c62o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41681s6 c41681s6AgU;
        int iA03;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_stateful_background");
            C03G c03g = this.A05;
            C62O c62oA0j = AbstractC36438HSt.A0j();
            int iOrdinal = this.A02.ordinal();
            if (iOrdinal == 0) {
                c41681s6AgU = this.A03.AgU();
                iA03 = AbstractC22353AkE.A03(c41681s6AgU.A0C, EnumC41571rt.A11);
            } else if (iOrdinal == 2) {
                c41681s6AgU = this.A03.AgU();
                iA03 = AbstractC22353AkE.A03(c41681s6AgU.A0C, EnumC41571rt.A12);
            } else if (iOrdinal != 3) {
                c41681s6AgU = this.A03.AgU();
                iA03 = AbstractC22353AkE.A03(c41681s6AgU.A0C, EnumC41571rt.A11);
            } else {
                c41681s6AgU = this.A03.AgU();
                iA03 = AbstractC22353AkE.A03(c41681s6AgU.A0C, EnumC41571rt.A0n);
            }
            c62oA0j.setColor(iA03);
            AbstractC36440HSv.A0t(c62oA0j, this.A00, EnumC40026Iyq.A0c, c41681s6AgU);
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_pressed, R.attr.state_enabled};
            C62O c62o = this.A04;
            stateListDrawable.addState(iArr, new LayerDrawable(new C62O[]{c62o, c62oA0j}));
            stateListDrawable.addState(new int[]{R.attr.state_enabled}, c62o);
            stateListDrawable.setEnterFadeDuration(0);
            stateListDrawable.setExitFadeDuration(100);
            AbstractC36438HSt.A1K(c41797Jnk, stateListDrawable, "sub_navigation_bar_create_stateful_background", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "sub_navigation_bar_create_stateful_background");
            throw th;
        }
    }
}
