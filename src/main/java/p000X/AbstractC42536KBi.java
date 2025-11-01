package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.model.SavedRepliesKeyboardOpenParams;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.p057ui.SwipeableSavedRepliesTrayKeyboardView;
import com.facebook.messaging.tabbedpager.TabbedPageIndicator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomViewPager;
import com.facebook.widget.recyclerview.ContentWrappingLinearLayoutManager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Optional;
import redex.C$StoreFenceHelper;

/* renamed from: X.KBi */
/* loaded from: classes8.dex */
public abstract class AbstractC42536KBi implements InterfaceC164997nA {
    public View A00;
    public ComposerInitParamsSpec$ComposerLaunchSource A01 = ComposerInitParamsSpec$ComposerLaunchSource.A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A01(ViewGroup viewGroup) throws Resources.NotFoundException {
        int i;
        boolean z;
        C39211IjH c39211IjH;
        if (!(this instanceof C38763IYa)) {
            if (this instanceof C38764IYb) {
                return ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0781);
            }
            if (!(this instanceof C38766IYd)) {
                C38765IYc c38765IYc = (C38765IYc) this;
                C24750yX.A0G(viewGroup, 0);
                C39211IjH c39211IjH2 = new C39211IjH(AbstractC93734aB.A0B(viewGroup));
                c39211IjH2.A0E(C01932._name_removed__res_0x7f1e045e);
                RecyclerView recyclerView = (RecyclerView) AbstractC36436HSr.A0M(c39211IjH2, R.id._name_removed__res_0x7f0b0ed0);
                Context contextA0B = AbstractC93734aB.A0B(recyclerView);
                ContentWrappingLinearLayoutManager contentWrappingLinearLayoutManager = new ContentWrappingLinearLayoutManager(contextA0B, 1);
                ((AutoMeasureLinearLayoutManager) contentWrappingLinearLayoutManager).A00 = true;
                recyclerView.A1G(contentWrappingLinearLayoutManager);
                C37534HsT c37534HsT = new C37534HsT();
                c37534HsT.A01 = contextA0B;
                c37534HsT.A02 = AbstractC22352AkD.A06(contextA0B.getColor(C01872._name_removed__res_0x7f18004f));
                c37534HsT.A00 = contextA0B.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19002f);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39211IjH2.A01 = c37534HsT;
                recyclerView.A1E(c37534HsT);
                c39211IjH2.A00 = recyclerView;
                C37512Hs7 c37512Hs7 = c38765IYc.A03;
                C24750yX.A0G(c37512Hs7, 0);
                RecyclerView recyclerView2 = c39211IjH2.A00;
                if (recyclerView2 != null) {
                    recyclerView2.A19(c37512Hs7);
                    c39211IjH2.A0F(c38765IYc.A06);
                    c39211IjH = c39211IjH2;
                    if (C18N.A1X(C1CO.A08(), 36313256998017924L)) {
                        RecyclerView recyclerView3 = c39211IjH2.A00;
                        if (recyclerView3 != null) {
                            recyclerView3.A1D(null);
                            return c39211IjH2;
                        }
                    }
                }
                C24750yX.A0O("recyclerView");
                throw C0RU.createAndThrow();
            }
            Context context = viewGroup.getContext();
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, C01942._name_removed__res_0x7f1f035f);
            C39224Ijo c39224Ijo = new C39224Ijo(contextThemeWrapper);
            c39224Ijo.A00 = -1;
            c39224Ijo.A0I = (C45761zk) AbstractC22354AkF.A0u();
            c39224Ijo.A0H = (C02P) AbstractC93734aB.A11();
            c39224Ijo.A0U = (C37628Hu1) AbstractC272018e.A05(115414);
            Context context2 = c39224Ijo.getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes((AttributeSet) null, AbstractC43441vY.A2P);
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, false);
                i = C01932._name_removed__res_0x7f1e078d;
                if (!z2) {
                    i = C01932._name_removed__res_0x7f1e078a;
                }
            }
            c39224Ijo.A0E(i);
            c39224Ijo.A08 = ECG.A08(c39224Ijo, R.id._name_removed__res_0x7f0b0de6);
            c39224Ijo.A0B = (RecyclerView) AbstractC07540Bh.A02(c39224Ijo, R.id._name_removed__res_0x7f0b1631);
            c39224Ijo.A03 = AbstractC07540Bh.A02(c39224Ijo, R.id._name_removed__res_0x7f0b152a);
            c39224Ijo.A06 = (ImageButton) AbstractC07540Bh.A02(c39224Ijo, R.id._name_removed__res_0x7f0b1528);
            c39224Ijo.A09 = ECG.A08(c39224Ijo, R.id._name_removed__res_0x7f0b1529);
            c39224Ijo.A02 = AbstractC07540Bh.A02(c39224Ijo, R.id._name_removed__res_0x7f0b07c5);
            c39224Ijo.A05 = (ImageButton) AbstractC07540Bh.A02(c39224Ijo, R.id._name_removed__res_0x7f0b07c3);
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextThemeWrapper, 65552));
            ImageButton imageButton = c39224Ijo.A05;
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, -1);
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(resourceId, new int[]{android.R.attr.src});
                if ((!typedArrayObtainStyledAttributes2.hasValue(0) || typedArrayObtainStyledAttributes2.getResourceId(0, -1) == -1) && C02P.A0Q.equals(c39224Ijo.A0H)) {
                    AbstractC36436HSr.A1F(imageButton, EnumC34131dQ.A5n, c39224Ijo.A0I);
                }
                typedArrayObtainStyledAttributes2.recycle();
            }
            c39224Ijo.A07 = ECG.A08(c39224Ijo, R.id._name_removed__res_0x7f0b07c4);
            c39224Ijo.A0X = (CustomViewPager) AbstractC07540Bh.A02(c39224Ijo, R.id._name_removed__res_0x7f0b186b);
            c39224Ijo.A0T = (TabbedPageIndicator) AbstractC07540Bh.A02(c39224Ijo, R.id._name_removed__res_0x7f0b107e);
            c39224Ijo.A04 = AbstractC36436HSr.A0O(c39224Ijo, R.id._name_removed__res_0x7f0b163e);
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                z = typedArrayObtainStyledAttributes.getBoolean(5, false);
            }
            c39224Ijo.A0b = z;
            AutoMeasureLinearLayoutManager autoMeasureLinearLayoutManager = new AutoMeasureLinearLayoutManager(contextThemeWrapper);
            autoMeasureLinearLayoutManager.A00 = true;
            c39224Ijo.A0A = autoMeasureLinearLayoutManager;
            autoMeasureLinearLayoutManager.A00 = false;
            autoMeasureLinearLayoutManager.A1y(0);
            c39224Ijo.A0B.A1G(c39224Ijo.A0A);
            c39224Ijo.A0B.A1D(new C43621vt());
            if (typedArrayObtainStyledAttributes.peekValue(0) != null) {
                c39224Ijo.A0Y = AbstractC79683n4.A01(contextThemeWrapper, typedArrayObtainStyledAttributes, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                int color = typedArrayObtainStyledAttributes.getColor(1, 0);
                if (c39224Ijo.A05.getDrawable() != null) {
                    c39224Ijo.A05.getDrawable().setColorFilter(color, PorterDuff.Mode.SRC_IN);
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                c39224Ijo.A0Z = typedArrayObtainStyledAttributes.getBoolean(2, false);
            }
            typedArrayObtainStyledAttributes.recycle();
            c39224Ijo.setOrientation(1);
            c39224Ijo.A0X.A0T(c39224Ijo.A0U);
            c39224Ijo.A0V = LightColorScheme.A00();
            c39224Ijo.A0C = fbUserSessionA0N;
            c39224Ijo.A0J = AbstractC36435HSq.A0s(495);
            c39224Ijo.A0W = (InterfaceC77103i2) C272118f.A01(66287);
            c39224Ijo.A0L = AbstractC93744aC.A0F();
            c39224Ijo.A0P = (ViewOnTouchListenerC42245K0c) AbstractC272018e.A05(115363);
            c39224Ijo.A0M = AbstractC93734aB.A0L(c39224Ijo.A0C, 69490);
            c39224Ijo.A0E = (C28251Dj) C28231Dh.A01(context2, 16473);
            c39224Ijo.A0Q = (JWV) AbstractC272018e.A05(114908);
            c39224Ijo.A0K = C271918d.A00(65947);
            c39224Ijo.A0F = (C34911ev) C272118f.A01(67673);
            if (c39224Ijo.getBackground() == null) {
                C18Q.A0L(context2, c39224Ijo, C01872._name_removed__res_0x7f18010d);
            }
            c39224Ijo.A0P.A00 = new C40612JLd(c39224Ijo);
            c39224Ijo.A05.setVisibility(0);
            c39224Ijo.A02.setVisibility(c39224Ijo.A0Z ? 8 : 0);
            C39224Ijo.A02(c39224Ijo);
            c39224Ijo.A05.setOnTouchListener(c39224Ijo.A0P);
            c39224Ijo.A05.setOnClickListener(K09.A00(c39224Ijo, 52));
            c39224Ijo.A05.setContentDescription(context2.getString(2132019058));
            c39224Ijo.A0D = AbstractC93734aB.A0N(new C1Dq(c39224Ijo.A0E), new HTU(c39224Ijo, 4), "com.facebook.orca.ACTION_OMNISTORE_USER_PREFS_UPDATED");
            String strA00 = AbstractC22351AkC.A00(146);
            c39224Ijo.setTag(R.id._name_removed__res_0x7f0b0104, CallerContext.A0A(c39224Ijo.getClass(), strA00, strA00));
            return c39224Ijo;
        }
        C24750yX.A0G(viewGroup, 0);
        IYR iyr = new IYR(AbstractC93734aB.A0B(viewGroup), null, 0);
        iyr.A0T(C01932._name_removed__res_0x7f1e0776);
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = (SwipeableMediaTrayContainerView) AbstractC07540Bh.A02(iyr, R.id._name_removed__res_0x7f0b15ff);
        iyr.A01 = swipeableMediaTrayContainerView;
        KCJ kcj = new KCJ(iyr);
        swipeableMediaTrayContainerView.A04 = kcj;
        swipeableMediaTrayContainerView.A0U().A0U = kcj;
        iyr.removeView(iyr.A01);
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView2 = iyr.A01;
        iyr.A0Z(swipeableMediaTrayContainerView2, AbstractC07540Bh.A02(swipeableMediaTrayContainerView2, R.id._name_removed__res_0x7f0b160c));
        C42529KBb c42529KBb = new C42529KBb(iyr, 0);
        ExpandableBottomSheetContainer expandableBottomSheetContainer = ((AbstractC39182Ii6) iyr).A04;
        c39211IjH = iyr;
        if (expandableBottomSheetContainer != null) {
            expandableBottomSheetContainer.A01 = c42529KBb;
            expandableBottomSheetContainer.A05 = true;
            c39211IjH = iyr;
        }
        return c39211IjH;
    }

    @Override // p000X.InterfaceC164997nA
    public void AFd() {
        if (this instanceof C38763IYa) {
            View view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((IYR) view).A01;
            C37524HsJ c37524HsJ = swipeableMediaTrayContainerView.A09;
            if (c37524HsJ == null) {
                C24750yX.A0O("swipeableMediaTrayPickerGridAdapter");
                throw C0RU.createAndThrow();
            }
            c37524HsJ.A0J();
            SwipeableMediaTrayContainerView.A01(AbstractC36439HSu.A0H(swipeableMediaTrayContainerView), swipeableMediaTrayContainerView);
        }
    }

    @Override // p000X.InterfaceC164997nA
    public boolean Bqr() {
        View view;
        if (this instanceof C38764IYb) {
            view = this.A00;
            C06D.A02(view);
        } else {
            if (!(this instanceof C38763IYa)) {
                return false;
            }
            view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
        }
        return ((AbstractC39182Ii6) view).A0f();
    }

    @Override // p000X.InterfaceC164997nA
    public void CAw() {
        View view;
        if (this instanceof C38764IYb) {
            view = this.A00;
            C06D.A02(view);
        } else {
            if (!(this instanceof C38763IYa)) {
                if (this instanceof C38765IYc) {
                    C38765IYc c38765IYc = (C38765IYc) this;
                    ReqContext reqContextA04 = C03H.A04("MoreDrawerKeyboard", 0);
                    try {
                        AbstractC29061Hl.A06(c38765IYc.A00, 115344);
                        C95N.A00(C72M.A0A, null);
                        if (reqContextA04 != null) {
                            reqContextA04.close();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(reqContextA04, th);
                            throw th2;
                        }
                    }
                }
                return;
            }
            view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
        }
        ((AbstractC39182Ii6) view).A0W();
    }

    @Override // p000X.InterfaceC164997nA
    public void CAx() {
        C34406GPw c34406GPw;
        if (this instanceof C38764IYb) {
            View view = this.A00;
            C06D.A02(view);
            C39189IiE c39189IiE = ((SwipeableSavedRepliesTrayKeyboardView) view).A02;
            if (c39189IiE == null || (c34406GPw = c39189IiE.A0A) == null) {
                return;
            }
            FbUserSession fbUserSession = c34406GPw.A02;
            c34406GPw.A03.DGl();
            ((C34422GQo) C1C7.A04(fbUserSession, 83014)).A05();
        }
    }

    @Override // p000X.InterfaceC164997nA
    public void CB1() {
        C37518HsD c37518HsD;
        I02 i02;
        View view;
        if (this instanceof C38763IYa) {
            view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            if (!(this instanceof C38764IYb)) {
                if (this instanceof C38766IYd) {
                    View view2 = this.A00;
                    C06D.A02(view2);
                    C42604KDy c42604KDy = ((C39224Ijo) view2).A0N;
                    if (c42604KDy != null) {
                        Iterator it = c42604KDy.A09.iterator();
                        while (it.hasNext()) {
                            I02 i022 = ((C37518HsD) it.next()).A09;
                            if (i022 != null && i022.A0Y) {
                                i022.A07();
                            }
                        }
                        C39198Iiw c39198Iiw = c42604KDy.A06;
                        if (c39198Iiw == null || (c37518HsD = c39198Iiw.A06) == null || (i02 = c37518HsD.A09) == null || !i02.A0Y) {
                            return;
                        }
                        i02.A07();
                        return;
                    }
                    return;
                }
                return;
            }
            view = this.A00;
            C06D.A02(view);
        }
        ((AbstractC39182Ii6) view).A0X();
    }

    @Override // p000X.InterfaceC164997nA
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
    }

    @Override // p000X.InterfaceC164997nA
    public void CB4(ParcelableSecondaryData parcelableSecondaryData) {
        SavedRepliesKeyboardOpenParams savedRepliesKeyboardOpenParams;
        if (!(this instanceof C38764IYb)) {
            if (this instanceof C38763IYa) {
                View view = this.A00;
                if (view == null) {
                    throw AnonymousClass001.A0O();
                }
                ((AbstractC39182Ii6) view).A0Y();
                return;
            }
            return;
        }
        View view2 = this.A00;
        C06D.A02(view2);
        SwipeableSavedRepliesTrayKeyboardView swipeableSavedRepliesTrayKeyboardView = (SwipeableSavedRepliesTrayKeyboardView) view2;
        AbstractC1072652a.A01(((AbstractC39182Ii6) swipeableSavedRepliesTrayKeyboardView).A04);
        if (parcelableSecondaryData == null || (savedRepliesKeyboardOpenParams = (SavedRepliesKeyboardOpenParams) ParcelableSecondaryData.A01(parcelableSecondaryData, SavedRepliesKeyboardOpenParams.class, null)) == null) {
            return;
        }
        SwipeableSavedRepliesTrayKeyboardView.A01(savedRepliesKeyboardOpenParams, swipeableSavedRepliesTrayKeyboardView);
    }

    @Override // p000X.InterfaceC164997nA
    public void CB7() {
        AbstractC39182Ii6 abstractC39182Ii6;
        if (this instanceof C38763IYa) {
            View view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            abstractC39182Ii6 = (AbstractC39182Ii6) view;
        } else {
            if (!(this instanceof C38764IYb)) {
                if (this instanceof C38766IYd) {
                    View view2 = this.A00;
                    C06D.A02(view2);
                    C39224Ijo c39224Ijo = (C39224Ijo) view2;
                    if (c39224Ijo.A0G == null || c39224Ijo.A01 == ((C201289gp) c39224Ijo.A0M.get()).A00()) {
                        return;
                    }
                    C39224Ijo.A00(c39224Ijo);
                    return;
                }
                return;
            }
            View view3 = this.A00;
            C06D.A02(view3);
            abstractC39182Ii6 = (AbstractC39182Ii6) view3;
            AbstractC1072652a.A01(abstractC39182Ii6.A04);
        }
        abstractC39182Ii6.A0Y();
    }

    @Override // p000X.InterfaceC164997nA
    public void Cp4(Uri uri) {
        if (this instanceof C38763IYa) {
            C24750yX.A0G(uri, 0);
            View view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            C37524HsJ c37524HsJ = ((IYR) view).A01.A09;
            if (c37524HsJ == null) {
                C24750yX.A0O("swipeableMediaTrayPickerGridAdapter");
                throw C0RU.createAndThrow();
            }
            Optional optionalFindFirst = c37524HsJ.A0K.stream().filter(new C50220OHg(uri, 1)).findFirst();
            C24750yX.A0C(optionalFindFirst);
            optionalFindFirst.ifPresent(new C43222Kb9(ECJ.A0A(c37524HsJ.A03), c37524HsJ));
        }
    }

    @Override // p000X.InterfaceC164997nA
    public void CsU(Bundle bundle) {
    }

    @Override // p000X.InterfaceC164997nA
    public Bundle Cti() {
        return null;
    }

    @Override // p000X.InterfaceC164997nA
    public void CxQ(MigColorScheme migColorScheme) {
        C4K7 c4k7;
        View view;
        if (this instanceof C38763IYa) {
            C24750yX.A0G(migColorScheme, 0);
            view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            if (!(this instanceof C38764IYb)) {
                if (this instanceof C38766IYd) {
                    View view2 = this.A00;
                    C06D.A02(view2);
                    C39224Ijo c39224Ijo = (C39224Ijo) view2;
                    if (c39224Ijo.A0V == migColorScheme) {
                        return;
                    }
                    c39224Ijo.A0V = migColorScheme;
                    AbstractC165617oR.A11(c39224Ijo, migColorScheme.Ap2());
                    int iB7P = migColorScheme.B7P();
                    if (c39224Ijo.A05.getDrawable() != null) {
                        c39224Ijo.A05.getDrawable().setColorFilter(iB7P, PorterDuff.Mode.SRC_IN);
                    }
                    AbstractC165617oR.A11(c39224Ijo.A02, migColorScheme.Aw9());
                    AbstractC165617oR.A11(c39224Ijo.A0T, migColorScheme.Aw9());
                    TabbedPageIndicator tabbedPageIndicator = c39224Ijo.A0T;
                    int iB7P2 = migColorScheme.B7P();
                    if (iB7P2 == 0) {
                        iB7P2 = tabbedPageIndicator.A01;
                    }
                    tabbedPageIndicator.A0A.setColor(iB7P2);
                    tabbedPageIndicator.invalidate();
                    AbstractC165617oR.A11(c39224Ijo, migColorScheme.Ap2());
                    C42604KDy c42604KDy = c39224Ijo.A0N;
                    if (c42604KDy == null) {
                        return;
                    }
                    c42604KDy.A00(migColorScheme);
                    c4k7 = c39224Ijo.A0S;
                } else {
                    if (!(this instanceof C38765IYc)) {
                        return;
                    }
                    C38765IYc c38765IYc = (C38765IYc) this;
                    C24750yX.A0G(migColorScheme, 0);
                    if (c38765IYc.A06 == migColorScheme) {
                        return;
                    }
                    c38765IYc.A06 = migColorScheme;
                    View view3 = ((AbstractC42536KBi) c38765IYc).A00;
                    if (!(view3 instanceof C39211IjH)) {
                        return;
                    }
                    ((C39211IjH) view3).A0F(migColorScheme);
                    C37512Hs7 c37512Hs7 = c38765IYc.A03;
                    c37512Hs7.A07 = migColorScheme;
                    c4k7 = c37512Hs7;
                }
                c4k7.A07();
                return;
            }
            view = this.A00;
            C06D.A02(view);
        }
        ((AbstractC39182Ii6) view).A0c(migColorScheme);
    }

    @Override // p000X.InterfaceC164997nA
    public void CxY(ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource) {
        if (!(this instanceof C38763IYa)) {
            C24750yX.A0G(composerInitParamsSpec$ComposerLaunchSource, 0);
            this.A01 = composerInitParamsSpec$ComposerLaunchSource;
            return;
        }
        C24750yX.A0G(composerInitParamsSpec$ComposerLaunchSource, 0);
        View view = this.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((IYR) view).A01;
        swipeableMediaTrayContainerView.A02 = composerInitParamsSpec$ComposerLaunchSource;
        swipeableMediaTrayContainerView.A0U().A0R = composerInitParamsSpec$ComposerLaunchSource;
    }

    @Override // p000X.InterfaceC164997nA
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        if (this instanceof C38763IYa) {
            C24750yX.A0G(interfaceC187048r6, 0);
            View view = this.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            IYR iyr = (IYR) view;
            if (C24750yX.areEqual(iyr.A00, interfaceC187048r6)) {
                return;
            }
            iyr.A00 = interfaceC187048r6;
            MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
            C24750yX.A0C(migColorSchemeB0P);
            iyr.A0c(migColorSchemeB0P);
            SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = iyr.A01;
            AbstractC36439HSu.A19(swipeableMediaTrayContainerView);
            MigColorScheme migColorSchemeB0P2 = interfaceC187048r6.B0P();
            C24750yX.A0C(migColorSchemeB0P2);
            SwipeableMediaTrayContainerView.A04(swipeableMediaTrayContainerView, migColorSchemeB0P2);
            SwipeableMediaTrayContainerView.A03(swipeableMediaTrayContainerView);
            swipeableMediaTrayContainerView.A03 = interfaceC187048r6;
        }
    }

    @Override // p000X.InterfaceC164997nA
    public boolean D7b() {
        return false;
    }

    @Override // p000X.InterfaceC164997nA
    public boolean D84() {
        if (!(this instanceof C38764IYb)) {
            return false;
        }
        C06D.A02(this.A00);
        return !((AbstractC39182Ii6) r0).A0g();
    }

    @Override // p000X.InterfaceC164997nA
    public boolean D8K() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x009c  */
    @Override // p000X.InterfaceC164997nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJT(C180208df c180208df) throws Resources.NotFoundException {
        boolean z;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        if (this instanceof C38763IYa) {
            C38763IYa c38763IYa = (C38763IYa) this;
            if (c180208df != null) {
                View view = ((AbstractC42536KBi) c38763IYa).A00;
                if (view == null) {
                    throw AnonymousClass001.A0O();
                }
                FbUserSession fbUserSession = c38763IYa.A00;
                C24750yX.A0G(fbUserSession, 0);
                SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((IYR) view).A01;
                ThreadKey threadKey3 = c180208df.A01;
                C24750yX.A0C(threadKey3);
                swipeableMediaTrayContainerView.A0Y(fbUserSession, threadKey3, c180208df.A02);
                C39195Iiq c39195IiqA0U = swipeableMediaTrayContainerView.A0U();
                Capabilities capabilities = c180208df.A04;
                C24750yX.A0C(capabilities);
                c39195IiqA0U.A0h = capabilities;
                return;
            }
            return;
        }
        if (this instanceof C38766IYd) {
            C38766IYd c38766IYd = (C38766IYd) this;
            if (c180208df == null || (threadKey2 = c180208df.A01) == null) {
                return;
            }
            c38766IYd.A00 = threadKey2.A06;
            return;
        }
        if (!(this instanceof C38764IYb)) {
            if (this instanceof C38765IYc) {
                C38765IYc c38765IYc = (C38765IYc) this;
                if (c38765IYc.A04 == null) {
                    J54 j54A0K = ((HTL) C273418w.A0D(c38765IYc.A02)).A0K(c38765IYc.A00, new KBU(c38765IYc), c38765IYc.A05);
                    c38765IYc.A04 = j54A0K;
                    c38765IYc.A03.A04 = j54A0K;
                }
                C37512Hs7 c37512Hs7 = c38765IYc.A03;
                AbstractC90674Kz abstractC90674Kz = c38765IYc.A01;
                C24750yX.A0G(abstractC90674Kz, 1);
                c37512Hs7.A0J(((C137006bS) abstractC90674Kz.A00(67875)).A00());
                return;
            }
            return;
        }
        if (c180208df != null && (threadKey = c180208df.A01) != null) {
            View view2 = this.A00;
            C06D.A02(view2);
            C34406GPw c34406GPw = ((SwipeableSavedRepliesTrayKeyboardView) view2).A02.A0A;
            if (c34406GPw != null) {
                User userA00 = ((C48332Ba) C1C7.A04(c34406GPw.A02, 65744)).A00(UserKey.A00(Long.valueOf(threadKey.A02)));
                if (userA00 != null) {
                    String str = userA00.A0a.firstName;
                    String str2 = c34406GPw.A0E;
                    if (str2 == null || !str2.equals(str)) {
                        c34406GPw.A0E = str;
                        C34406GPw.A01(c34406GPw);
                    }
                }
            }
        }
        View view3 = this.A00;
        C06D.A02(view3);
        SwipeableSavedRepliesTrayKeyboardView swipeableSavedRepliesTrayKeyboardView = (SwipeableSavedRepliesTrayKeyboardView) view3;
        ThreadSummary threadSummary = c180208df != null ? c180208df.A02 : null;
        C39189IiE c39189IiE = swipeableSavedRepliesTrayKeyboardView.A02;
        if (c39189IiE != null) {
            if (threadSummary != null) {
                z = AbstractC118605iD.A01(threadSummary) ? false : true;
            }
            C40213J5b c40213J5b = c39189IiE.A07;
            if (c40213J5b != null) {
                Preconditions.checkNotNull(c39189IiE.A00);
                SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = c40213J5b.A03;
                if (swipeableSavedRepliesTrayCreationView == null || swipeableSavedRepliesTrayCreationView.A0F == z) {
                    return;
                }
                swipeableSavedRepliesTrayCreationView.A0F = z;
                SwipeableSavedRepliesTrayCreationView.A01(AbstractC36439HSu.A0I(swipeableSavedRepliesTrayCreationView), swipeableSavedRepliesTrayCreationView);
            }
        }
    }
}
