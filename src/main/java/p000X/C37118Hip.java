package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import kotlin.Deprecated;

/* renamed from: X.Hip */
/* loaded from: classes8.dex */
public final class C37118Hip extends Drawable implements Drawable.Callback, InterfaceC44452Kwu {
    public int A00;
    public int A01;
    public int A02;
    public Context A03;
    public FbUserSession A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public boolean A07;
    public boolean A08;

    private final ImmutableList A00() {
        ImmutableList immutableListBuild;
        if (!this.A07) {
            int iMin = Math.min(this.A00, this.A06.size());
            if (iMin == 0) {
                immutableListBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i = 0; i < iMin; i++) {
                    Context context = this.A03;
                    C37133Hj4 c37133Hj4 = (C37133Hj4) C273318u.A05(context, 114827);
                    int i2 = this.A02;
                    UserKey userKey = (UserKey) AbstractC93744aC.A0g(this.A06, i);
                    boolean z = this.A08;
                    C18O.A1L(context, 1, userKey);
                    c37133Hj4.A01 = context;
                    c37133Hj4.A00 = i2;
                    c37133Hj4.A04 = userKey;
                    c37133Hj4.A06 = z;
                    C53472Zx c53472Zx = c37133Hj4.A05;
                    c53472Zx.A09(context, null, null, C53612aB.A0C, null, 0.0f, i2, C53472Zx.A0U, true, false);
                    c53472Zx.A0B(C53512a1.A02(userKey));
                    c53472Zx.A0D = new KH7(c37133Hj4, 2);
                    Paint paintA0U = AbstractC36435HSq.A0U();
                    c37133Hj4.A02 = paintA0U;
                    AbstractC36435HSq.A1Q(paintA0U);
                    c37133Hj4.A02.setAntiAlias(true);
                    Paint paint = c37133Hj4.A02;
                    Context context2 = c37133Hj4.A01;
                    if (context2 != null) {
                        AbstractC36436HSr.A0w(context2, paint, C01872._name_removed__res_0x7f18003f);
                        Paint paint2 = c37133Hj4.A02;
                        if (c37133Hj4.A01 != null) {
                            paint2.setStrokeWidth(AbstractC36438HSt.A09(r0));
                            c37133Hj4.setCallback(this);
                            builder.add((Object) c37133Hj4);
                        }
                    }
                    C24750yX.A0O("context");
                    throw C0RU.createAndThrow();
                }
                immutableListBuild = builder.build();
            }
            this.A05 = immutableListBuild;
            this.A07 = true;
        }
        ImmutableList immutableList = this.A05;
        C24750yX.A0B(immutableList);
        return immutableList;
    }

    public final void A01(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        if (immutableList.equals(this.A06)) {
            return;
        }
        C4GG c4ggA0e = C18N.A0e(this.A05);
        while (c4ggA0e.hasNext()) {
            ((C37133Hj4) c4ggA0e.next()).C0D();
        }
        this.A06 = immutableList;
        this.A07 = false;
        invalidateSelf();
    }

    @Override // p000X.InterfaceC44452Kwu
    public void Bpd() {
        C4GG c4ggA0e = C18N.A0e(A00());
        while (c4ggA0e.hasNext()) {
            ((C37133Hj4) c4ggA0e.next()).Bpd();
        }
    }

    @Override // p000X.InterfaceC44452Kwu
    public void C0D() {
        C4GG c4ggA0e = C18N.A0e(this.A05);
        while (c4ggA0e.hasNext()) {
            ((C37133Hj4) c4ggA0e.next()).C0D();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AbstractC36437HSs.A1C(canvas);
        AbstractC36438HSt.A14(canvas, AbstractC36436HSr.A0J(this));
        int i = this.A02 + this.A01;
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
        int i = this.A01;
        return (size * (intrinsicWidth + i)) - i;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Drawable::getOpacity() is deprecated")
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
