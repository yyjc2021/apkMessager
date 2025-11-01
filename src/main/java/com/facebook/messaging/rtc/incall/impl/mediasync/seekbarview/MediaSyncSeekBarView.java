package com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.player.RichVideoPlayer;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC131876Iq;
import p000X.AbstractC1521779z;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass899;
import p000X.C09670Ly;
import p000X.C0AH;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18O;
import p000X.C1Dq;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27801Bb;
import p000X.C37037HhW;
import p000X.C37345HoM;
import p000X.C37407Hpz;
import p000X.C37807Hxp;
import p000X.C38812IaR;
import p000X.C38817IaW;
import p000X.C39140IhC;
import p000X.C40785JSf;
import p000X.C40856JVi;
import p000X.C41723JmT;
import p000X.C42600KDu;
import p000X.C6IC;
import p000X.C6J9;
import p000X.C8r3;
import p000X.ECF;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC34131dQ;
import p000X.HTU;
import p000X.HandlerC37155HjZ;
import p000X.InterfaceC21880Abz;
import p000X.J0M;
import p000X.K09;
import p000X.K1Y;
import p000X.L6D;
import p000X.L6Q;
import p000X.L6R;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MediaSyncSeekBarView extends FbLinearLayout implements L6D {
    public C6IC A00;
    public L6R A01;
    public L6Q A02;
    public AnonymousClass899 A03;
    public String A04;
    public final SeekBar A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C37807Hxp A08;
    public final HandlerC37155HjZ A09;
    public final FbTextView A0A;
    public final List A0B;
    public final boolean A0C;
    public final J0M A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSyncSeekBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A07 = C273318u.A01(context, 114947);
        AbstractC272018e.A05(164262);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "MediaSyncSeekBarView");
        C37807Hxp c37807Hxp = new C37807Hxp();
        c37807Hxp.A0A = AbstractC36436HSr.A0a();
        c37807Hxp.A0H = AnonymousClass001.A0t();
        c37807Hxp.A0J = false;
        c37807Hxp.A03 = new C37407Hpz(c37807Hxp, 4);
        c37807Hxp.A01 = new C37037HhW(new Handler(), c37807Hxp, 1);
        c37807Hxp.A00 = context;
        c37807Hxp.A04 = fbUserSessionA01;
        c37807Hxp.A08 = ECF.A0U(context, 131211);
        c37807Hxp.A07 = AbstractC22352AkD.A0J(context, 114961);
        c37807Hxp.A0B = C271818c.A00(16426);
        C27801Bb c27801BbA0U = ECF.A0U(context, 65620);
        c37807Hxp.A09 = AbstractC22352AkD.A0J(context, 114944);
        c37807Hxp.A05 = AbstractC93734aB.A0N(C1Dq.A00(c27801BbA0U.get()), new HTU(c37807Hxp, 3), "android.media.STREAM_MUTE_CHANGED_ACTION");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c37807Hxp;
        this.A06 = C273518x.A00(114945);
        HandlerC37155HjZ handlerC37155HjZ = new HandlerC37155HjZ();
        this.A09 = handlerC37155HjZ;
        this.A0B = AnonymousClass001.A0t();
        this.A0D = new C38812IaR(this);
        ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e03e8, this);
        handlerC37155HjZ.A00 = AbstractC93734aB.A1C(this);
        FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0781);
        this.A0A = fbTextView;
        if (fbTextView != null) {
            fbTextView.setMinWidth(5);
        }
        fbTextView.setFocusable(true);
        SeekBar seekBar = (SeekBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1409);
        this.A05 = seekBar;
        AbstractC1521779z[] abstractC1521779zArr = {C39140IhC.A00(this, 32), C39140IhC.A00(this, 31), C39140IhC.A00(this, 30)};
        int i2 = 0;
        do {
            AbstractC1521779z abstractC1521779z = abstractC1521779zArr[i2];
            if (abstractC1521779z != null) {
                this.A0B.add(abstractC1521779z);
            }
            i2++;
        } while (i2 < 3);
        seekBar.setOnSeekBarChangeListener(((C38817IaW) C273418w.A0D(this.A07)).A01);
        C0AH.A0B(this, new C37407Hpz(this, 5));
        this.A0C = getVisibility() == 0;
    }

    public static final String A00(Resources resources, long j) throws Resources.NotFoundException {
        int i;
        Object[] objArrA1a;
        long jA00 = C09670Ly.A00(AbstractC36437HSs.A00(j));
        int i2 = (int) (jA00 / 3600);
        long j2 = jA00 % 3600;
        int i3 = (int) (j2 / 60);
        int i4 = (int) (j2 % 60);
        if (i2 > 0) {
            i = 2132029698;
            objArrA1a = C18O.A1a(Integer.valueOf(i2), Integer.valueOf(i3), i4);
        } else {
            i = 2132029697;
            objArrA1a = AnonymousClass001.A1a(Integer.valueOf(i3), i4);
        }
        String string = resources.getString(i, objArrA1a);
        C24750yX.A0F(string);
        return string;
    }

    public static final void A01(MediaSyncSeekBarView mediaSyncSeekBarView) {
        String str;
        AnonymousClass899 anonymousClass899 = mediaSyncSeekBarView.A03;
        C6IC c6icA07 = null;
        if (anonymousClass899 == null || (str = mediaSyncSeekBarView.A04) == null) {
            L6R l6r = mediaSyncSeekBarView.A01;
            if (l6r == null) {
                return;
            }
            AbstractC131876Iq.A00(((RichVideoPlayer) l6r).A0B, mediaSyncSeekBarView.A00, mediaSyncSeekBarView.A0B);
            L6R l6r2 = mediaSyncSeekBarView.A01;
            if (l6r2 != null) {
                c6icA07 = ((RichVideoPlayer) l6r2).A0B;
            }
        } else {
            c6icA07 = anonymousClass899.A07(C41723JmT.A0E, str);
            AbstractC131876Iq.A00(c6icA07, c6icA07, mediaSyncSeekBarView.A0B);
        }
        mediaSyncSeekBarView.A00 = c6icA07;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        int i;
        int i2;
        C42600KDu c42600KDu = (C42600KDu) interfaceC21880Abz;
        C24750yX.A0G(c42600KDu, 0);
        boolean z = c42600KDu.A05;
        if (!z) {
            i = c42600KDu.A00().equals(C0RG.A01) ? 4 : 0;
        }
        SeekBar seekBar = this.A05;
        seekBar.setVisibility(i);
        FbTextView fbTextView = this.A0A;
        fbTextView.setVisibility(i);
        if (this.A0C) {
            L6R l6r = this.A01;
            if (l6r == null || !l6r.Bbl()) {
                AnonymousClass899 anonymousClass899 = this.A03;
                if (anonymousClass899 != null) {
                    if (anonymousClass899.A0B(C41723JmT.A0E, this.A04)) {
                    }
                }
                this.A09.removeMessages(2);
            }
            this.A09.sendEmptyMessageDelayed(2, 1000L);
        } else {
            this.A09.removeMessages(2);
        }
        Integer num = c42600KDu.A01;
        if (num != null) {
            seekBar.setProgress(num.intValue());
            seekBar.setContentDescription(A00(AbstractC165607oQ.A08(this), c42600KDu.A00));
        }
        fbTextView.setText(c42600KDu.A03);
        fbTextView.setContentDescription(A00(AbstractC165607oQ.A08(this), c42600KDu.A00));
        L6Q l6q = this.A02;
        if (l6q != null) {
            Boolean boolValueOf = Boolean.valueOf(l6q.BYm());
            Drawable progressDrawable = seekBar.getProgressDrawable();
            Context context = getContext();
            if (z) {
                boolean zA1Y = C18O.A1Y(boolValueOf, true);
                i2 = C01903.red_seek_bar;
                if (zA1Y) {
                    i2 = C01903.blue_seek_bar;
                }
            }
            Drawable drawable = context.getDrawable(i2);
            if (progressDrawable == null || drawable == null) {
                return;
            }
            seekBar.setProgressDrawable(drawable);
            int progress = seekBar.getProgress();
            int secondaryProgress = seekBar.getSecondaryProgress();
            seekBar.setProgress(0);
            seekBar.setProgress(progress);
            seekBar.setSecondaryProgress(0);
            seekBar.setSecondaryProgress(secondaryProgress);
            drawable.setBounds(progressDrawable.copyBounds());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1073624024);
        super.onAttachedToWindow();
        C0M4 c0m4 = this.A06.A00;
        C40785JSf c40785JSf = (C40785JSf) c0m4.get();
        J0M j0m = this.A0D;
        C24750yX.A0G(j0m, 0);
        c40785JSf.A03.add(j0m);
        C0M4 c0m42 = this.A07.A00;
        ((C8r3) c0m42.get()).A0Z(this);
        this.A01 = ((C40785JSf) c0m4.get()).A01;
        C6J9 c6j9 = ((C40785JSf) c0m4.get()).A00;
        if (c6j9 != null) {
            ((C38817IaW) c0m42.get()).A0b(c6j9);
        }
        if (this.A01 != null || this.A03 != null) {
            A01(this);
        }
        C37807Hxp c37807Hxp = this.A08;
        c37807Hxp.A0C = new C40856JVi(this);
        c37807Hxp.A0H.add(new C39140IhC(c37807Hxp, 8));
        c37807Hxp.A0H.add(new C39140IhC(c37807Hxp, 7));
        c37807Hxp.A06 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f36);
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {android.R.attr.state_selected};
        Resources resources = getResources();
        C0M4 c0m43 = c37807Hxp.A0A;
        int iA04 = AbstractC36435HSq.A0q(c0m43).A04(EnumC34131dQ.A0o);
        Context context = getContext();
        stateListDrawable.addState(iArr, resources.getDrawable(iA04, context.getTheme()));
        stateListDrawable.addState(StateSet.WILD_CARD, resources.getDrawable(AbstractC36435HSq.A0q(c0m43).A04(EnumC34131dQ.A0p), context.getTheme()));
        c37807Hxp.A06.setImageDrawable(stateListDrawable);
        K09.A01(c37807Hxp.A06, c37807Hxp, 51);
        GlyphView glyphView = c37807Hxp.A06;
        AbstractC165607oQ.A1E(glyphView.getContext(), glyphView, 2132021106);
        C37807Hxp.A01(c37807Hxp);
        PopupWindow popupWindow = new PopupWindow(context);
        c37807Hxp.A02 = popupWindow;
        popupWindow.setBackgroundDrawable(null);
        C37345HoM c37345HoM = new C37345HoM(context, null, 0);
        C0AH.A0B(c37345HoM, new C37407Hpz(c37345HoM, 8));
        c37807Hxp.A0G = c37345HoM;
        c37345HoM.setFocusable(true);
        c37807Hxp.A0G.setFocusableInTouchMode(false);
        AbstractC165607oQ.A1E(context, c37807Hxp.A0G, 2132021106);
        c37807Hxp.A0G.setThumb(context.getDrawable(C01903.cowatch_volume_slider_thumb));
        c37807Hxp.A0G.setProgressDrawable(context.getDrawable(C01903.cowatch_volume_slider_progress));
        Context context2 = c37807Hxp.A00;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C0CS.A00(context2, 100.0f));
        layoutParams.gravity = 17;
        c37807Hxp.A0G.setPadding(context2.getResources().getDimensionPixelOffset(2132344837), context2.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e), context2.getResources().getDimensionPixelOffset(2132344837), context2.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e));
        c37807Hxp.A0G.setLayoutParams(layoutParams);
        c37807Hxp.A0G.setMax(((AudioManager) c37807Hxp.A08.get()).getStreamMaxVolume(3));
        C37807Hxp.A04(c37807Hxp);
        C37807Hxp.A03(c37807Hxp);
        c37807Hxp.A0G.A00 = new K1Y(c37807Hxp, 2);
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
        C0AH.A0B(frameLayoutA08, c37807Hxp.A03);
        frameLayoutA08.addView(c37807Hxp.A0G);
        c37807Hxp.A02.setContentView(frameLayoutA08);
        c37807Hxp.A00.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, c37807Hxp.A01);
        c37807Hxp.A05.Cm1();
        C0DX.A0C(1080517501, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-93742006);
        super.onDetachedFromWindow();
        C37807Hxp c37807Hxp = this.A08;
        c37807Hxp.A05();
        c37807Hxp.A00.getContentResolver().unregisterContentObserver(c37807Hxp.A01);
        c37807Hxp.A05.DGl();
        HandlerC37155HjZ handlerC37155HjZ = this.A09;
        handlerC37155HjZ.removeMessages(2);
        handlerC37155HjZ.removeMessages(3);
        C40785JSf c40785JSf = (C40785JSf) C273418w.A0D(this.A06);
        J0M j0m = this.A0D;
        C24750yX.A0G(j0m, 0);
        c40785JSf.A03.remove(j0m);
        ((C8r3) C273418w.A0D(this.A07)).A0X();
        this.A01 = null;
        C0DX.A0C(-191284604, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        HandlerC37155HjZ handlerC37155HjZ = this.A09;
        if (handlerC37155HjZ != null) {
            if (i == 0) {
                handlerC37155HjZ.sendEmptyMessage(3);
            } else {
                handlerC37155HjZ.removeMessages(2);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncSeekBarView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MediaSyncSeekBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncSeekBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
