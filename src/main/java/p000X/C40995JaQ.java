package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JaQ */
/* loaded from: classes8.dex */
public final class C40995JaQ {
    public int A00;
    public int A01;
    public Context A02;
    public ViewPager A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C37629Hu2 A09;
    public JMM A0A;
    public C40899JXc A0B;
    public InterfaceC44554Kya A0C;
    public ThreadKey A0D;
    public MediaMessageItem A0E;
    public Integer A0F;
    public boolean A0G;
    public boolean A0H;

    public static final ImmutableList A00(C40995JaQ c40995JaQ) {
        Integer num = C0RG.A00;
        Integer num2 = c40995JaQ.A0F;
        InterfaceC44554Kya interfaceC44554Kya = c40995JaQ.A0C;
        return num == num2 ? interfaceC44554Kya.BB1() : interfaceC44554Kya.AWC();
    }

    public final View A01(int i) {
        return this.A03.findViewWithTag(AbstractC10760Rg.A0V("position_", i));
    }

    public final View A02(int i) {
        View viewFindViewWithTag = this.A03.findViewWithTag(AbstractC10760Rg.A0V("position_", i));
        return viewFindViewWithTag instanceof C39238IkA ? ((C39238IkA) viewFindViewWithTag).A04() : viewFindViewWithTag;
    }

    public final MediaMessageItem A03() {
        return this.A09.A0J(this.A03.A0I());
    }

    public final void A04() {
        int iA0D = this.A09.A0D();
        for (int i = 0; i < iA0D; i++) {
            View viewA01 = A01(i);
            if (viewA01 instanceof C39238IkA) {
                LithoView lithoView = ((C39238IkA) viewA01).A0J;
                if (lithoView == null) {
                    C24750yX.A0O("reactionsPileView");
                    throw C0RU.createAndThrow();
                }
                lithoView.setVisibility(4);
            }
        }
    }

    public final void A05() {
        C39242IkF c39242IkF;
        FbUserSession fbUserSession = this.A04;
        C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(fbUserSession, 66938);
        c1738489v.A03(null);
        c1738489v.A02 = null;
        c1738489v.mediaMessageListeners.clear();
        int iA0D = this.A09.A0D();
        for (int i = 0; i < iA0D; i++) {
            View viewA01 = A01(i);
            if (viewA01 instanceof C39238IkA) {
                View viewA04 = ((C39238IkA) viewA01).A04();
                if ((viewA04 instanceof C39242IkF) && (c39242IkF = (C39242IkF) viewA04) != null) {
                    ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = c39242IkF.A0C;
                    if (zoomablePhotoMessageVitoView != null) {
                        AbstractC1286864n.A02(zoomablePhotoMessageVitoView);
                    }
                    c39242IkF.A09 = null;
                    c39242IkF.A0B = null;
                }
            }
            if (C18N.A1X(C1CO.A03(), 72340525010064794L) && (viewA01 instanceof C39238IkA)) {
                View viewA042 = ((C39238IkA) viewA01).A04();
                if (viewA042 instanceof C37312HnF) {
                    C37312HnF c37312HnF = (C37312HnF) viewA042;
                    c37312HnF.A05 = null;
                    c37312HnF.A04.A0y();
                }
            }
        }
        if (C18N.A1X(C1CO.A03(), 72340525010064794L)) {
            C37629Hu2 c37629Hu2 = this.A09;
            c37629Hu2.A08 = null;
            this.A0A = null;
            this.A0B = null;
            c37629Hu2.A09 = null;
        }
        MediaMessageItem mediaMessageItem = this.A0E;
        long jA0x = this.A0D.A0x();
        C24750yX.A0G(fbUserSession, 2);
        if (mediaMessageItem == null || mediaMessageItem.BDY() == null) {
            return;
        }
        A5v a5v = (A5v) C1C7.A02(null, fbUserSession, 67021);
        String str = mediaMessageItem.BDY().f3830id;
        C24750yX.A0C(str);
        synchronized (a5v) {
            Long lA01 = A5v.A01(a5v);
            if (lA01 != null && jA0x == lA01.longValue()) {
                C0WF c0wf = a5v.A05;
                if (!A2d.A02((Integer) ((C195009Hp) c0wf.getValue()).A00) && ((Integer) ((C195009Hp) c0wf.getValue()).A00) != C0RG.A0Y && !a5v.A06) {
                    A5v.A04(a5v, str, jA0x);
                }
            }
        }
    }

    public final void A06() {
        int iA0D = this.A09.A0D();
        for (int i = 0; i < iA0D; i++) {
            View viewA01 = A01(i);
            if (viewA01 instanceof C39238IkA) {
                LithoView lithoView = ((C39238IkA) viewA01).A0J;
                if (lithoView == null) {
                    C24750yX.A0O("reactionsPileView");
                    throw C0RU.createAndThrow();
                }
                lithoView.setVisibility(0);
            }
        }
    }

