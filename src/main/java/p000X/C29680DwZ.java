package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.mediapicker.standalone.composer.fragment.StandaloneMediaPickerFragment;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DwZ */
/* loaded from: classes6.dex */
public final class C29680DwZ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1510$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29680DwZ(Object obj, int i) {
        super(0);
        this.f1510$t = i;
        this.A00 = obj;
    }

    public static Object A00(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return C2J4.A00(c479229a, new C29680DwZ(obj, i), objArr);
    }

    public static C0K4 A01(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29680DwZ(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        String strA0g;
        String str;
        C24506Bgt c24506Bgt;
        switch (this.f1510$t) {
            case 0:
                DXI dxi = (DXI) this.A00;
                C146756t5 c146756t5A05 = DXI.A05(dxi);
                ThreadKey threadKey = dxi.A0N;
                if (ThreadKey.A0W(threadKey)) {
                    i = 15;
                } else {
                    i = 16;
                    if (ThreadKey.A0X(threadKey)) {
                        i = 201;
                    }
                }
                return c146756t5A05.AWX(dxi.A0Z, null, null, null, i, 0);
            case 1:
                DXI dxi2 = (DXI) this.A00;
                return dxi2.A0X().A01(dxi2.A01);
            case 2:
                AbstractC272018e.A05(69014);
                return new C112155Ng(((DXI) this.A00).A0N);
            case 3:
                return new C28171DOv((StandaloneMediaPickerFragment) this.A00);
            case 4:
            case 34:
                ((C09Z) this.A00).A0z();
                return C0Es.A00;
            case 5:
                StandaloneMediaPickerFragment standaloneMediaPickerFragment = (StandaloneMediaPickerFragment) this.A00;
                C93834aM c93834aMA0X = AbstractC22361AkM.A0X(standaloneMediaPickerFragment);
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(standaloneMediaPickerFragment, 66205);
                LithoView lithoView = standaloneMediaPickerFragment.A02;
                if (lithoView != null) {
                    c93834aMA0X.A03(lithoView, migColorScheme, AbstractC22354AkF.A0x(standaloneMediaPickerFragment, 2132033390));
                    return C0Es.A00;
                }
                str = "gridView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 6:
                return new C28147DNx((StandaloneMediaPickerFragment) this.A00);
            case 7:
                return ((ReshareHubTabModel) C18N.A0p((List) this.A00)).A03;
            case 8:
                JMD jmd = ((C41706Jm9) this.A00).A09;
                if (jmd != null) {
                    SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = jmd.A00;
                    ThreadKey threadKey2 = swipeableMediaTrayContainerView.A0A;
                    C0X0 c0x0 = swipeableMediaTrayContainerView.A01;
                    if (threadKey2 != null && c0x0 != null) {
                        C273318u.A05(AbstractC93734aB.A0B(swipeableMediaTrayContainerView), 66735);
                        C28051Cd c28051Cd = A28.A07;
                        SharedAlbumNuxFragment.A03.A00(c0x0, threadKey2, false);
                    }
                }
                return C0Es.A00;
            case 9:
            case 10:
            case 11:
                C37524HsJ c37524HsJ = ((C39195Iiq) this.A00).A0a;
                FbUserSession fbUserSession = C19p.A07;
                C273418w.A0E(c37524HsJ.A0A).execute(new RunnableC28734Dfv(C273418w.A04(c37524HsJ.A0E), c37524HsJ));
                return C0Es.A00;
            case 12:
                return AbstractC22355AkG.A0H(440).A0g(((C53497QKg) this.A00).A01);
            case 13:
                return AbstractC22355AkG.A0H(441).A0h(((C53497QKg) this.A00).A01);
            case 14:
                C27638Cz5 c27638Cz5 = (C27638Cz5) this.A00;
                Context context = c27638Cz5.A01;
                return ((C186188pa) C273318u.A05(context, 163)).A07(context, c27638Cz5.A05);
            case 15:
                FbUserSession fbUserSession2 = ((MediaViewFragment) this.A00).A0A;
                if (fbUserSession2 != null) {
                    return new CAh(fbUserSession2);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 16:
                return new C28144DNu((C24789BlS) this.A00);
            case 17:
                FbUserSession fbUserSession3 = ((MediaGridViewFragment) this.A00).A01;
                if (fbUserSession3 != null) {
                    return C1C7.A05(fbUserSession3, 65996);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 18:
                FbUserSession fbUserSession4 = ((MediaGridViewFragment) this.A00).A01;
                if (fbUserSession4 != null) {
                    return C1C7.A05(fbUserSession4, 82954);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 19:
                return C18P.A0b(C1CO.A03(), 72342809931621546L);
            case 20:
                InterfaceC44555Kyb interfaceC44555Kyb = ((C41971Jsi) this.A00).A0c;
                if (interfaceC44555Kyb != null) {
                    interfaceC44555Kyb.BQC();
                }
                return C0Es.A00;
            case 21:
                return Integer.valueOf(AbstractC22358AkJ.A0J(((C479229a) this.A00).A06).widthPixels);
            case 22:
                ((AbstractC36482HUz) this.A00).A0L();
                return C0Es.A00;
            case 23:
                ThreadKey threadKey3 = ((C24505Bgs) this.A00).A01;
                if (threadKey3 == null || (strA0g = C18O.A0g(threadKey3)) == null) {
                    strA0g = "";
                }
                return new AnonymousClass873(strA0g);
            case 24:
                return AbstractC22352AkD.A07((Fragment) this.A00, R.id._name_removed__res_0x7f0b0dc4);
            case 25:
                FbUserSession fbUserSession5 = ((C23376B5x) this.A00).A00;
                if (fbUserSession5 != null) {
                    return new C27973DGv(fbUserSession5, 0);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 26:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return this.A00;
            case 27:
            case 49:
                return AbstractC22353AkE.A0t(this.A00);
            case 28:
                return AbstractC22360AkL.A0I(this.A00);
            case 29:
                return AbstractC22352AkD.A07((Fragment) this.A00, R.id._name_removed__res_0x7f0b0dc5);
            case 30:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC22359AkK.A0G(this.A00);
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 36:
            default:
                return ((Fragment) this.A00).requireActivity().getDefaultViewModelProviderFactory();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC22358AkJ.A0V(GradientDrawable.Orientation.TOP_BOTTOM, Color.argb(1, 0, 0, 0), Color.argb(225, 0, 0, 0));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC22358AkJ.A0V(GradientDrawable.Orientation.TOP_BOTTOM, Color.argb(225, 0, 0, 0), Color.argb(0, 0, 0, 0));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC22358AkJ.A0V(GradientDrawable.Orientation.TOP_BOTTOM, Color.argb(255, 0, 0, 0), Color.argb(0, 0, 0, 0));
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24680Bjh c24680Bjh = (C24680Bjh) this.A00;
                FbUserSession fbUserSession6 = c24680Bjh.A00;
                MigColorScheme migColorScheme2 = c24680Bjh.A05;
                D9D d9d = c24680Bjh.A04;
                MemoryViewModel memoryViewModel = c24680Bjh.A02;
                String strA0y = AbstractC22354AkF.A0y(AbstractC22358AkJ.A0O(), C0RG.A06, c24680Bjh.A02.A06);
                AbstractC22363AkO.A1U(fbUserSession6, migColorScheme2, d9d, memoryViewModel);
                C24506Bgt c24506Bgt2 = new C24506Bgt();
                c24506Bgt2.A00 = fbUserSession6;
                c24506Bgt2.A03 = migColorScheme2;
                c24506Bgt2.A02 = d9d;
                c24506Bgt2.A01 = memoryViewModel;
                c24506Bgt2.A04 = strA0y;
                c24506Bgt = c24506Bgt2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24506Bgt;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24681Bji c24681Bji = (C24681Bji) this.A00;
                FbUserSession fbUserSession7 = c24681Bji.A00;
                MigColorScheme migColorScheme3 = c24681Bji.A04;
                D9D d9d2 = c24681Bji.A03;
                MemoryViewModel memoryViewModel2 = c24681Bji.A01;
                AbstractC22363AkO.A1U(fbUserSession7, migColorScheme3, d9d2, memoryViewModel2);
                C24382Bet c24382Bet = new C24382Bet();
                c24382Bet.A00 = fbUserSession7;
                c24382Bet.A03 = migColorScheme3;
                c24382Bet.A02 = d9d2;
                c24382Bet.A01 = memoryViewModel2;
                c24506Bgt = c24382Bet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24506Bgt;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24507Bgu c24507Bgu = (C24507Bgu) this.A00;
                float[] fArr = new float[8];
                int i2 = 0;
                do {
                    fArr[i2] = 54.0f;
                    i2++;
                } while (i2 < 8);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(c24507Bgu.A04.BHB());
                return gradientDrawable;
            case 44:
                return AbstractC22358AkJ.A0V(GradientDrawable.Orientation.TOP_BOTTOM, Color.argb(90, 0, 0, 0), Color.argb(0, 0, 0, 0));
            case 45:
                return Integer.valueOf(((C195799La) this.A00).A03.A0K.size());
            case 46:
                C24682Bjj c24682Bjj = (C24682Bjj) this.A00;
                FbUserSession fbUserSession8 = c24682Bjj.A02;
                EnumC198219Yb enumC198219Yb = c24682Bjj.A03;
                C26153CUi c26153CUi = c24682Bjj.A04;
                MigColorScheme migColorScheme4 = c24682Bjj.A05;
                AbstractC22363AkO.A1U(fbUserSession8, enumC198219Yb, c26153CUi, migColorScheme4);
                C24384Bev c24384Bev = new C24384Bev();
                c24384Bev.A00 = fbUserSession8;
                c24384Bev.A01 = enumC198219Yb;
                c24384Bev.A02 = c26153CUi;
                c24384Bev.A03 = migColorScheme4;
                c24506Bgt = c24384Bev;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24506Bgt;
            case 47:
                View view = ((D9D) this.A00).A01;
                str = "view";
                if (view != null) {
                    AbstractC22363AkO.A0y(view);
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
