package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.Aqv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22746Aqv {
    public final C49632Go A00;
    public final InterfaceC89304El A01;
    public final boolean A02;
    public final C22741Aqp A03;

    public C22746Aqv(C22741Aqp c22741Aqp, C49632Go c49632Go, InterfaceC89304El interfaceC89304El, boolean z) {
        this.A01 = interfaceC89304El;
        this.A00 = c49632Go;
        this.A03 = c22741Aqp;
        this.A02 = z;
    }

    public static int A00(float f, float f2) {
        int iRound;
        int i;
        if (f == f2) {
            iRound = Math.round(f);
            i = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        } else {
            if (Float.isNaN(f2)) {
                return View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            iRound = Math.round(f2);
            i = Integer.MIN_VALUE;
        }
        return View.MeasureSpec.makeMeasureSpec(iRound, i);
    }
}
