package p000X;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.4O7 */
/* loaded from: classes3.dex */
public abstract class C4O7 {
    public int A00 = -1;
    public View A01;
    public AbstractC882949k A02;
    public RecyclerView A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final AnonymousClass672 A07;

    public C4O7() {
        AnonymousClass672 anonymousClass672 = new AnonymousClass672();
        anonymousClass672.A04 = -1;
        anonymousClass672.A06 = false;
        anonymousClass672.A00 = 0;
        anonymousClass672.A02 = 0;
        anonymousClass672.A03 = 0;
        anonymousClass672.A01 = Integer.MIN_VALUE;
        anonymousClass672.A05 = null;
        this.A07 = anonymousClass672;
    }

    public PointF A00(int i) {
        Object obj = this.A02;
        if (obj instanceof InterfaceC90654Kx) {
            return ((InterfaceC90654Kx) obj).AHO(i);
        }
        Log.w("RecyclerView", AbstractC10760Rg.A0Z("You should override computeScrollVectorForPosition when the LayoutManager does not implement ", InterfaceC90654Kx.class.getCanonicalName()));
        return null;
    }

    public void A01() {
    }

    public final void A02() {
        if (this.A05) {
            this.A05 = false;
            A03();
            this.A03.mState.A06 = -1;
            this.A01 = null;
            this.A00 = -1;
            this.A04 = false;
            AbstractC882949k abstractC882949k = this.A02;
            if (abstractC882949k.A06 == this) {
                abstractC882949k.A06 = null;
            }
            this.A02 = null;
            this.A03 = null;
        }
    }

    public abstract void A03();

    public void A04(int i, int i2) {
        PointF pointFA00;
        RecyclerView recyclerView = this.A03;
        if (this.A00 == -1 || recyclerView == null) {
            A02();
        }
        if (this.A04 && this.A01 == null && this.A02 != null && (pointFA00 = A00(this.A00)) != null) {
            float f = pointFA00.x;
            if (f != 0.0f || pointFA00.y != 0.0f) {
                recyclerView.A17((int) Math.signum(f), null, (int) Math.signum(pointFA00.y));
            }
        }
        this.A04 = false;
        View view = this.A01;
        if (view != null) {
            if (RecyclerView.A05(view) == this.A00) {
                View view2 = this.A01;
                AnonymousClass672 anonymousClass672 = this.A07;
                A05(view2, anonymousClass672);
                anonymousClass672.A01(recyclerView);
                A02();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.A01 = null;
            }
        }
        if (this.A05) {
            AnonymousClass672 anonymousClass6722 = this.A07;
            C4O8 c4o8 = (C4O8) this;
            if (((C4O7) c4o8).A03.A0K.A0V() != 0) {
                int i3 = c4o8.A01;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                c4o8.A01 = i4;
                int i5 = c4o8.A02;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                c4o8.A02 = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF pointFA002 = c4o8.A00(((C4O7) c4o8).A00);
                    if (pointFA002 != null) {
                        float f2 = pointFA002.x;
                        if (f2 != 0.0f || pointFA002.y != 0.0f) {
                            float f3 = pointFA002.y;
                            float fSqrt = (float) Math.sqrt((f2 * f2) + (f3 * f3));
                            float f4 = f2 / fSqrt;
                            pointFA002.x = f4;
                            float f5 = f3 / fSqrt;
                            pointFA002.y = f5;
                            c4o8.A03 = pointFA002;
                            c4o8.A01 = (int) (f4 * 10000.0f);
                            c4o8.A02 = (int) (f5 * 10000.0f);
                            anonymousClass6722.A00(c4o8.A07, (int) (c4o8.A01 * 1.2f), (int) (c4o8.A02 * 1.2f), (int) (c4o8.A09(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) * 1.2f));
                        }
                    }
                    anonymousClass6722.A04 = ((C4O7) c4o8).A00;
                    c4o8.A02();
                }
            } else {
                c4o8.A02();
            }
            boolean z = anonymousClass6722.A04 >= 0;
            anonymousClass6722.A01(recyclerView);
            if (z && this.A05) {
                this.A04 = true;
                recyclerView.mViewFlinger.A00();
            }
        }
    }

    public abstract void A05(View view, AnonymousClass672 anonymousClass672);
}
