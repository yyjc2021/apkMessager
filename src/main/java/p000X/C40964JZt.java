package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40964JZt {
    public int A00;
    public int A01;
    public InterfaceC44243KtP A02;
    public InterfaceC44244KtQ A03;
    public Integer A04 = C0RG.A00;
    public WeakReference A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final WindowManager A0B;
    public final Context A0C;

    public C40964JZt(Context context) {
        this.A0C = context;
        this.A0B = (WindowManager) AbstractC22360AkL.A0o(context);
        this.A00 = C0RG.A01.intValue() != 0 ? 5000 : 0;
        this.A07 = true;
    }

    public final void A00() {
        WeakReference weakReference;
        C37305Hmx c37305Hmx;
        if (!this.A0A || (weakReference = this.A05) == null || (c37305Hmx = (C37305Hmx) weakReference.get()) == null) {
            return;
        }
        c37305Hmx.A03(JCN.A00(c37305Hmx.A08));
    }

    public final void A01() {
        C37305Hmx c37305Hmx;
        WindowManager windowManager;
        float f;
        C0PO c0poA0o;
        Context context = this.A0C;
        C271818c c271818cA0G = AbstractC93744aC.A0G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0NH c0nh = (C0NH) c271818cA0G.get();
        WeakReference weakReference = this.A05;
        if (weakReference == null || (c37305Hmx = (C37305Hmx) weakReference.get()) == null || this.A0A || c0nh == null || (windowManager = this.A0B) == null) {
            return;
        }
        this.A0A = true;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, this.A09 ? -1 : -2, 99, 131080, -3);
        layoutParams.gravity = 80;
        try {
            windowManager.addView(c37305Hmx, layoutParams);
            C0A1 c0a1A00 = AbstractC09630Lu.A00(c37305Hmx);
            int iA04 = 0;
            int i = (c0a1A00 == null || (c0poA0o = AbstractC36435HSq.A0o(c0a1A00, 7)) == null) ? 0 : c0poA0o.A00;
            Integer num = this.A04;
            Integer num2 = C0RG.A00;
            if (num != num2) {
                Resources resourcesA0F = C18N.A0F(context);
                switch (num.intValue()) {
                    case 0:
                        f = 0.0f;
                        break;
                    case 1:
                    case 2:
                        f = 80.0f;
                        break;
                    case 3:
                        f = 68.0f;
                        break;
                    case 4:
                        f = 82.0f;
                        break;
                    case 5:
                        f = 48.0f;
                        break;
                    default:
                        throw C18N.A16();
                }
                iA04 = AbstractC81593qX.A04(resourcesA0F, f);
            }
            int i2 = iA04;
            if (iA04 < i) {
                i2 = i + iA04;
            }
            if (iA04 > 0) {
                layoutParams.y = i2;
                windowManager.updateViewLayout(c37305Hmx, layoutParams);
            }
            int i3 = this.A00;
            if (i3 != (num2.intValue() != 0 ? 5000 : 0)) {
                c37305Hmx.A00 = i3;
            }
            if (c37305Hmx.getContext() != null) {
                c37305Hmx.setTranslationY(c37305Hmx.getHeight() + C37305Hmx.A00(r0));
                c37305Hmx.setAlpha(0.0f);
                c37305Hmx.A04(c37305Hmx.A02, JCN.A00(c37305Hmx.A07));
                C37305Hmx.A01(c37305Hmx);
            }
        } catch (WindowManager.BadTokenException e) {
            c0nh.softReport("FDSInternalPopoverWindow", "You are attempting to call .show() on a popover window after your activity has stopped. This is generally unsafe & undefined behavior.", e);
        }
    }

    public final void A02(View view) {
        Context context = this.A0C;
        C37305Hmx c37305Hmx = new C37305Hmx(context, null);
        c37305Hmx.A07 = C0RG.A01;
        c37305Hmx.A08 = C0RG.A0C;
        C37208HkQ c37208HkQ = new C37208HkQ();
        c37208HkQ.A00 = c37305Hmx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37305Hmx.A04 = new GestureDetector(context, c37208HkQ);
        c37305Hmx.A0B = true;
        c37305Hmx.A01 = new HUM(c37305Hmx, 2);
        c37305Hmx.A02 = new HUM(c37305Hmx, 3);
        c37305Hmx.A09 = new KR4(c37305Hmx);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (this.A09) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 80);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.A01;
            c37305Hmx.addView(view, layoutParams);
        } else {
            c37305Hmx.addView(view);
        }
        if (this.A09 && this.A08) {
            c37305Hmx.setOnTouchListener(new ViewOnTouchListenerC42246K0d(view, this, 0));
        }
        c37305Hmx.A0B = this.A07;
        c37305Hmx.A05 = new C49345NmV(this, 0);
        c37305Hmx.A06 = new C49346NmW(this, 1);
        this.A05 = AbstractC93734aB.A1C(c37305Hmx);
    }
}
