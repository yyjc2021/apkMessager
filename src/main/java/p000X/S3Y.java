package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S3Y extends View {
    public C56321S0p A00;
    public TC8 A01;
    public boolean A02;

    public S3Y(Context context) {
        super(context);
        C56321S0p c56321S0p = (C56321S0p) AbstractC272018e.A07(getContext(), 163906);
        this.A00 = c56321S0p;
        Preconditions.checkNotNull(c56321S0p);
        setBackgroundDrawable(c56321S0p);
        this.A02 = true;
        setTag(R.id._name_removed__res_0x7f0b08ba, true);
    }

    @NeverInline
    public void A00() {
        AbstractC36439HSu.A1A(this);
        C56321S0p c56321S0p = this.A00;
        Preconditions.checkNotNull(c56321S0p);
        c56321S0p.A07.Cok(c56321S0p.A08);
        c56321S0p.A0D = false;
        c56321S0p.A0C.clear();
        c56321S0p.A0B.clear();
        c56321S0p.A0A.clear();
        c56321S0p.invalidateSelf();
    }

    public void A01(int i, float f) {
        AbstractC36439HSu.A1A(this);
        C56321S0p c56321S0p = this.A00;
        Preconditions.checkNotNull(c56321S0p);
        C59123Tib c59123Tib = new C59123Tib();
        c59123Tib.A01 = i;
        c59123Tib.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C56321S0p.A01(c59123Tib, c56321S0p);
    }

    public void A02(C59124Tic c59124Tic) {
        C56321S0p c56321S0p = this.A00;
        Preconditions.checkNotNull(c56321S0p);
        C56321S0p.A01(c59124Tic, c56321S0p);
    }

    public void A03(boolean z) {
        C56321S0p c56321S0p = this.A00;
        Preconditions.checkNotNull(c56321S0p);
        if (!z) {
            c56321S0p.A03 = null;
        } else if (c56321S0p.A03 == null) {
            GestureDetector gestureDetector = new GestureDetector((Context) AbstractC272018e.A09(c56321S0p.A04, 66026), new S3M(c56321S0p));
            c56321S0p.A03 = gestureDetector;
            gestureDetector.setIsLongpressEnabled(false);
        }
        c56321S0p.A0E = z;
        this.A02 = z;
    }

    public boolean A04() {
        C56321S0p c56321S0p = this.A00;
        Preconditions.checkNotNull(c56321S0p);
        return (c56321S0p.A0B.isEmpty() && c56321S0p.A0C.isEmpty()) ? false : true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int actionMasked;
        int iA05 = C0DX.A05(623705698);
        boolean z = false;
        if (this.A02) {
            C56321S0p c56321S0p = this.A00;
            Preconditions.checkNotNull(c56321S0p);
            if (c56321S0p.A0E) {
                boolean zOnTouchEvent = c56321S0p.A03.onTouchEvent(motionEvent);
                if (c56321S0p.A05 == null || !((actionMasked = motionEvent.getActionMasked()) == 1 || actionMasked == 3)) {
                    if (zOnTouchEvent || super.onTouchEvent(motionEvent)) {
                    }
                    i = 446278369;
                } else {
                    c56321S0p.A05 = null;
                }
                z = true;
                i = 446278369;
            } else {
                z = true;
                i = 446278369;
            }
        } else {
            i = -2109809743;
        }
        C0DX.A0B(i, iA05);
        return z;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(-1667276125);
        super.onWindowVisibilityChanged(i);
        if (i == 8 && A04() && this.A01 != null) {
            A00();
            TC8 tc8 = this.A01;
            S3Y s3y = tc8.A00;
            s3y.A03(tc8.A01);
            s3y.A01 = null;
            C56321S0p c56321S0p = s3y.A00;
            Preconditions.checkNotNull(c56321S0p);
            c56321S0p.A09 = null;
        }
        C0DX.A0C(548040423, iA06);
    }
}
