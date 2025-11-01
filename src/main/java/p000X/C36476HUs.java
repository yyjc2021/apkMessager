package p000X;

import android.content.Context;
import android.view.MotionEvent;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HUs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36476HUs extends C22545AnP {
    public final C273418w A00;
    public final Context A01;
    public final C149296xU A02;
    public final E94 A03;
    public final Function1 A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36476HUs(Context context, C149296xU c149296xU, E94 e94, Function1 function1) {
        super(e94, function1);
        C24750yX.A0G(c149296xU, 4);
        this.A01 = context;
        this.A03 = e94;
        this.A04 = function1;
        this.A02 = c149296xU;
        this.A00 = C273318u.A00(65780);
    }

    @Override // p000X.C22545AnP, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        C79Y c79y = (C79Y) C273418w.A0D(this.A00);
        String strA00 = C18M.A00(48);
        if (!c79y.A08(strA00)) {
            return super.onSingleTapConfirmed(motionEvent);
        }
        this.A02.A00(new KIE(motionEvent, this), strA00, 2132018936);
        return true;
    }
}
