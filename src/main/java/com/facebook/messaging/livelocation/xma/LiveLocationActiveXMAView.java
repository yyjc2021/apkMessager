package com.facebook.messaging.livelocation.xma;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.facebook.android.maps.model.LatLng;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.UserKey;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40411JDg;
import p000X.AbstractC54002ao;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C209359xQ;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40726JPv;
import p000X.C41619JkZ;
import p000X.C42513KAl;
import p000X.C42515KAn;
import p000X.C54417R4z;
import p000X.C5R1;
import p000X.ECF;
import p000X.InterfaceC44620Kze;
import p000X.InterfaceC55675Rmc;
import p000X.J7E;
import p000X.JVI;
import p000X.JY2;
import p000X.KK9;

/* loaded from: classes8.dex */
public final class LiveLocationActiveXMAView extends XMALinearLayout implements InterfaceC55675Rmc, ViewTreeObserver.OnGlobalLayoutListener {
    public LinearLayout A00;
    public CardView A01;
    public FbMapViewDelegate A02;
    public JY2 A03;
    public FbTextView A04;
    public FbTextView A05;
    public FbTextView A06;
    public UserKey A07;
    public UserKey A08;
    public Double A09;
    public Double A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public int A0F;
    public int A0G;
    public FrameLayout A0H;
    public LinearLayout A0I;
    public InterfaceC44620Kze A0J;
    public J7E A0K;
    public JVI A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C5R1 A0O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocationActiveXMAView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0O = (C5R1) C272118f.A01(66644);
        this.A0N = C273318u.A00(100932);
        this.A0M = C273518x.A00(115531);
        A00();
    }

    private final void A00() {
        this.A0L = (JVI) AbstractC272018e.A05(114886);
        this.A0K = (J7E) AbstractC272018e.A07(AbstractC93734aB.A0B(this), 115420);
        this.A07 = (UserKey) ECF.A1B();
    }

    private final void A01() {
        String str;
        FrameLayout frameLayout = this.A0H;
        if (frameLayout == null) {
            str = "container";
        } else {
            int i = this.A0F;
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(i, i));
            FbMapViewDelegate fbMapViewDelegate = this.A02;
            if (fbMapViewDelegate == null) {
                str = "mapViewDelegate";
            } else {
                AbstractC22356AkH.A15(fbMapViewDelegate, this.A0F);
                CardView cardView = this.A01;
                if (cardView != null) {
                    cardView.getLayoutParams().width = this.A0F - (AbstractC36436HSr.A0A(getResources()) * 2);
                    return;
                }
                str = "card";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(LiveLocationActiveXMAView liveLocationActiveXMAView) {
        liveLocationActiveXMAView.A0G(new C209359xQ(null, null, AbstractC93724aA.A00(215)));
    }

    public static final void A03(LiveLocationActiveXMAView liveLocationActiveXMAView) {
        FbTextView fbTextView = liveLocationActiveXMAView.A04;
        if (fbTextView == null) {
            C24750yX.A0O("locationTitleView");
            throw C0RU.createAndThrow();
        }
        fbTextView.setText(AbstractC93744aC.A0l(AbstractC36437HSs.A0S(liveLocationActiveXMAView), liveLocationActiveXMAView.A0E, 2132024769));
    }

    public static final void A04(LiveLocationActiveXMAView liveLocationActiveXMAView) {
        Double d;
        InterfaceC44620Kze interfaceC44620Kze = liveLocationActiveXMAView.A0J;
        if (interfaceC44620Kze == null || (d = liveLocationActiveXMAView.A09) == null) {
            return;
        }
        double dDoubleValue = d.doubleValue();
        Double d2 = liveLocationActiveXMAView.A0A;
        if (d2 != null) {
            LatLng latLng = new LatLng(dDoubleValue, d2.doubleValue());
            interfaceC44620Kze.Bke(C41619JkZ.A00(latLng, 16.0f));
            JY2 jy2 = liveLocationActiveXMAView.A03;
            if (jy2 != null) {
                jy2.A03.D3B(latLng);
            }
        }
    }

    public static final void A05(LiveLocationActiveXMAView liveLocationActiveXMAView) {
        String str;
        CardView cardView = liveLocationActiveXMAView.A01;
        if (cardView == null) {
            str = "card";
        } else {
            UserKey userKey = liveLocationActiveXMAView.A08;
            UserKey userKey2 = liveLocationActiveXMAView.A07;
            if (userKey2 != null) {
                cardView.setVisibility(AbstractC165627oS.A01(AbstractC54002ao.A01(userKey, userKey2) ? 1 : 0));
                int iA0A = AbstractC36436HSr.A0A(liveLocationActiveXMAView.getResources());
                LinearLayout linearLayout = liveLocationActiveXMAView.A0I;
                if (linearLayout == null) {
                    throw AnonymousClass001.A0O();
                }
                UserKey userKey3 = liveLocationActiveXMAView.A08;
                UserKey userKey4 = liveLocationActiveXMAView.A07;
                if (userKey4 != null) {
                    linearLayout.setPadding(iA0A, iA0A, iA0A, AbstractC54002ao.A01(userKey3, userKey4) ? 0 : iA0A);
                    return;
                }
            }
            str = "loggedInUserKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55675Rmc
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        C24750yX.A0G(interfaceC44620Kze, 0);
        this.A0J = interfaceC44620Kze;
        if (this.A03 == null) {
            interfaceC44620Kze.BLe().Cw6();
            Context context = getContext();
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
            interfaceC44620Kze.A71(new C42513KAl(fbUserSessionA0G, this));
            JVI jvi = this.A0L;
            if (jvi == null) {
                throw AnonymousClass001.A0O();
            }
            JY2 jy2A00 = jvi.A00(context, interfaceC44620Kze);
            this.A03 = jy2A00;
            UserKey userKey = this.A08;
            if (userKey != null) {
                jy2A00.A02(userKey);
            }
            Integer numAxr = interfaceC44620Kze.Axr();
            if (numAxr == C0RG.A00) {
                interfaceC44620Kze.D26(new C42515KAn(fbUserSessionA0G, this));
                interfaceC44620Kze.D23(new C40726JPv(fbUserSessionA0G, this));
            } else if (numAxr == C0RG.A01) {
                ((C54417R4z) interfaceC44620Kze).A04.addOnMapClickListener(new KK9(fbUserSessionA0G, this));
            }
        }
        CardView cardView = this.A01;
        if (cardView == null) {
            C24750yX.A0O("card");
            throw C0RU.createAndThrow();
        }
        interfaceC44620Kze.D2U(0, 0, 0, cardView.getHeight() + C0CS.A00(AbstractC93734aB.A0B(this), 2.0f));
        A04(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        String str;
        int iA06 = C0DX.A06(802609337);
        super.onFinishInflate();
        Context context = getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        J7E j7e = this.A0K;
        if (j7e == null) {
            str = "vectorMapVoltronDownloadUtil";
        } else {
            j7e.A00();
            this.A02 = AbstractC40411JDg.A00(context, (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d3c), fbUserSessionA0G, "msgr_xma_location_live");
            this.A01 = (CardView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b03f5);
            this.A04 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b1707);
            this.A06 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b15d4);
            this.A0H = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0581);
            FbMapViewDelegate fbMapViewDelegate = this.A02;
            str = "mapViewDelegate";
            if (fbMapViewDelegate != null) {
                fbMapViewDelegate.A04(null);
                FbMapViewDelegate fbMapViewDelegate2 = this.A02;
                if (fbMapViewDelegate2 != null) {
                    fbMapViewDelegate2.A06(this);
                    int iA04 = this.A0O.A04();
                    this.A0G = iA04;
                    this.A0F = iA04;
                    A01();
                    this.A05 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b15d2);
                    this.A0I = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02d6);
                    this.A00 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02cc);
                    A05(this);
                    A03(this);
                    Resources resources = getResources();
                    String str2 = this.A0C;
                    if (str2 == null) {
                        str2 = "";
                    }
                    setContentDescription(AbstractC93744aC.A0l(resources, str2, 2132024768));
                    getViewTreeObserver().addOnGlobalLayoutListener(this);
                    C0DX.A0C(437193380, iA06);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        UserKey userKey;
        A04(this);
        AbstractC36439HSu.A19(this);
        JY2 jy2 = this.A03;
        if (jy2 == null || (userKey = this.A08) == null) {
            return;
        }
        jy2.A02(userKey);
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = this.A0G;
        if (View.MeasureSpec.getMode(i) != 0 && View.MeasureSpec.getSize(i) < size) {
            size = View.MeasureSpec.getSize(i);
        }
        if (View.MeasureSpec.getMode(i2) != 0 && View.MeasureSpec.getSize(i2) < size) {
            size = View.MeasureSpec.getSize(i2);
        }
        if (size != this.A0F) {
            this.A0F = size;
            A01();
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocationActiveXMAView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0O = (C5R1) C272118f.A01(66644);
        this.A0N = C273318u.A00(100932);
        this.A0M = C273518x.A00(115531);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocationActiveXMAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0O = (C5R1) C272118f.A01(66644);
        this.A0N = C273318u.A00(100932);
        this.A0M = C273518x.A00(115531);
        A00();
    }
}
