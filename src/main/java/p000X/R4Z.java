package p000X;

import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Field;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R4Z implements InterfaceC162167iI {
    public Handler A00;
    public LinkedList A01;
    public boolean A02;
    public final Object A03 = AnonymousClass001.A0S();
    public final C96634fo A04;
    public final C96634fo A05;
    public final /* synthetic */ C95514dd A06;

    public R4Z(C95514dd c95514dd) {
        this.A06 = c95514dd;
        C96634fo c96634fo = new C96634fo();
        c96634fo.mFixer = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c96634fo;
        C96634fo c96634fo2 = new C96634fo();
        c96634fo2.mFixer = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c96634fo2;
        this.A01 = C18N.A11();
        this.A02 = false;
    }

    public static void A00(R4Z r4z) {
        LinkedList linkedListA02;
        Handler handler;
        try {
            if (AbstractC96574fi.A01 != null) {
                if (AbstractC96574fi.A02() == AbstractC96574fi.A01) {
                    return;
                }
            }
        } catch (IllegalAccessException unused) {
        }
        try {
            boolean zA04 = AbstractC96574fi.A04();
            String strA00 = AbstractC93724aA.A00(618);
            if (!zA04) {
                throw AnonymousClass001.A0P(strA00);
            }
            Object obj = AbstractC96574fi.A00;
            obj.getClass();
            synchronized (obj) {
                try {
                    linkedListA02 = AbstractC96574fi.A02();
                    AbstractC96574fi.A03(r4z.A05, r4z.A04);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (linkedListA02 == null || linkedListA02.isEmpty()) {
                return;
            }
            synchronized (r4z.A03) {
                try {
                    r4z.A01.addAll(linkedListA02);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (r4z.A02 || (handler = r4z.A00) == null) {
                return;
            }
            handler.sendEmptyMessageDelayed(1, 100L);
            r4z.A02 = true;
        } catch (IllegalAccessException e) {
            r4z.A06.A08(e);
        }
    }

    public void A01() {
        if (AbstractC96574fi.A04()) {
            this.A00 = new HandlerC51358Orc(AbstractC96574fi.A00().getLooper(), this, 1);
            A00(this);
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC057302p.A01(new C51720Oyp(this, 1));
                if (AbstractC09950Nn.A00() == null) {
                    this.A06.A07(AbstractC93724aA.A00(874));
                }
                AbstractC057302p.A01(new C51720Oyp(this, 2));
                Field field = C09970Np.A04;
                new C09970Np(AbstractC96574fi.A00(), "queued-pending-work");
            }
        }
    }

    @Override // p000X.InterfaceC162167iI
    public void CkQ(Runnable runnable) {
        Handler handler;
        synchronized (this.A03) {
            this.A01.add(runnable);
        }
        if (this.A02 || (handler = this.A00) == null) {
            return;
        }
        handler.sendEmptyMessageDelayed(1, 100L);
        this.A02 = true;
    }
}
