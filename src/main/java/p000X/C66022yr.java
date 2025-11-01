package p000X;

import android.os.Vibrator;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* renamed from: X.2yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C66022yr extends AbstractC89334Eq {
    public FbUserSession A00;
    public C273418w A01;
    public C27542Cx3 A02;
    public C2QP A03;
    public boolean A04;
    public boolean A05;
    public int A06;

    public static final void A00(RecyclerView recyclerView, float f) {
        Object systemService = recyclerView.getContext().getSystemService("vibrator");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        long j = f == 1.0f ? 50L : 5L;
        int i = (int) (200.0f * f);
        if (i < 1) {
            i = 1;
        } else if (i > 200) {
            i = 200;
        }
        AbstractC185038n3.A00(vibrator, i, j);
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        View view;
        LinearLayoutManager linearLayoutManager2;
        C27542Cx3 c27542Cx3;
        int measuredWidth;
        Object objValueOf;
        C27542Cx3 c27542Cx32;
        C24750yX.A0G(recyclerView, 0);
        ((C8B4) C273418w.A0D(this.A01)).A01 = recyclerView.canScrollHorizontally(-1);
        ((C8B4) C273418w.A0D(this.A01)).A00 = new WeakReference(recyclerView);
        if (this.A06 == 1 && i != 1) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if ((abstractC882949k instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) abstractC882949k) != null && linearLayoutManager2.A1r() == 0 && ((c27542Cx3 = this.A02) == null || !c27542Cx3.A00)) {
                View viewA17 = linearLayoutManager2.A17(0);
                if (viewA17 != null) {
                    measuredWidth = viewA17.getMeasuredWidth();
                    objValueOf = Float.valueOf(viewA17.getX());
                } else {
                    measuredWidth = 0;
                    objValueOf = 0;
                }
                if (Math.abs(C18N.A00(objValueOf) / measuredWidth) <= 0.25f && (c27542Cx32 = this.A02) != null) {
                    c27542Cx32.A00();
                }
            }
        }
        this.A06 = i;
        AbstractC882949k abstractC882949k2 = recyclerView.A0K;
        if (!(abstractC882949k2 instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k2) == null) {
            return;
        }
        this.A03.A0C(this.A00, Long.valueOf(linearLayoutManager.A1r()), Long.valueOf(linearLayoutManager.A1t()));
        if (linearLayoutManager.A1r() == 0 && i == 0) {
            View viewA172 = linearLayoutManager.A17(0);
            C44C c44cA0l = recyclerView.A0l(0);
            float width = (((c44cA0l == null || (view = c44cA0l.A0I) == null) ? 0 : view.getWidth()) * 0.75f) + C18N.A00(viewA172 != null ? Float.valueOf(viewA172.getX()) : 0);
            if (width != 0.0f) {
                recyclerView.A13((int) width, 0);
                return;
            }
            if (C24750yX.A0R(viewA172 != null ? Float.valueOf(viewA172.getRotation()) : null, 0.0f) || viewA172 == null) {
                return;
            }
            viewA172.setRotation(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    @Override // p000X.AbstractC89334Eq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        View view;
        LinearLayoutManager linearLayoutManager2;
        int measuredWidth;
        Object objValueOf;
        C24750yX.A0G(recyclerView, 0);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if ((abstractC882949k instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) abstractC882949k) != null) {
            boolean zA1O = AnonymousClass001.A1O(linearLayoutManager2.A1r());
            if (zA1O != this.A05) {
                this.A05 = zA1O;
                if (zA1O) {
                    View viewA17 = linearLayoutManager2.A17(0);
                    if (viewA17 != null) {
                        measuredWidth = viewA17.getMeasuredWidth();
                        objValueOf = Float.valueOf(viewA17.getX());
                    } else {
                        measuredWidth = 0;
                        objValueOf = 0;
                    }
                    float fAbs = Math.abs(C18N.A00(objValueOf) / measuredWidth);
                    if (fAbs >= 0.25f) {
                        float f = ((1.0f - fAbs) - 0.25f) / 0.5f;
                        if (viewA17 != null) {
                            viewA17.setRotation(AbstractC066207a.A01(f, 0.0f, 1.0f) * (-12.0f));
                        }
                    }
                } else {
                    int iA0V = linearLayoutManager2.A0V();
                    for (int i3 = 0; i3 < iA0V; i3++) {
                        View viewA0g = linearLayoutManager2.A0g(i3);
                        if (viewA0g != null) {
                            viewA0g.setRotation(0.0f);
                        }
                    }
                }
            } else if (zA1O) {
            }
        }
        if (i >= 0 || this.A06 != 1) {
            return;
        }
        AbstractC882949k abstractC882949k2 = recyclerView.A0K;
        if (!(abstractC882949k2 instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k2) == null) {
            return;
        }
        View viewA172 = linearLayoutManager.A17(0);
        C44C c44cA0l = recyclerView.A0l(0);
        float width = (c44cA0l == null || (view = c44cA0l.A0I) == null) ? 0 : view.getWidth();
        float fAbs2 = Math.abs(C18N.A00(viewA172 != null ? Float.valueOf(viewA172.getX()) : 0) / width);
        if (fAbs2 > 0.25f) {
            if (fAbs2 < 0.75f) {
                this.A04 = true;
                A00(recyclerView, (0.75f - fAbs2) / 0.5f);
                return;
            }
            return;
        }
        linearLayoutManager.CuE(0, -((int) (width * 0.25f)));
        if (this.A04) {
            A00(recyclerView, 1.0f);
            this.A04 = false;
        }
    }
}
