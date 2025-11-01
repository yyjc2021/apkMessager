package com.facebook.rtc.localmediashare.p106ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.dextricks.Constants;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC22360AkL;
import p000X.AbstractC79973nY;
import p000X.AnonymousClass016;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C187868si;
import p000X.C191228zL;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C37527HsM;
import p000X.C37631Hu6;
import p000X.C50888OgQ;
import p000X.C78333kU;
import p000X.C8J1;
import p000X.ECK;
import p000X.HTS;
import p000X.InterfaceC90164Io;
import p000X.JOU;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class LocalMediaShareMirrorView extends HTS implements CallerContextable {
    public ViewPager2 A00;
    public boolean A01;
    public Function0 A02;
    public final C273418w A03;
    public final C37527HsM A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C37631Hu6 A07;
    public final JOU A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalMediaShareMirrorView(Context context, AttributeSet attributeSet, int i) throws NumberFormatException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A03 = C273518x.A00(69487);
        C37631Hu6 c37631Hu6 = new C37631Hu6(this, 2);
        this.A07 = c37631Hu6;
        this.A05 = AnonymousClass016.A01(new C191228zL(this, 49));
        JOU jou = new JOU(this);
        this.A08 = jou;
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e039f, this);
        this.A00 = (ViewPager2) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a3c);
        String strA01 = C8J1.A01(this);
        FbUserSession fbUserSession = (FbUserSession) this.A05.getValue();
        C17700kr c17700kr = C17700kr.A00;
        AbstractC22360AkL.A1O(fbUserSession, c17700kr);
        C37527HsM c37527HsM = new C37527HsM();
        c37527HsM.A00 = context;
        c37527HsM.A03 = strA01;
        c37527HsM.A01 = fbUserSession;
        c37527HsM.A02 = jou;
        c37527HsM.A0D(true);
        c37527HsM.A04 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c37527HsM;
        ViewPager2 viewPager2 = this.A00;
        if (viewPager2 != null) {
            viewPager2.A06(c37527HsM);
            ViewPager2 viewPager22 = this.A00;
            if (viewPager22 != null) {
                viewPager22.A07(c37631Hu6);
                this.A06 = AnonymousClass016.A01(new C50888OgQ(this, 0));
                return;
            }
        }
        C24750yX.A0O("imageViewPager");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1580091349);
        super.onAttachedToWindow();
        this.A02 = AbstractC79973nY.A02(C8J1.A01(this)).A01(new C187868si(this, 17), true);
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A06.getValue())).Bfl(36325154057377962L);
        C0DX.A0C(568149595, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int i;
        int iA06 = C0DX.A06(108076257);
        super.onDetachedFromWindow();
        Function0 function0 = this.A02;
        if (function0 != null) {
            function0.invoke();
        }
        Activity activityA04 = C0DE.A04(getContext());
        if (activityA04 == null) {
            i = 951466500;
        } else {
            Window window = activityA04.getWindow();
            C78333kU.A00.A03("LocalMediaShareMirrorView", "enabling screenshot for current activity");
            if (window != null) {
                window.clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
            }
            i = 1568071138;
        }
        C0DX.A0C(i, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        Activity activityA04;
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (!view.equals(this) || (activityA04 = C0DE.A04(getContext())) == null) {
            return;
        }
        Window window = activityA04.getWindow();
        C78333kU c78333kU = C78333kU.A00;
        if (i == 0) {
            c78333kU.A03("LocalMediaShareMirrorView", "Disabling screenshot for current activity");
            if (window != null) {
                window.setFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                return;
            }
            return;
        }
        c78333kU.A03("LocalMediaShareMirrorView", "enabling screenshot for current activity");
        if (window != null) {
            window.clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalMediaShareMirrorView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ LocalMediaShareMirrorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalMediaShareMirrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
