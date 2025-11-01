package p000X;

import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HhF */
/* loaded from: classes8.dex */
public final class DialogC37020HhF extends Dialog {
    public final /* synthetic */ JOP A00;
    public final /* synthetic */ HYD A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ Function0 A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC37020HhF(Context context, JOP jop, HYD hyd, InterfaceC44543KyP interfaceC44543KyP, Function0 function0) {
        super(context);
        this.A02 = interfaceC44543KyP;
        this.A01 = hyd;
        this.A03 = function0;
        this.A00 = jop;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Window window;
        View decorView;
        C24750yX.A0G(motionEvent, 0);
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        if (interfaceC44543KyP == null || motionEvent.getAction() != 0 || (window = getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return true;
        }
        if (motionEvent.getX() >= 0.0f && motionEvent.getX() < AbstractC36435HSq.A04(decorView) && motionEvent.getY() >= 0.0f && motionEvent.getY() < AbstractC36435HSq.A05(decorView)) {
            return true;
        }
        AbstractC36766Hcw.A01(this.A01.A02, (C118825ig) this.A03.invoke(), C44871L9k.A01, interfaceC44543KyP);
        this.A00.A00.A0z();
        return true;
    }
}
