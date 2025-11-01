package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S3W extends View {
    public float A00;
    public long A01;
    public C41617JkX A02;
    public Runnable A03;
    public List A04;
    public Function1 A05;

    public static final void A00(S3W s3w) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = s3w.A01;
        if (j == 0) {
            j = jUptimeMillis - 16;
            s3w.A01 = j;
        }
        float f = (jUptimeMillis - j) / 1000.0f;
        s3w.A01 = jUptimeMillis;
        float fA04 = AbstractC36435HSq.A04(s3w) * 0.5f;
        List list = s3w.A04;
        int iA05 = AnonymousClass001.A05(list);
        if (iA05 >= 0) {
            while (true) {
                int i = iA05 - 1;
                C57191SiN c57191SiN = (C57191SiN) list.get(iA05);
                TG4 tg4 = c57191SiN.A03;
                TFF tff = c57191SiN.A04;
                c57191SiN.A00 += f;
                tg4.A07 = (-15.0f) * tff.A02;
                C24750yX.A0C(s3w.getResources());
                C24750yX.A0C(c57191SiN.A02.getBounds());
                float fCenterX = (((fA04 - (r8.centerX() + tff.A05)) * 0.35f) + (C0CS.A03(r3, tff.A02) * 20.0f)) - tg4.A08;
                tg4.A00 = fCenterX;
                if (c57191SiN.A05 == C0RG.A01) {
                    fCenterX *= -0.1f;
                    tg4.A00 = fCenterX;
                }
                tg4.A00 = fCenterX * (c57191SiN.A00 + 1.0f);
                tg4.A00(f);
                tg4.A01(tff, f);
                if (c57191SiN.A06) {
                    float fCos = (((float) Math.cos((c57191SiN.A00 * 1.5f) + c57191SiN.A01)) * 0.45f) + 0.75f;
                    tff.A03 = fCos;
                    tff.A04 = fCos;
                }
                if (r8.top + tff.A06 + (tff.A04 * r8.height()) < 0.0f) {
                    list.remove(iA05);
                }
                if (i < 0) {
                    break;
                } else {
                    iA05 = i;
                }
            }
        }
        s3w.invalidate();
        if (!list.isEmpty()) {
            s3w.postOnAnimation(s3w.A03);
            return;
        }
        s3w.A01 = 0L;
        Function1 function1 = s3w.A05;
        if (function1 != null) {
            function1.invoke(s3w);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        for (C57191SiN c57191SiN : this.A04) {
            int iSave = canvas.save();
            try {
                c57191SiN.A04.A00(canvas);
                c57191SiN.A02.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A02);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(353451267);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A02;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(1893156031, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        List list = this.A04;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(((C57191SiN) it.next()).A02, drawable)) {
                    break;
                }
            }
            if (!super.verifyDrawable(drawable)) {
                break;
            }
            return false;
        }
        if (!super.verifyDrawable(drawable)) {
        }
        return true;
    }
}