    public final void A07(int i) {
        C40899JXc c40899JXc;
        if (A00(this).isEmpty()) {
            C2R7 c2r7 = new C2R7("media_cache_empty");
            c2r7.A0E("pigeon_reserved_keyword_module", "messaging_media_viewer");
            C35291fi c35291fiA08 = ECH.A08(this.A08);
            if (C37649HuO.A00 == null) {
                synchronized (C37649HuO.class) {
                    if (C37649HuO.A00 == null) {
                        C37649HuO.A00 = new C37649HuO(c35291fiA08);
                    }
                }
            }
            C37649HuO.A00.A03(c2r7);
            return;
        }
        this.A03.A0S(i, false);
        if (this.A0G) {
            return;
        }
        if (i == 0 && (c40899JXc = this.A0B) != null) {
            c40899JXc.A00(i);
        }
        this.A0G = true;
        this.A01 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A08(boolean z, boolean z2) {
        int iA0A;
        int iA00;
        LithoView lithoView;
        String str;
        if (z) {
            Resources resources = this.A03.getResources();
            iA0A = AbstractC36436HSr.A0A(resources);
            iA00 = AbstractC40421JDq.A00(resources, z2);
        } else {
            iA0A = 0;
            iA00 = 0;
        }
        C37629Hu2 c37629Hu2 = this.A09;
        c37629Hu2.A0J = z;
        int iA0D = c37629Hu2.A0D();
        for (int i = 0; i < iA0D; i++) {
            View viewA01 = A01(i);
            if (viewA01 != null) {
                viewA01.setPadding(iA0A, iA0A, iA0A, iA00);
                C39238IkA c39238IkA = (C39238IkA) viewA01;
                if (iA0A == 0) {
                    c39238IkA.A0e = false;
                    c39238IkA.A00 = 0;
                    C39238IkA.A03(c39238IkA, 0);
                    RoundedCornersFrameLayout roundedCornersFrameLayout = c39238IkA.A0S;
                    if (roundedCornersFrameLayout != null) {
                        roundedCornersFrameLayout.setLayoutParams(C39238IkA.A00(c39238IkA));
                        AbstractC93754aD.A17(c39238IkA.A0H);
                        LithoView lithoView2 = c39238IkA.A0K;
                        if (lithoView2 != null) {
                            CharSequence charSequence = c39238IkA.A0V;
                            if (charSequence != null) {
                                charSequence.length();
                            }
                            lithoView2.setVisibility(8);
                        }
                        LithoView lithoView3 = c39238IkA.A0I;
                        if (lithoView3 != null) {
                            lithoView3.getVisibility();
                            AbstractC93754aD.A17(c39238IkA.A0G);
                            c39238IkA.A07(false);
                            c39238IkA.A08(false);
                            if (A02(i) instanceof InterfaceC44576Kyw) {
                                View viewA02 = A02(i);
                                C24750yX.A0K(viewA02, "null cannot be cast to non-null type com.facebook.messaging.media.viewer.video.VideoView");
                                ((InterfaceC44576Kyw) viewA02).BSK();
                            }
                        } else {
                            str = "mediaSourcePillView";
                        }
                    } else {
                        str = "blurFrameLayout";
                    }
                } else {
                    c39238IkA.A0e = true;
                    int iA04 = AbstractC165627oS.A04(c39238IkA.getContext());
                    c39238IkA.A00 = iA04;
                    C39238IkA.A03(c39238IkA, iA04);
                    RoundedCornersFrameLayout roundedCornersFrameLayout2 = c39238IkA.A0S;
                    if (roundedCornersFrameLayout2 != null) {
                        roundedCornersFrameLayout2.setLayoutParams(C39238IkA.A00(c39238IkA));
                        LithoView lithoView4 = c39238IkA.A0H;
                        if (lithoView4 != null) {
                            lithoView4.setVisibility(AbstractC165627oS.A01(c39238IkA.A0f ? 1 : 0));
                        }
                        LithoView lithoView5 = c39238IkA.A0K;
                        if (lithoView5 != null) {
                            CharSequence charSequence2 = c39238IkA.A0V;
                            if (charSequence2 != null) {
                                int i2 = charSequence2.length() == 0 ? 8 : 0;
                                lithoView5.setVisibility(i2);
                            }
                        }
                        LithoView lithoView6 = c39238IkA.A0I;
                        if (lithoView6 != null) {
                            if (lithoView6.getVisibility() != 0 && (lithoView = c39238IkA.A0G) != null) {
                                lithoView.setVisibility(AbstractC165627oS.A01(c39238IkA.A0Z ? 1 : 0));
                            }
                            c39238IkA.A07(true);
                            c39238IkA.A08(true);
                            if (A02(i) instanceof InterfaceC44576Kyw) {
                                View viewA022 = A02(i);
                                C24750yX.A0K(viewA022, "null cannot be cast to non-null type com.facebook.messaging.media.viewer.video.VideoView");
                                ((InterfaceC44576Kyw) viewA022).D9a();
                            }
                        } else {
                            str = "mediaSourcePillView";
                        }
                    } else {
                        str = "blurFrameLayout";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
    }
}
