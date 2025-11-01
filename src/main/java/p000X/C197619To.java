package p000X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.user.model.UserKey;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.base.Preconditions;

/* renamed from: X.9To */
/* loaded from: classes5.dex */
public final class C197619To extends FbFrameLayout implements InterfaceC21975AdY {
    public float A00;
    public Path A01;
    public RectF A02;
    public View A03;
    public View A04;
    public C273418w A05;
    public C273418w A06;
    public FbFrameLayout A07;
    public FbFrameLayout A08;
    public FbTextView A09;
    public ThreadTileView A0A;
    public C0K4 A0B;
    public C0K4 A0C;

    /* JADX WARN: Removed duplicated region for block: B:105:0x00d7 A[Catch: all -> 0x00f8, TryCatch #0 {all -> 0x00f8, blocks: (B:65:0x000e, B:67:0x0016, B:69:0x001a, B:71:0x001e, B:73:0x0022, B:75:0x0028, B:77:0x002c, B:106:0x00dc, B:112:0x00f7, B:107:0x00e1, B:78:0x0036, B:80:0x003a, B:82:0x003e, B:83:0x0046, B:85:0x0051, B:88:0x0077, B:90:0x007b, B:91:0x00a3, B:93:0x00a7, B:95:0x00ae, B:97:0x00b2, B:99:0x00be, B:100:0x00c1, B:103:0x00cd, B:111:0x00f3, B:104:0x00d2, B:105:0x00d7, B:108:0x00e6, B:110:0x00ee), top: B:116:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x003a A[Catch: all -> 0x00f8, TryCatch #0 {all -> 0x00f8, blocks: (B:65:0x000e, B:67:0x0016, B:69:0x001a, B:71:0x001e, B:73:0x0022, B:75:0x0028, B:77:0x002c, B:106:0x00dc, B:112:0x00f7, B:107:0x00e1, B:78:0x0036, B:80:0x003a, B:82:0x003e, B:83:0x0046, B:85:0x0051, B:88:0x0077, B:90:0x007b, B:91:0x00a3, B:93:0x00a7, B:95:0x00ae, B:97:0x00b2, B:99:0x00be, B:100:0x00c1, B:103:0x00cd, B:111:0x00f3, B:104:0x00d2, B:105:0x00d7, B:108:0x00e6, B:110:0x00ee), top: B:116:0x000e }] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        FbFrameLayout fbFrameLayout;
        CallParticipant callParticipant;
        ViewGroup.LayoutParams layoutParams;
        C190298xj c190298xj = (C190298xj) interfaceC21880Abz;
        C24750yX.A0G(c190298xj, 0);
        C02M.A05("AudioParticipantScreenSharingPipView.render", 1244797822);
        try {
            int i = c190298xj.A00;
            ThreadTileView threadTileView = this.A0A;
            if (threadTileView == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C36492HVl c36492HVl = threadTileView.A02;
            if (c36492HVl != null) {
                if (c36492HVl.A03 != i) {
                    View view = this.A04;
                    if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                        c36492HVl = threadTileView.A02;
                        if (c36492HVl != null) {
                            c36492HVl.A06(i);
                            layoutParams.width = i;
                            layoutParams.height = i;
                            view.requestLayout();
                            fbFrameLayout = this.A07;
                            if (fbFrameLayout != null) {
                            }
                        }
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                fbFrameLayout = this.A07;
                if (fbFrameLayout != null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int[] iArr = c190298xj.A0C;
                fbFrameLayout.setBackground(AbstractC165637oT.A0D(this, iArr != null ? AbstractC12100Xa.A18(AbstractC061004r.A0A(iArr)) : null));
                FbFrameLayout fbFrameLayout2 = this.A08;
                if (fbFrameLayout2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C176118Ka c176118Ka = (C176118Ka) this.A0C.getValue();
                C22538AnI c22538AnI = new C22538AnI(10, fbFrameLayout2, this);
                CallModel callModelA01 = AbstractC186988qx.A01(((C40561pr) c176118Ka.A0J.A00.get()).A01());
                if (callModelA01 != null && (callParticipant = callModelA01.selfParticipant) != null) {
                    UserKey userKeyA0a = C18N.A0a(callParticipant.userId);
                    int iA05 = AbstractC165627oS.A05(c176118Ka.A0A);
                    C8BU c8bu = (C8BU) C273418w.A0D(c176118Ka.A0M);
                    FbUserSession fbUserSession = c176118Ka.A0B;
                    C24750yX.A0F(userKeyA0a);
                    C273418w.A0J(c176118Ka.A0O, new C28523DcD(iA05, 2, c176118Ka, userKeyA0a, c22538AnI), c8bu.A02(fbUserSession, userKeyA0a));
                }
                View view2 = this.A03;
                if (view2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                view2.setVisibility(0);
                ThreadTileView threadTileView2 = this.A0A;
                if (threadTileView2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC78183kB interfaceC78183kB = c190298xj.A02;
                if (interfaceC78183kB != null) {
                    threadTileView2.setVisibility(0);
                    threadTileView2.A01(interfaceC78183kB);
                    C53612aB c53612aB = C53612aB.A0C;
                    c36492HVl = threadTileView2.A02;
                    if (c36492HVl != null) {
                        c36492HVl.A0B = c53612aB;
                    }
                } else {
                    threadTileView2.setVisibility(8);
                }
                C02M.A00(-965892923);
                return;
            }
            Preconditions.checkNotNull(c36492HVl);
        } catch (Throwable th) {
            C02M.A00(-848979745);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (((C176118Ka) this.A0C.getValue()).A01 == 3) {
            canvas.clipPath(this.A01);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-933961451);
        C02M.A05("AudioParticipantScreenSharingPipView.onAttachedToWindow", -643339428);
        try {
            super.onAttachedToWindow();
            ((C176118Ka) this.A0C.getValue()).A0Z(this);
            C02M.A00(-1415552771);
            C0DX.A0C(307519193, iA06);
        } catch (Throwable th) {
            C02M.A00(1543864218);
            C0DX.A0C(1131368512, iA06);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-813759559);
        C02M.A05("AudioParticipantScreenSharingPipView.onDetachedFromWindow", -839175919);
        try {
            ((C176118Ka) this.A0C.getValue()).A0X();
            super.onDetachedFromWindow();
            C02M.A00(780109020);
            C0DX.A0C(1926590353, iA06);
        } catch (Throwable th) {
            C02M.A00(1896745680);
            C0DX.A0C(-868770315, iA06);
            throw th;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C176118Ka c176118Ka = (C176118Ka) this.A0C.getValue();
        int i5 = i3 - i;
        if (c176118Ka.A00 != i5) {
            c176118Ka.A00 = i5;
            C176118Ka.A01(c176118Ka);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1009598857);
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.A01;
        path.reset();
        RectF rectF = this.A02;
        rectF.set(0.0f, 0.0f, i, i2);
        float f = this.A00;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        path.close();
        C0DX.A0C(327432749, iA06);
    }
}
