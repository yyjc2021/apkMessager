package com.facebook.messaging.rtc.incall.impl.mediasync.autoplay;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.widget.CountdownRingContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36436HSr;
import p000X.C0AH;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C177168Rh;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C37402Hpu;
import p000X.C38815IaU;
import p000X.C40672JNp;
import p000X.C40857JVj;
import p000X.C42589KDj;
import p000X.C42598KDs;
import p000X.C78343kV;
import p000X.ECK;
import p000X.EnumC34131dQ;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import p000X.K09;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MediaSyncAutoPlayView extends ConstraintLayout implements InterfaceC21975AdY, CallerContextable {
    public static final CallerContext A08 = CallerContext.A06(MediaSyncAutoPlayView.class);
    public C38815IaU A00;
    public boolean A01;
    public final View A02;
    public final ImageView A03;
    public final ImageView A04;
    public final C273418w A05;
    public final C273418w A06;
    public final CountdownRingContainer A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSyncAutoPlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A06 = AbstractC165607oQ.A0M();
        this.A05 = C273318u.A00(98591);
        AbstractC272018e.A05(147942);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "MediaSyncAutoPlayView");
        Context context2 = getContext();
        C24750yX.A0H(fbUserSessionA01, 1, context2);
        C38815IaU c38815IaU = new C38815IaU("MediaSyncAutoPlayRsysPresenter");
        c38815IaU.A01 = fbUserSessionA01;
        c38815IaU.A00 = context2;
        c38815IaU.A07 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 68177);
        c38815IaU.A08 = new C42589KDj(c38815IaU, 1);
        c38815IaU.A06 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 68132);
        c38815IaU.A02 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 114754);
        c38815IaU.A03 = C273318u.A01(context2, 114961);
        AbstractC29061Hl.A00(context2, fbUserSessionA01, 66071);
        C273318u.A01(context2, 147744);
        c38815IaU.A05 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 114967);
        c38815IaU.A04 = AbstractC29061Hl.A00(context2, fbUserSessionA01, 114966);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c38815IaU;
        LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e03e2, this);
        ImageView imageView = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01b4);
        this.A03 = imageView;
        CountdownRingContainer countdownRingContainer = (CountdownRingContainer) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01b7);
        this.A07 = countdownRingContainer;
        ImageView imageView2 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01b6);
        this.A04 = imageView2;
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01b5);
        this.A02 = viewA02;
        imageView.setBackgroundColor(201326592);
        setBackgroundColor(-13421772);
        View view = this.A02;
        Resources resources = getResources();
        C0AH.A0B(view, new C37402Hpu(resources.getString(2132025421)));
        C0AH.A0B(this.A04, new C37402Hpu(resources.getString(2132025422)));
        K09.A01(countdownRingContainer, this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        countdownRingContainer.A0B = new C40672JNp(this);
        K09.A01(viewA02, this, 121);
        K09.A01(imageView, this, 122);
        AbstractC36436HSr.A1G(imageView2, EnumC34131dQ.A5m, AbstractC165617oR.A0D(this.A06));
    }

    private final int A00() {
        return (((C40857JVj) C273418w.A0D(this.A05)).A00(AbstractC175878It.A01(this, "MediaSyncAutoPlayView")) || C18N.A1X(C177168Rh.A00((C177168Rh) AbstractC272018e.A05(67899)), 36313974259785721L)) ? 0 : 8;
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C42598KDs c42598KDs = (C42598KDs) interfaceC21880Abz;
        C24750yX.A0G(c42598KDs, 0);
        this.A01 = c42598KDs.A04;
        View view = this.A02;
        view.setVisibility(A00());
        if (!c42598KDs.A03) {
            this.A07.setVisibility(8);
            AbstractC1286864n.A02(this.A03);
            return;
        }
        CountdownRingContainer countdownRingContainer = this.A07;
        countdownRingContainer.setVisibility(0);
        boolean z = this.A01;
        view.setVisibility(z ? 8 : A00());
        this.A04.setVisibility(z ? 8 : 0);
        String str = c42598KDs.A01;
        if (str != null) {
            Uri uriA04 = null;
            try {
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                CallerContext callerContext = A08;
                C24750yX.A0D(callerContext);
                ImageView imageView = this.A03;
                C24750yX.A0G(imageView, 2);
                AbstractC1286864n.A06(imageView, AbstractC36436HSr.A0T(uriA04), callerContext);
            } catch (SecurityException e) {
                C78343kV.A03.A02("MediaSyncAutoPlayView", "Error parsing url", e, new Object[0]);
            }
        }
        if (c42598KDs.A02 && countdownRingContainer.A0D) {
            countdownRingContainer.A0D = false;
            countdownRingContainer.A0C.removeMessages(1);
            countdownRingContainer.invalidate();
        }
        countdownRingContainer.A04 = c42598KDs.A00;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-2024085090);
        super.onAttachedToWindow();
        C38815IaU c38815IaU = this.A00;
        C24750yX.A0F(c38815IaU);
        c38815IaU.A0Z(this);
        C0DX.A0C(-1840284481, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2125900488);
        super.onDetachedFromWindow();
        C38815IaU c38815IaU = this.A00;
        C24750yX.A0F(c38815IaU);
        c38815IaU.A0X();
        C0DX.A0C(-1913988947, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncAutoPlayView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MediaSyncAutoPlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncAutoPlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
