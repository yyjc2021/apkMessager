package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.DFe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC27931DFe implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f1196$t;
    public final Object A00;
    public final Object A01;

    public ViewTreeObserverOnGlobalLayoutListenerC27931DFe(Object obj, Object obj2, int i) {
        this.f1196$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws NumberFormatException {
        View view;
        int i;
        switch (this.f1196$t) {
            case 0:
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A01;
                Resources resourcesA05 = AbstractC93744aC.A05(generatedThemeCreationFragment);
                C24750yX.A0C(resourcesA05);
                int iA03 = C0CS.A03(resourcesA05, 12.0f);
                if (generatedThemeCreationFragment.A0P == null) {
                    View view2 = (View) this.A00;
                    float f = iA03;
                    generatedThemeCreationFragment.A0P = Float.valueOf((view2.getWidth() - f) / (view2.getHeight() - f));
                }
                view = (View) this.A00;
                break;
            case 1:
                C27793D4m c27793D4m = (C27793D4m) this.A01;
                view = (View) this.A00;
                c27793D4m.A00 = view.getMeasuredHeight();
                break;
            default:
                View view3 = (View) this.A00;
                view3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                View viewFindViewById = view3.findViewById(R.id._name_removed__res_0x7f0b1284);
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A01;
                ViewPager2 viewPager2 = (ViewPager2) viewFindViewById;
                AbstractC272018e.A05(147958);
                int height = viewPager2.getChildAt(0).getHeight() - ((int) AbstractC93744aC.A05(msgrQuicksnapViewerFragment).getDimension(C01882._name_removed__res_0x7f190002));
                int width = viewPager2.getChildAt(0).getWidth();
                if (height > width) {
                    height = width;
                }
                double dimension = height - ((int) AbstractC93744aC.A05(msgrQuicksnapViewerFragment).getDimension(C01882._name_removed__res_0x7f190020));
                double radians = Math.toRadians(6.0d);
                double dCos = Math.cos(radians) + Math.sin(radians);
                if (dCos == 0.0d || (i = (int) (dimension / dCos)) <= 0) {
                    C18960nH.A0E("MsgrQuicksnapViewerFragment", "measuredWidth is negative, returning 1");
                    i = 1;
                }
                int dimension2 = (int) AbstractC93744aC.A05(msgrQuicksnapViewerFragment).getDimension(2132344973);
                if (i > dimension2) {
                    i = dimension2;
                }
                LithoView lithoView = msgrQuicksnapViewerFragment.A01;
                if (lithoView != null) {
                    long jA07 = AbstractC165617oR.A07(i);
                    C24087Ba8 c24087Ba8 = new C24087Ba8();
                    c24087Ba8.A00 = jA07;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24087Ba8);
                }
                CRT crt = new CRT();
                crt.A00 = viewPager2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                viewPager2.A07(new C37631Hu6(msgrQuicksnapViewerFragment, 1));
                C4MP c4mp = (C4MP) C273418w.A0D(msgrQuicksnapViewerFragment.A0J);
                FbUserSession fbUserSession = msgrQuicksnapViewerFragment.A0C;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapViewerFragment.A0E);
                C26989Cmr c26989Cmr = (C26989Cmr) C273418w.A0D(msgrQuicksnapViewerFragment.A0G);
                C26990Cms c26990Cms = (C26990Cms) C273418w.A0D(msgrQuicksnapViewerFragment.A0L);
                C27844D9j c27844D9j = (C27844D9j) C273418w.A0D(msgrQuicksnapViewerFragment.A0K);
                C22449Alp c22449Alp = new C22449Alp(4, viewPager2, msgrQuicksnapViewerFragment);
                C29067Dmc c29067Dmc = new C29067Dmc(msgrQuicksnapViewerFragment.A0P.getValue(), 8);
                C29672DwR c29672DwRA00 = C29672DwR.A00(msgrQuicksnapViewerFragment, 37);
                C29672DwR c29672DwRA002 = C29672DwR.A00(msgrQuicksnapViewerFragment, 38);
                AbstractC272018e.A0F(c4mp);
                try {
                    C24750yX.A0H(fbUserSession, 1, migColorSchemeA0o);
                    AbstractC22360AkL.A1P(c26989Cmr, c26990Cms);
                    C24750yX.A0G(c27844D9j, 8);
                    C23179AyX c23179AyX = new C23179AyX(C23179AyX.A0C);
                    c23179AyX.A01 = fbUserSession;
                    c23179AyX.A07 = migColorSchemeA0o;
                    c23179AyX.A00 = i;
                    c23179AyX.A02 = crt;
                    c23179AyX.A03 = msgrQuicksnapViewerFragment;
                    c23179AyX.A05 = c26989Cmr;
                    c23179AyX.A06 = c26990Cms;
                    c23179AyX.A04 = c27844D9j;
                    c23179AyX.A0A = c22449Alp;
                    c23179AyX.A0B = c29067Dmc;
                    c23179AyX.A08 = c29672DwRA00;
                    c23179AyX.A09 = c29672DwRA002;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    msgrQuicksnapViewerFragment.A04 = c23179AyX;
                    viewPager2.A06(c23179AyX);
                    viewPager2.setClipChildren(false);
                    viewPager2.setClipToPadding(false);
                    viewPager2.A01 = 3;
                    viewPager2.A04.requestLayout();
                    View childAt = viewPager2.getChildAt(0);
                    C24750yX.A0K(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setOverScrollMode(2);
                    viewGroup.setClipToPadding(false);
                    viewGroup.setClipChildren(false);
                    Resources resources = viewPager2.getResources();
                    int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190020) + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                    DH3 dh3 = new DH3();
                    dh3.A00.add(new DH4(viewPager2, dimensionPixelSize));
                    viewPager2.A08(dh3);
                    viewPager2.post(new De9(viewPager2));
                    View viewA0G = AbstractC22353AkE.A0G(view3, R.id._name_removed__res_0x7f0b1284);
                    View viewFindViewById2 = view3.findViewById(R.id._name_removed__res_0x7f0b1877);
                    View viewFindViewById3 = view3.findViewById(R.id._name_removed__res_0x7f0b1878);
                    DFH.A02(viewFindViewById2, viewA0G, 109);
                    viewFindViewById3.setOnClickListener(DFI.A01(viewA0G, msgrQuicksnapViewerFragment, 53));
                    AbstractC42681u7.A02(null, null, new C22380Akg(AbstractC22353AkE.A0G(view3, R.id._name_removed__res_0x7f0b1284), msgrQuicksnapViewerFragment, (InterfaceC09350Kg) null, 49), AbstractC22355AkG.A0D(msgrQuicksnapViewerFragment), 3);
                    AbstractC42681u7.A02(null, null, new AWo(1, null), AbstractC22356AkH.A13(msgrQuicksnapViewerFragment), 3);
                    return;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
