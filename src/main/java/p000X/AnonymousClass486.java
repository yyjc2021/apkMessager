package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import com.facebook.common.callercontext.CallerContextable;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.486 */
/* loaded from: classes3.dex */
public abstract class AnonymousClass486 extends Drawable implements Drawable.Callback, CallerContextable, InterfaceC90824Ls {
    public static final String __redex_internal_original_name = "AsyncDrawable";
    public C49x A00;
    public boolean A01;
    public Drawable A02;
    public boolean A03;
    public final Handler A05 = new Handler(Looper.getMainLooper());
    public final Runnable A06 = new Runnable() { // from class: X.2FZ
        public static final String __redex_internal_original_name = "AsyncDrawable$invalidateRunnable$1";

        public C2FZ() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.A00.invalidateSelf();
            } catch (NullPointerException unused) {
                this.A00.invalidateSelf();
            } catch (Exception e) {
                Locale locale = Locale.US;
                C49E c49e = this.A00.A00.A02;
                throw C18N.A0r(C18N.A0x(locale, "Unable to invalidate Drawable (%s) by %s", Arrays.copyOf(new Object[]{c49e.A02, c49e.A01}, 2)), e);
            }
        }
    };
    public final AtomicBoolean A07 = new AtomicBoolean();
    public final Rect A04 = new Rect();

    public AnonymousClass486(C49x c49x) {
        this.A00 = c49x;
    }

    public static final void A02(AnonymousClass486 anonymousClass486) {
        if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            anonymousClass486.A06.run();
        } else {
            anonymousClass486.A05.post(anonymousClass486.A06);
        }
    }

    private final boolean A03() {
        if (!this.A07.compareAndSet(true, false)) {
            return false;
        }
        C49E c49e = this.A00.A02;
        c49e.A06.decrementAndGet();
        C49E.A01(c49e);
        Iterator it = c49e.A03.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object obj = ((Reference) it.next()).get();
            if (obj == null) {
                it.remove();
            } else if (obj.equals(this)) {
                it.remove();
                break;
            }
        }
        C49E.A00(c49e);
        return true;
    }

    public abstract C49x A04(C49x c49x);

    public void A05() {
        C49x c49x = this.A00;
        if (c49x.A00 != 17) {
            c49x.A00 = 17;
            this.A01 = true;
            A02(this);
        }
    }

    public abstract void A06(Canvas canvas, Paint paint, Rect rect);

    @NeverInline
    public final void A07(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.A02;
        if (drawable3 != null && drawable3.getCallback() == this && (drawable2 = this.A02) != null) {
            drawable2.setCallback(null);
        }
        this.A02 = drawable;
        drawable.setCallback(this);
        if (A0A()) {
            return;
        }
        A02(this);
    }

    public void A08(boolean z) {
    }

    public final boolean A09() {
        int i;
        if (!this.A07.compareAndSet(false, true)) {
            return false;
        }
        C49E c49e = this.A00.A02;
        boolean z = false;
        try {
            C02M.A05("attach_network_drawable", 767846591);
            c49e.A06.incrementAndGet();
            if (c49e.A08 != null) {
                i = -1282289898;
            } else {
                WeakReference weakReference = new WeakReference(this);
                Queue queue = c49e.A03;
                queue.add(weakReference);
                z = true;
                if (c49e.A08 == null) {
                    C49E.A02(c49e);
                    i = -1725957405;
                } else {
                    z = !queue.remove(weakReference);
                    i = 1027584743;
                }
            }
            C02M.A00(i);
            return z;
        } catch (Throwable th) {
            C02M.A00(455352837);
            throw th;
        }
    }

    public abstract boolean A0A();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A01) {
            Rect bounds = getBounds();
            C24750yX.A0C(bounds);
            Gravity.apply(this.A00.A00, getIntrinsicWidth(), getIntrinsicHeight(), bounds, this.A04, getLayoutDirection());
        }
        this.A01 = false;
        C49E c49e = this.A00.A02;
        A09();
        if (A0A()) {
            A06(canvas, this.A00.A01, this.A04);
        } else {
            Drawable drawable = this.A02;
            if (drawable != null) {
                drawable.setBounds(this.A04);
                Drawable drawable2 = this.A02;
                if (drawable2 != null) {
                    drawable2.draw(canvas);
                }
            }
        }
        Paint paint = c49e.A00;
        if (paint != null) {
            canvas.drawRect(this.A04, paint);
        }
    }

    public final void finalize() {
        int i;
        int iA03 = C0DX.A03(-470091881);
        if (A03()) {
            AbstractC17300kB.A04(AnonymousClass486.class, "AsyncDrawable with url %s wasn't hidden before it was GC'd. Please call setVisible(false, ___ ) in View.onDetachedFromWindow()", this.A00.A02.A02);
            i = 882691128;
        } else {
            i = 1816612074;
        }
        C0DX.A09(i, iA03);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A00.A01.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public abstract int getIntrinsicHeight();

    @Override // android.graphics.drawable.Drawable
    public abstract int getIntrinsicWidth();

    @Override // android.graphics.drawable.Drawable
    public abstract int getOpacity();

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.A03 && super.mutate() == this) {
            this.A00 = A04(this.A00);
            this.A03 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A01 = true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.A01.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.A01.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (z) {
            A09();
            this.A01 = true;
        } else {
            A03();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0G(runnable, 1);
        unscheduleSelf(runnable);
    }
}
