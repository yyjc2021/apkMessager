package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.widget.RoundedCornersFrameLayout;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hzg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37890Hzg extends DialogC39082Ift {
    public static final int A08 = (int) (44.0f * AbstractC22356AkH.A0D().density);
    public DialogInterface.OnDismissListener A00;
    public View A01;
    public View A02;
    public final int A03;
    public final RoundedCornersFrameLayout A04;
    public final L02 A05;
    public final C118825ig A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010b A[PHI: r18
      0x010b: PHI (r18v1 boolean) = (r18v0 boolean), (r18v3 boolean) binds: [B:25:0x00de, B:27:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC37890Hzg(Context context, C113595Um c113595Um, L02 l02, C118825ig c118825ig, String str) {
        C42393K5v c42393K5v;
        C42393K5v c42393K5v2;
        Integer numValueOf;
        super(context, 0);
        C24750yX.A0G(c113595Um, 4);
        WeakReference weakReferenceA1C = null;
        this.A06 = c118825ig;
        this.A05 = l02;
        this.A07 = str;
        int i = l02.getBoolean(53, false) ? 0 : A08;
        this.A03 = i;
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 35);
        boolean z = l02.getBoolean(58, false);
        int iAf3 = l02.Af3(c118825ig, 41, 55, 0);
        iAf3 = iAf3 == 0 ? AbstractC36435HSq.A0H(context) : iAf3;
        A0E(false, iAf3);
        A06(A08);
        Context context2 = c118825ig.A00;
        C39249IkR c39249IkR = new C39249IkR(context2, this);
        this.A04 = c39249IkR;
        float fA00 = JCC.A00(context, 16.0f);
        c39249IkR.A0U(fA00, fA00, 0.0f, 0.0f);
        Paint paint = ((RoundedCornersFrameLayout) c39249IkR).A01;
        if (paint != null) {
            paint.setColor(iAf3);
        }
        ((RoundedCornersFrameLayout) c39249IkR).A00 = iAf3;
        if (l02.getBoolean(66, false)) {
            A05(0.0f);
        } else {
            A05(0.4f);
            if (this.A0M) {
                this.A0M = false;
            }
            A0C(true);
            ((DialogC39082Ift) this).A00 = AbstractC22353AkE.A03(context, EnumC41571rt.A18);
        }
        this.A0H = l02.getBoolean(65, false);
        int iA00 = L02.A00(l02, 0.0f, 44);
        int i2 = l02.getInt(45, 0);
        int iA05 = c113595Um.A05() - i;
        int iMin = iA00 > 0 ? Math.min(iA00, iA05) : i2 > 0 ? (int) ((Math.min(100.0f, i2) / 100.0f) * iA05) : 0;
        int iA002 = L02.A00(l02, 0.0f, 49);
        int i3 = l02.getInt(50, 0);
        if (iA002 > 0) {
            C42397K5z c42397K5z = new C42397K5z();
            c42397K5z.A00 = iA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C42394K5w c42394K5w = new C42394K5w();
            c42394K5w.A00 = i;
            c42394K5w.A01 = c42397K5z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42393K5v2 = c42394K5w;
        } else {
            if (i3 > 0) {
                float fMin = Math.min(100.0f, i3) / 100.0f;
                C42396K5y c42396K5y = new C42396K5y();
                if (fMin < 0.0f) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("Given invalid ratio: ", fMin));
                }
                c42396K5y.A00 = fMin;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C42394K5w c42394K5w2 = new C42394K5w();
                c42394K5w2.A00 = i;
                c42394K5w2.A01 = c42396K5y;
                c42393K5v = c42394K5w2;
            } else {
                C42393K5v c42393K5v3 = new C42393K5v();
                c42393K5v3.A00 = i;
                c42393K5v = c42393K5v3;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42393K5v2 = c42393K5v;
        }
        if (iMin != 0) {
            if (!z) {
                c39249IkR.setMinimumHeight(iMin);
            }
            C42395K5x c42395K5x = new C42395K5x();
            c42395K5x.A00 = iMin;
            c42395K5x.A01 = c42393K5v2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42393K5v2 = c42395K5x;
        }
        A09(c42393K5v2);
        A0B(!l02.getBoolean(42, false));
        boolean z2 = false;
        if (!l02.getBoolean(54, false)) {
            z2 = true;
            C24750yX.A0C(context2);
            Activity activityA00 = C0A0.A00(context2);
            if (activityA00 != null) {
                weakReferenceA1C = AbstractC93734aB.A1C(activityA00);
                numValueOf = Integer.valueOf(activityA00.getRequestedOrientation());
                activityA00.setRequestedOrientation(1);
            } else {
                numValueOf = null;
            }
        }
        super.setOnDismissListener(new DialogInterfaceOnDismissListenerC42104JvX(abstractC41993JtOA05, this, numValueOf, weakReferenceA1C, z2));
        A07(new C42375K5d(context));
    }

    @Override // p000X.DialogC39082Ift, android.app.Dialog
    public void onBackPressed() {
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(this.A05, this.A06, 57);
        if (abstractC41993JtOA05 == null) {
            super.onBackPressed();
        } else {
            abstractC41993JtOA05.A06();
        }
    }

    @Override // p000X.DialogC39082Ift, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        int i;
        C24750yX.A0G(view, 0);
        this.A01 = view;
        RoundedCornersFrameLayout roundedCornersFrameLayout = this.A04;
        roundedCornersFrameLayout.removeAllViews();
        int iA00 = 0;
        if (this.A05.getBoolean(42, false)) {
            i = 0;
        } else {
            View view2 = this.A02;
            if (view2 == null) {
                Context context = getContext();
                C24750yX.A0C(context);
                int iA002 = JCC.A00(context, 40.0f);
                int iA003 = JCC.A00(context, 4.0f);
                C62O c62oA0j = AbstractC36438HSt.A0j();
                c62oA0j.setShape(0);
                AbstractC36436HSr.A0x(context, c62oA0j, EnumC41571rt.A0H, C41601rw.A02);
                c62oA0j.setSize(iA002, iA003);
                c62oA0j.setCornerRadius(JCC.A00(context, 2.0f));
                view2 = new View(context);
                view2.setBackground(c62oA0j);
                ECG.A1A(view2, iA002, iA003);
                this.A02 = view2;
            }
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 != null) {
                i = layoutParams2.height;
                iA00 = layoutParams2.width;
            } else {
                i = 0;
            }
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iA00, i);
            layoutParams3.gravity = 1;
            Context context2 = getContext();
            C24750yX.A0C(context2);
            iA00 = JCC.A00(context2, 8.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = iA00;
            roundedCornersFrameLayout.addView(this.A02, layoutParams3);
            AbstractC36437HSs.A1K(roundedCornersFrameLayout, this, 7);
            K07.A01(roundedCornersFrameLayout, this, 8);
            roundedCornersFrameLayout.setFocusable(true);
        }
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = iA00 + i;
        roundedCornersFrameLayout.addView(view, layoutParams4);
        super.setContentView(roundedCornersFrameLayout, new ViewGroup.LayoutParams(-1, -2));
    }

    @Override // p000X.AbstractDialogC37018HhD, android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.A00 = onDismissListener;
    }

    @Override // p000X.DialogC39082Ift, p000X.AbstractDialogC37018HhD, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            Window window = getWindow();
            C24750yX.A0F(window);
            window.setSoftInputMode(16);
            String string = this.A05.getString(63);
            if (string != null) {
                Window window2 = getWindow();
                C24750yX.A0F(window2);
                window2.setTitle(string);
            }
            AbstractC36939Hfp.A00(this.A06);
            if (C18N.A1X(C1CO.A08(), 36310770222957935L)) {
                Window window3 = getWindow();
                C24750yX.A0F(window3);
                window3.setFlags(1024, 1024);
            }
        }
        L02 l02 = this.A05;
        AbstractC41942Js9.A03(this, this.A07, l02.Aeo());
        A0F(false, false);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, this.A06, 36);
        if (abstractC41993JtOA05 != null) {
            abstractC41993JtOA05.A06();
        }
    }
}
