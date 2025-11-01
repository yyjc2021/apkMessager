package p000X;

import android.content.Context;
import android.view.MotionEvent;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.SMd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56627SMd extends CustomFrameLayout {
    public C36748Hcc A00;
    public SettableFuture A01;
    public SettableFuture A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public C113465Tw A06;
    public final C113475Ty A07;
    public final C113475Ty A08;
    public final C0M4 A09;
    public static final C865641e A0B = C865641e.A03(200.0d, 7.0d);
    public static final C865641e A0A = C865641e.A01();

    public AbstractC56627SMd(Context context) {
        super(context, null, 0);
        this.A09 = C271818c.A00(114840);
        this.A03 = true;
        HTL htlA0s = AbstractC36435HSq.A0s(458);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        AbstractC93744aC.A17(context);
        this.A00 = htlA0s.A04(this);
        this.A05 = ECG.A1a(interfaceC90164IoA08, 36315146783565359L);
        C113465Tw c113465Tw = (C113465Tw) C272118f.A01(67306);
        this.A06 = c113465Tw;
        this.A02 = null;
        this.A01 = null;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(A0B);
        c113475Ty.A00 = 0.004999999888241291d;
        c113475Ty.A02 = 0.004999999888241291d;
        c113475Ty.A03();
        c113475Ty.A02();
        c113475Ty.A0A(new SLf(this));
        this.A08 = c113475Ty;
        C113475Ty c113475Ty2 = new C113475Ty(this.A06);
        c113475Ty2.A09(A0A);
        c113475Ty2.A00 = 0.004999999888241291d;
        c113475Ty2.A02 = 0.004999999888241291d;
        c113475Ty2.A05 = true;
        c113475Ty2.A03();
        c113475Ty2.A02();
        c113475Ty2.A0A(new SLe(this));
        this.A07 = c113475Ty2;
    }

    public static void A05(AbstractC56627SMd abstractC56627SMd, double d) {
        if (abstractC56627SMd.A04) {
            return;
        }
        C113475Ty c113475Ty = abstractC56627SMd.A07;
        double d2 = c113475Ty.A01;
        SettableFuture settableFuture = abstractC56627SMd.A01;
        if (d2 != d) {
            if (settableFuture != null) {
                settableFuture.cancel(false);
            }
            abstractC56627SMd.A01 = C18N.A0f();
            c113475Ty.A07(d);
        }
    }

    public void A0U() {
        SettableFuture settableFuture = this.A02;
        if (settableFuture != null) {
            settableFuture.cancel(false);
            this.A02 = null;
        }
        SettableFuture settableFuture2 = this.A01;
        if (settableFuture2 != null) {
            settableFuture2.cancel(false);
            this.A01 = null;
        }
        this.A08.A01();
        this.A07.A01();
        C36748Hcc c36748Hcc = this.A00;
        C36748Hcc.A01(c36748Hcc);
        C36748Hcc.A03(c36748Hcc);
        c36748Hcc.A03.A01();
        c36748Hcc.A04.A01();
        super.setOnTouchListener(null);
        this.A04 = true;
    }

    public void A0V() {
        if (this.A04) {
            return;
        }
        SettableFuture settableFuture = this.A01;
        if (settableFuture != null) {
            if (this.A07.A01 != 0.0d) {
                settableFuture.cancel(false);
                this.A01 = null;
            } else {
                settableFuture.set(null);
            }
        }
        C113475Ty c113475Ty = this.A07;
        c113475Ty.A06(0.0d);
        c113475Ty.A02();
    }

    public void A0W(boolean z) {
        if (!this.A05) {
            setDrawingCacheEnabled(z);
            return;
        }
        JXW jxw = (JXW) this.A09.get();
        if (z) {
            jxw.A01(this);
        } else {
            jxw.A00(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        if (this.A03) {
            AbstractC36439HSu.A1A(this);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                f = motionEvent.getAction() == 0 ? 0.91f : 1.0f;
            }
            if (this.A05 && !this.A04) {
                SettableFuture settableFuture = this.A02;
                if (settableFuture != null) {
                    settableFuture.cancel(false);
                    this.A02 = null;
                }
                C113475Ty c113475Ty = this.A08;
                c113475Ty.A06(f);
                c113475Ty.A02();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
