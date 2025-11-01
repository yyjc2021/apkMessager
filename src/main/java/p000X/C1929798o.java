package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewStub;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function1;
import org.webrtc.ThreadUtils;
import org.webrtc.legacy.videoengine.VideoSizeChangedListener;
import redex.C$StoreFenceHelper;

/* renamed from: X.98o */
/* loaded from: classes5.dex */
public final class C1929798o extends AbstractC197919Vn implements InterfaceC22312AjZ {
    public SurfaceViewVideoViewController A00;
    public C43961wV A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final VideoSizeChangedListener A05;

    public C1929798o(Context context) {
        super(context);
        this.A02 = AbstractC175878It.A01(this, "RemoteVideoParticipantView");
        this.A04 = C187098rB.A00(C0RG.A0C, this, 4);
        this.A03 = C27791Ba.A00(AbstractC93734aB.A0B(this), 147930);
        this.A05 = new AWI(this);
        A0T(C01932._name_removed__res_0x7f1e06cd);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b185e);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        this.A01 = C43961wV.A00((ViewStub) viewA02);
    }

    public static final SurfaceViewVideoViewController A00(BTN btn, VideoRenderApi videoRenderApi, Integer num) {
        C24750yX.A0G(num, 2);
        Rfq rfq = Rfq.A00;
        C24750yX.A0G(rfq, 5);
        SurfaceViewVideoViewController surfaceViewVideoViewController = new SurfaceViewVideoViewController();
        surfaceViewVideoViewController.A04 = videoRenderApi;
        surfaceViewVideoViewController.A02 = btn;
        surfaceViewVideoViewController.A08 = rfq;
        surfaceViewVideoViewController.A05 = num;
        surfaceViewVideoViewController.A07 = C191228zL.A00(surfaceViewVideoViewController, 29);
        surfaceViewVideoViewController.A00 = new K0K(surfaceViewVideoViewController, 9);
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        surfaceViewVideoViewController.A01 = awakeTimeSinceBootClock;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return surfaceViewVideoViewController;
    }

    @Override // p000X.AbstractC197919Vn
    public void A0U(UserKey userKey) {
        int width;
        int height;
        SurfaceViewVideoViewController surfaceViewVideoViewController;
        C02M.A05("RemoteVideoParticipantView.setParticipantKey", 1514406300);
        try {
            SurfaceViewVideoViewController surfaceViewVideoViewController2 = this.A00;
            if (!C24750yX.areEqual(surfaceViewVideoViewController2 != null ? surfaceViewVideoViewController2.A06 : null, userKey.f3830id) && (surfaceViewVideoViewController = this.A00) != null) {
                surfaceViewVideoViewController.A03();
            }
            if (this.A00 == null) {
                C8KZ c8kz = (C8KZ) this.A04.getValue();
                Function1 function1 = C8S7.A01;
                String str = ((AbstractC191338zW) c8kz).A01;
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) function1.invoke(str);
                if (interfaceC186928qq == null) {
                    C78343kV.A03.A06("RemoteVideoParticipantPresenter", AbstractC10760Rg.A0Z("Cannot find call for ", str), new Object[0]);
                } else {
                    VideoRenderApi videoRenderApi = (VideoRenderApi) InterfaceC186928qq.A00(VideoRenderApi.CONVERTER, interfaceC186928qq);
                    if (videoRenderApi != null) {
                        FbUserSession fbUserSession = this.A02;
                        Integer num = C0RG.A01;
                        AbstractC165617oR.A19(this.A03, fbUserSession, 0);
                        SurfaceViewVideoViewController surfaceViewVideoViewControllerA00 = A00(new BTN(23, (Object) (C18N.A1X(C1CO.A08(), 36323891337057108L) ? new BTS(AbstractC43031uk.A02(C0RG.A00), AbstractC43061un.A02(AbstractC43031uk.A05(false))) : null), true), videoRenderApi, num);
                        C206109q5 c206109q5 = new C206109q5(this);
                        surfaceViewVideoViewControllerA00.A03 = c206109q5;
                        C03R c03r = surfaceViewVideoViewControllerA00.A0C;
                        if (c03r != null) {
                            c206109q5.A00.A05.onVideoSizeChanged(AnonymousClass001.A01(c03r.first), AnonymousClass001.A01(c03r.second));
                        }
                        Context contextA0B = AbstractC93734aB.A0B(this);
                        SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4 = (SurfaceHolderCallbackC51379Os4) surfaceViewVideoViewControllerA00.A08.invoke(contextA0B);
                        C24750yX.A0G(surfaceHolderCallbackC51379Os4, 0);
                        surfaceViewVideoViewControllerA00.A09 = surfaceHolderCallbackC51379Os4;
                        synchronized (surfaceViewVideoViewControllerA00.A02().A04.A0B) {
                        }
                        int i = Build.VERSION.SDK_INT;
                        Object systemService = contextA0B.getSystemService("window");
                        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                        WindowManager windowManager = (WindowManager) systemService;
                        if (i >= 30) {
                            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                            C24750yX.A0C(currentWindowMetrics);
                            width = currentWindowMetrics.getBounds().width();
                            height = currentWindowMetrics.getBounds().height();
                        } else {
                            Display defaultDisplay = windowManager.getDefaultDisplay();
                            width = defaultDisplay.getWidth();
                            height = defaultDisplay.getHeight();
                        }
                        IFC ifc = new IFC(width, height, 9);
                        surfaceViewVideoViewControllerA00.A04.setTotalScreenResolution(ifc.A01, ifc.A00);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        surfaceViewVideoViewControllerA00.A02().setLayoutParams(layoutParams);
                        SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4A02 = surfaceViewVideoViewControllerA00.A02();
                        Integer num2 = surfaceViewVideoViewControllerA00.A05;
                        ThreadUtils.checkIsOnMainThread();
                        QNT qnt = surfaceHolderCallbackC51379Os4A02.A03;
                        qnt.A00 = QB8.A00(num2);
                        qnt.A01 = QB8.A00(num2);
                        surfaceHolderCallbackC51379Os4A02.requestLayout();
                        SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4A022 = surfaceViewVideoViewControllerA00.A02();
                        surfaceHolderCallbackC51379Os4A022.setId(R.id._name_removed__res_0x7f0b10ad);
                        addView(surfaceHolderCallbackC51379Os4A022, getChildCount() - 1);
                        this.A00 = surfaceViewVideoViewControllerA00;
                    }
                }
                C78343kV.A03.A06("RemoteVideoParticipantView", "VideoRenderApi not available when initializing remote video view.", new Object[0]);
            }
            SurfaceViewVideoViewController surfaceViewVideoViewController3 = this.A00;
            if (surfaceViewVideoViewController3 != null) {
                surfaceViewVideoViewController3.A06 = userKey.f3830id;
            }
            C8KZ c8kz2 = (C8KZ) this.A04.getValue();
            if (!C24750yX.areEqual(c8kz2.A0J, userKey)) {
                c8kz2.A0J = userKey;
                C8KZ.A01(c8kz2);
            }
            C02M.A00(1736241388);
        } catch (Throwable th) {
            C02M.A00(1261309228);
            throw th;
        }
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C186878ql c186878ql = (C186878ql) interfaceC21880Abz;
        C24750yX.A0G(c186878ql, 0);
        C02M.A05("RemoteVideoParticipantView.render", -998199192);
        try {
            C43961wV c43961wV = this.A01;
            if (c43961wV == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c186878ql.A08) {
                if (!c43961wV.A05()) {
                    c43961wV.A01();
                    Drawable indeterminateDrawable = ((ProgressBar) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b185f)).getIndeterminateDrawable();
                    if (indeterminateDrawable == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    indeterminateDrawable.setColorFilter(getContext().getColor(C01872._name_removed__res_0x7f180003), PorterDuff.Mode.SRC_IN);
                }
                c43961wV.A01().setVisibility(0);
            } else if (c43961wV.A05()) {
                c43961wV.A01().setVisibility(8);
            }
            SurfaceViewVideoViewController surfaceViewVideoViewController = this.A00;
            if (surfaceViewVideoViewController != null) {
                Integer numA01 = c186878ql.A01();
                C24750yX.A0C(numA01);
                if (numA01 != surfaceViewVideoViewController.A05) {
                    surfaceViewVideoViewController.A05 = numA01;
                    SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4A02 = surfaceViewVideoViewController.A02();
                    ThreadUtils.checkIsOnMainThread();
                    QNT qnt = surfaceHolderCallbackC51379Os4A02.A03;
                    qnt.A00 = QB8.A00(numA01);
                    qnt.A01 = QB8.A00(numA01);
                    surfaceHolderCallbackC51379Os4A02.requestLayout();
                }
            }
            if (c186878ql.A09) {
                SurfaceViewVideoViewController surfaceViewVideoViewController2 = this.A00;
                if (surfaceViewVideoViewController2 != null && !surfaceViewVideoViewController2.A0A) {
                    surfaceViewVideoViewController2.A0A = true;
                    BTS bts = (BTS) surfaceViewVideoViewController2.A02.A00;
                    if (bts != null) {
                        surfaceViewVideoViewController2.A0E = AbstractC42681u7.A02(null, null, new C22416AlG(bts, surfaceViewVideoViewController2, null, 20), (C4D0) bts.A01, 3);
                    } else {
                        SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4A022 = surfaceViewVideoViewController2.A02();
                        InterfaceC56097Rvm interfaceC56097RvmA00 = C53832Qgx.A00();
                        surfaceHolderCallbackC51379Os4A022.A01(interfaceC56097RvmA00 != null ? interfaceC56097RvmA00.AlJ() : null);
                        SurfaceViewVideoViewController.A01(surfaceViewVideoViewController2);
                        surfaceViewVideoViewController2.A02().addOnLayoutChangeListener(surfaceViewVideoViewController2.A00);
                    }
                }
            } else {
                SurfaceViewVideoViewController surfaceViewVideoViewController3 = this.A00;
                if (surfaceViewVideoViewController3 != null) {
                    surfaceViewVideoViewController3.A03();
                }
            }
            C02M.A00(375378009);
        } catch (Throwable th) {
            C02M.A00(-1230198773);
            throw th;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(124809344);
        C02M.A05("RemoteVideoParticipantView.onAttachedToWindow", 9363587);
        try {
            super.onAttachedToWindow();
            ((C8KZ) this.A04.getValue()).A0Z(this);
            C02M.A00(460403957);
            C0DX.A0C(759452845, iA06);
        } catch (Throwable th) {
            C02M.A00(-536444890);
            C0DX.A0C(-1380032933, iA06);
            throw th;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(214859031);
        C02M.A05("RemoteVideoParticipantView.onDetachedFromWindow", 2115547635);
        try {
            SurfaceViewVideoViewController surfaceViewVideoViewController = this.A00;
            if (surfaceViewVideoViewController != null) {
                surfaceViewVideoViewController.A03();
            }
            SurfaceViewVideoViewController surfaceViewVideoViewController2 = this.A00;
            if (surfaceViewVideoViewController2 != null) {
                surfaceViewVideoViewController2.A03 = null;
            }
            ((C8KZ) this.A04.getValue()).A0X();
            super.onDetachedFromWindow();
            C02M.A00(965018014);
            C0DX.A0C(-1351218720, iA06);
        } catch (Throwable th) {
            C02M.A00(-1315790969);
            C0DX.A0C(-2031186157, iA06);
            throw th;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-773931398);
        super.onSizeChanged(i, i2, i3, i4);
        C8KZ c8kz = (C8KZ) this.A04.getValue();
        if (C8r3.A0T(c8kz)) {
            boolean zA1X = AbstractC165637oT.A1X(c8kz.A09);
            if (((C186878ql) C8r3.A0O(c8kz)).A06 != zA1X || zA1X) {
                C208159uR c208159uRA00 = C8KZ.A00(c8kz);
                c208159uRA00.A07 = true;
                c208159uRA00.A02 = i;
                c208159uRA00.A01 = i2;
                c208159uRA00.A06 = zA1X;
                C186878ql.A00(c208159uRA00, c8kz);
            } else if (C8KZ.A06(c8kz)) {
                C8KZ.A03(c8kz);
            }
        }
        C0DX.A0C(-973542910, iA06);
    }

    @Override // android.view.View
    public void setVisibility(int i) throws Resources.NotFoundException, NumberFormatException {
        super.setVisibility(i);
        if (i == 0) {
            C8r3.A0Q(this, this.A04);
            return;
        }
        SurfaceViewVideoViewController surfaceViewVideoViewController = this.A00;
        if (surfaceViewVideoViewController != null) {
            surfaceViewVideoViewController.A03();
        }
        C8r3.A0R(this.A04);
    }
}
