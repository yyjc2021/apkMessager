package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import com.facebook.fbui.drawable.custom.AppKfNetworkDrawable;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.resources.p103ui.FbTextView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.AwW */
/* loaded from: classes6.dex */
public final class C23065AwW extends NestedScrollView {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public View A05;
    public FrameLayout A06;
    public ImageView A07;
    public RecyclerView A08;
    public FbUserSession A09;
    public C84553wO A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C34781ei A0D;
    public C55C A0E;
    public C26945Cm9 A0F;
    public C27459CvT A0G;
    public C28169DOt A0H;
    public C51723OzJ A0I;
    public DH0 A0J;
    public FbProgressBar A0K;
    public FbTextView A0L;
    public FbTextView A0M;
    public List A0N;
    public C0K4 A0O;
    public InterfaceC880948m A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;

    public static final void A00(C23065AwW c23065AwW) {
        if (c23065AwW.A0W) {
            return;
        }
        A01(c23065AwW);
        View view = c23065AwW.A05;
        view.clearAnimation();
        view.animate().alpha(1.0f).setDuration(250L).start();
        c23065AwW.A0W = true;
        c23065AwW.A0R(c23065AwW.A0N);
        A03(c23065AwW, 300L);
    }

    public static final void A01(C23065AwW c23065AwW) {
        int i = c23065AwW.A0R ? c23065AwW.A02 : c23065AwW.A01;
        if (i > 0) {
            HorizontalStaggeredLayoutManager horizontalStaggeredLayoutManager = (HorizontalStaggeredLayoutManager) c23065AwW.A0O.getValue();
            horizontalStaggeredLayoutManager.A02 = i;
            horizontalStaggeredLayoutManager.A0i();
            ((AbstractC882949k) horizontalStaggeredLayoutManager).A0F = true;
        }
        c23065AwW.A08.setVisibility(i <= 0 ? 8 : 0);
    }

    public static final void A02(C23065AwW c23065AwW, long j) {
        C4D0 c4d0;
        if (c23065AwW.A0N.isEmpty() || c23065AwW.A0S) {
            return;
        }
        c23065AwW.A0S = true;
        InterfaceC880948m interfaceC880948m = c23065AwW.A0P;
        C42701u9 c42701u9A02 = null;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        C26945Cm9 c26945Cm9 = c23065AwW.A0F;
        if (c26945Cm9 != null && (c4d0 = (C4D0) ((AbstractC142366lK) c26945Cm9.A00).A09.getValue()) != null) {
            c42701u9A02 = AbstractC42681u7.A02(null, null, new C43330KdX(c23065AwW, null, 11, j), c4d0, 3);
        }
        c23065AwW.A0P = c42701u9A02;
    }

    public static final void A03(C23065AwW c23065AwW, long j) {
        if (c23065AwW.A0W) {
            if (c23065AwW.A0V) {
                A05(c23065AwW, C29370DrX.A00, 360.0f, 1, 1500L, j);
            } else {
                A04(c23065AwW, j);
            }
            A02(c23065AwW, j);
        }
    }

