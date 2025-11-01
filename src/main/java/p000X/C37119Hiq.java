package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hiq */
/* loaded from: classes8.dex */
public final class C37119Hiq extends Drawable implements Drawable.Callback, InterfaceC44452Kwu {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public FbUserSession A05;
    public InterfaceC44307KuS A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public boolean A09;

    private final ImmutableList A00() {
        ImmutableList immutableListBuild;
        int i;
        int i2;
        if (!this.A09) {
            FbUserSession fbUserSession = this.A05;
            int iMin = Math.min(this.A00, this.A08.size());
            if (iMin == 0) {
                immutableListBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i3 = 0; i3 < iMin; i3++) {
                    InterfaceC44307KuS interfaceC44307KuS = this.A06;
                    Context context = this.A04;
                    Object obj = this.A08.get(i3);
                    int i4 = this.A01;
                    if (i3 == 0) {
                        i = 0;
                        i2 = 0;
                    } else {
                        i = this.A03;
                        i2 = this.A02;
                    }
                    Drawable drawableBJZ = interfaceC44307KuS.BJZ(context, fbUserSession, obj, i4, i, i2);
                    drawableBJZ.setCallback(this);
                    builder.add((Object) drawableBJZ);
                }
                immutableListBuild = builder.build();
            }
            this.A07 = immutableListBuild;
            this.A09 = true;
        }
        ImmutableList immutableList = this.A07;
        C24750yX.A0B(immutableList);
        return immutableList;
    }

    public static final void A01(C37119Hiq c37119Hiq) {
        C4GG c4ggA0e = C18N.A0e(c37119Hiq.A07);
        while (c4ggA0e.hasNext()) {
            Object obj = (Drawable) c4ggA0e.next();
            if (obj instanceof InterfaceC44452Kwu) {
                ((InterfaceC44452Kwu) obj).C0D();
            }
        }
    }

    public final void A02(ImmutableList immutableList) {
        if (immutableList.equals(this.A08)) {
            return;
        }
        A01(this);
        this.A08 = immutableList;
        this.A09 = false;
        invalidateSelf();
    }

    @Override // p000X.InterfaceC44452Kwu
    public void Bpd() {
        C4GG c4ggA0e = C18N.A0e(A00());
        while (c4ggA0e.hasNext()) {
            Object obj = (Drawable) c4ggA0e.next();
            if (obj instanceof InterfaceC44452Kwu) {
                ((InterfaceC44452Kwu) obj).Bpd();
            }
        }
    }

    @Override // p000X.InterfaceC44452Kwu
    public void C0D() {
        A01(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AbstractC36437HSs.A1C(canvas);
        AbstractC36438HSt.A14(canvas, AbstractC36436HSr.A0J(this));
        int i = this.A01 + this.A03;
        ImmutableList immutableListA00 = A00();
        canvas.translate(ECF.A06(immutableListA00) * i, 0.0f);
        int iA05 = AnonymousClass001.A05(immutableListA00);
        if (iA05 >= 0) {
            while (true) {
                int i2 = iA05 - 1;
                ((Drawable) immutableListA00.get(iA05)).draw(canvas);
                canvas.translate(-i, 0.0f);
                if (i2 < 0) {
                    break;
                } else {
                    iA05 = i2;
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = (Drawable) AbstractC12100Xa.A0V(A00());
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = (Drawable) AbstractC12100Xa.A0V(A00());
        if (drawable == null) {
            return 0;
        }
        int size = A00().size();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.A03;
        return (size * (intrinsicWidth + i)) - i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        AbstractC36440HSv.A0s(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        throw AnonymousClass001.A0q("Setting an alpha is not implemented.");
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw AnonymousClass001.A0q("Setting a color filter is not implemented.");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        AbstractC36440HSv.A0r(this, runnable);
    }
}
