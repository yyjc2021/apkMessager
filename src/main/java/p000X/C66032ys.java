package p000X;

import android.os.Vibrator;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.2ys */
/* loaded from: classes2.dex */
public final class C66032ys extends AbstractC89334Eq {
    public C0X0 A00;
    public FbUserSession A01;
    public C273418w A02;
    public C44791xx A03;
    public InterfaceC881948z A04;
    public InterfaceC90114Ij A05;
    public C78473kk A06;
    public C31991Xn A07;
    public C2QP A08;
    public C0K4 A09;
    public C0K4 A0A;
    public C0K4 A0B;
    public C0K4 A0C;
    public C0K4 A0D;
    public volatile float A0E;
    public volatile float A0F;
    public volatile int A0G;
    public volatile boolean A0H;
    public volatile boolean A0I;
    public volatile boolean A0J;
    public volatile boolean A0K;
    public volatile boolean A0L;
    public volatile boolean A0M;
    public volatile int A0N;
    public volatile int A0O;
    public volatile boolean A0P;

    public static float A00(C0K4 c0k4) {
        return ((Number) c0k4.getValue()).floatValue();
    }

    private final void A01(RecyclerView recyclerView) {
        int iA0W;
        int i;
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        View viewA17 = null;
        if (!(abstractC882949k instanceof LinearLayoutManager) || abstractC882949k == null || (iA0W = abstractC882949k.A0W()) <= 3 || A04(recyclerView) || iA0W - 1 < 0 || i >= iA0W) {
            return;
        }
        try {
            viewA17 = abstractC882949k.A17(i);
        } catch (Exception unused) {
        }
        if (viewA17 != null) {
            try {
            } catch (Exception unused2) {
            } catch (Throwable th) {
                this.A0J = false;
                this.A0G = -1;
                throw th;
            }
            if (this.A0J || this.A0G == i) {
                this.A0J = false;
                this.A0G = -1;
                return;
            }
            this.A0J = true;
            this.A0G = i;
            if (AbstractC882949k.A04(viewA17) == i) {
                viewA17.setScaleX(A00(this.A09));
                viewA17.setScaleY(A00(this.A09));
                viewA17.setTranslationY(0.0f);
            }
            this.A0J = false;
            this.A0G = -1;
        }
    }

    private final void A02(RecyclerView recyclerView) {
        try {
            if (this.A0P) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != null) {
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationY(0.0f);
                }
            }
            this.A0J = false;
            this.A0G = -1;
        } catch (Exception unused) {
            this.A0J = false;
            this.A0G = -1;
        }
    }

    public static final void A03(RecyclerView recyclerView, float f) {
        Vibrator vibrator;
        try {
            Object systemService = recyclerView.getContext().getSystemService("vibrator");
            if (!(systemService instanceof Vibrator) || (vibrator = (Vibrator) systemService) == null) {
                return;
            }
            int i = (int) (150.0f * f);
            if (i < 75) {
                i = 75;
            } else if (i > 150) {
                i = MapboxConstants.ANIMATION_DURATION_SHORT;
            }
            AbstractC185038n3.A00(vibrator, i, 50L);
        } catch (Exception unused) {
        }
    }

    private final boolean A04(RecyclerView recyclerView) {
        try {
            if (recyclerView.A04 > 0 || recyclerView.isLayoutRequested() || recyclerView.isInLayout() || recyclerView.A0H == null) {
                return true;
            }
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            LinearLayoutManager linearLayoutManager = abstractC882949k instanceof LinearLayoutManager ? (LinearLayoutManager) abstractC882949k : null;
            int iA0W = linearLayoutManager != null ? linearLayoutManager.A0W() : 0;
            if (iA0W == this.A0N) {
                return false;
            }
            this.A0N = iA0W;
            try {
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    if (childAt != null) {
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        childAt.setTranslationY(0.0f);
                    }
                }
                this.A0G = -1;
                this.A0J = false;
                return true;
            } catch (Exception unused) {
                this.A0G = -1;
                this.A0J = false;
                return true;
            }
        } catch (Exception unused2) {
            return true;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:235:0x016e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // p000X.AbstractC89334Eq
    public void A06(final androidx.recyclerview.widget.RecyclerView r18, int r19) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C66032ys.A06(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        float f;
        float fMax;
        int iA0W;
        int i3;
        C24750yX.A0G(recyclerView, 0);
        if (this.A0O == 1 || this.A0O == 2) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null) {
                return;
            }
            int iA0W2 = linearLayoutManager.A0W();
            int iA1t = linearLayoutManager.A1t();
            int iA1r = linearLayoutManager.A1r();
            if (iA0W2 <= 3 || iA1t < 0 || iA1t >= iA0W2) {
                return;
            }
            if (iA1t != iA0W2 - 1 || i <= 0) {
                if (i < 0) {
                    f = 0.0f;
                    if (iA1r > 0 || !recyclerView.canScrollHorizontally(-1)) {
                        fMax = Math.max(0.0f, this.A0F + i);
                        this.A0F = fMax;
                        if (fMax <= 0.0f) {
                            this.A0I = false;
                            A01(recyclerView);
                        }
                    } else {
                        this.A0F = 0.0f;
                        this.A0I = false;
                    }
                    this.A0L = false;
                    this.A0E = f;
                }
                return;
            }
            fMax = this.A0F + i;
            this.A0F = fMax;
            this.A0I = true;
            AbstractC882949k abstractC882949k2 = recyclerView.A0K;
            if (!(abstractC882949k2 instanceof LinearLayoutManager) || abstractC882949k2 == null || (iA0W = abstractC882949k2.A0W()) <= 3 || A04(recyclerView) || iA0W - 1 < 0 || i3 >= iA0W) {
                return;
            }
            try {
                View viewA17 = abstractC882949k2.A17(i3);
                if (viewA17 != null) {
                    if (AbstractC882949k.A04(viewA17) == i3) {
                        f = 0.0f;
                        float fA01 = AbstractC066207a.A01(fMax / A00(this.A0C), 0.0f, 1.0f);
                        if (this.A0J || this.A0G == i3) {
                            return;
                        }
                        try {
                            try {
                                this.A0J = true;
                                this.A0G = i3;
                                try {
                                    int iA04 = AbstractC882949k.A04(viewA17);
                                    if (iA04 == i3) {
                                        if (iA04 == iA0W - 1) {
                                            float fA00 = A00(this.A09) + ((A00(this.A0A) - A00(this.A09)) * fA01);
                                            viewA17.setScaleX(fA00);
                                            viewA17.setScaleY(fA00);
                                            viewA17.setTranslationY(-(fA01 * 10.0f));
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                this.A0J = false;
                                this.A0G = -1;
                                boolean z = this.A0L;
                                float f2 = this.A0E;
                                if (fMax >= A00(this.A0B)) {
                                    float fA002 = A00(this.A0C) - A00(this.A0B);
                                    if (fA002 > 0.0f) {
                                        float fA012 = AbstractC066207a.A01((fMax - A00(this.A0B)) / fA002, 0.3f, 1.0f);
                                        if (!z || fA012 >= f2 + 0.15f) {
                                            A03(recyclerView, fA012);
                                            this.A0L = true;
                                            this.A0E = fA012;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                this.A0L = false;
                                this.A0E = f;
                            } catch (Exception unused2) {
                            }
                        } finally {
                            this.A0J = false;
                            this.A0G = -1;
                        }
                    }
                }
            } catch (Exception unused3) {
            }
        }
    }
}