    public static final void A04(C23065AwW c23065AwW, long j) {
        C4D0 c4d0;
        C4D0 c4d02;
        C26945Cm9 c26945Cm9 = c23065AwW.A0F;
        if (c26945Cm9 == null || ((AbstractC142366lK) c26945Cm9.A00).A09.getValue() == null) {
            return;
        }
        ImageView imageView = c23065AwW.A07;
        imageView.animate().cancel();
        imageView.setRotation(0.0f);
        Context context = c23065AwW.getContext();
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        Drawable drawable = context.getDrawable(c50202Iy.A03(C0RG.A0n));
        if (C34781ei.A0T()) {
            if (drawable instanceof AppKfNetworkDrawable) {
                drawable = ((AbstractC45871zv) drawable).A00;
            }
            if (drawable instanceof C55F) {
                c23065AwW.A07.setImageDrawable(drawable);
                C26945Cm9 c26945Cm92 = c23065AwW.A0F;
                if (c26945Cm92 == null || (c4d02 = (C4D0) ((AbstractC142366lK) c26945Cm92.A00).A09.getValue()) == null) {
                    return;
                }
                AbstractC42681u7.A02(null, null, new C43330KdX(drawable, null, 12, j), c4d02, 3);
                return;
            }
            return;
        }
        C55C c55c = c23065AwW.A0E;
        imageView.setImageDrawable(c55c != null ? c55c.A00 : null);
        C55C c55c2 = c23065AwW.A0E;
        if (c55c2 != null) {
            C26945Cm9 c26945Cm93 = c23065AwW.A0F;
            if (c26945Cm93 == null || (c4d0 = (C4D0) ((AbstractC142366lK) c26945Cm93.A00).A09.getValue()) == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC42681u7.A02(null, null, new C43330KdX(c55c2, null, 10, j), c4d0, 3);
        }
    }

    public static final void A05(C23065AwW c23065AwW, Function0 function0, float f, int i, long j, long j2) {
        ImageView imageView = c23065AwW.A07;
        imageView.animate().cancel();
        AbstractC22354AkF.A16(imageView.animate().setStartDelay(j2).rotationBy(f).setDuration(j), new RunnableC28882DiJ(c23065AwW, function0, f, i, j));
    }

    public static final void A06(C23065AwW c23065AwW, boolean z) {
        C4D0 c4d0;
        boolean zA1U = AbstractC93754aD.A1U(c23065AwW.A0R ? 1 : 0, z ? 1 : 0);
        c23065AwW.A0R = z;
        if (c23065AwW.A0W) {
            if (zA1U) {
                A01(c23065AwW);
            }
        } else {
            if (c23065AwW.A0U == z) {
                A00(c23065AwW);
                return;
            }
            C26945Cm9 c26945Cm9 = c23065AwW.A0F;
            if (c26945Cm9 == null || (c4d0 = (C4D0) ((AbstractC142366lK) c26945Cm9.A00).A09.getValue()) == null) {
                return;
            }
            C22589Ao8.A09(c23065AwW, c4d0, 19);
        }
    }

    public void A0P() {
        if (this.A09 != null) {
            return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    public final void A0Q() {
        C6F9 c6f9;
        this.A08.A0t();
        this.A0S = false;
        InterfaceC880948m interfaceC880948m = this.A0P;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A0P = null;
        C55C c55c = this.A0E;
        if (c55c != null && (c6f9 = c55c.A00) != null) {
            c6f9.stop();
        }
        ImageView imageView = this.A07;
        imageView.animate().cancel();
        imageView.setRotation(0.0f);
    }

    public final void A0R(List list) {
        C24750yX.A0G(list, 0);
        this.A0N = list;
        C51723OzJ c51723OzJ = this.A0I;
        if (c51723OzJ == null) {
            throw AnonymousClass001.A0P("Adapter is not yet initialized! Call initialize() first.");
        }
        List list2 = c51723OzJ.A00;
        C24750yX.A0G(list2, 1);
        C23175AyR c23175AyR = new C23175AyR();
        c23175AyR.A01 = list2;
        c23175AyR.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2QH c2qhA00 = C2QF.A00(c23175AyR, true);
        list2.clear();
        list2.addAll(list);
        c51723OzJ.A03 = c51723OzJ.A03;
        c2qhA00.A02(c51723OzJ);
        A02(this, 0L);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1865936049);
        super.onAttachedToWindow();
        C6HL.A02(this.A0H);
        RecyclerView recyclerView = this.A08;
        recyclerView.A16.add(this.A0J);
        C0DX.A0C(1421685310, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-863581553);
        super.onDetachedFromWindow();
        this.A08.A1I(this.A0J);
        C6HL.A03(this.A0H);
        C0DX.A0C(-322440285, iA06);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = C0DX.A06(1842229993);
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 <= 0) {
            i5 = -1648804547;
        } else {
            post(new RunnableC28743Dg4(this, i2));
            if (!this.A0W || Build.VERSION.SDK_INT < 30) {
                A06(this, false);
                i5 = 418714647;
            } else {
                i5 = 1436557873;
            }
        }
        C0DX.A0C(i5, iA06);
    }
}
