package p000X;

import android.view.MotionEvent;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HbP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC36676HbP implements View.OnTouchListener {
    public C36702Hbp A00;
    public final L02 A01;
    public final L02 A02;
    public final C118825ig A03;
    public final float A04;

    @NeverInline
    public ViewOnTouchListenerC36676HbP(L02 l02, L02 l022, C118825ig c118825ig) {
        this.A02 = l02;
        this.A03 = c118825ig;
        this.A01 = l022;
        this.A00 = (C36702Hbp) HYL.A06(l02, c118825ig);
        this.A04 = AbstractC36437HSs.A08(c118825ig.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
    
        if (r4.A00 != false) goto L37;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C36702Hbp c36702Hbp;
        L02 l02;
        int i;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                c36702Hbp = this.A00;
                if (c36702Hbp.A00) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f = this.A04;
                    C24750yX.A0G(view, 0);
                    float f2 = -f;
                    if (x < f2 || y < f2 || x >= (view.getRight() - view.getLeft()) + f || y >= AbstractC36435HSq.A0N(view, view.getBottom()) + f) {
                        l02 = this.A02;
                        i = 35;
                    } else {
                        l02 = this.A02;
                        i = 38;
                    }
                }
            } else if (action == 3 || action == 4) {
                c36702Hbp = this.A00;
            }
            InterfaceC44543KyP interfaceC44543KyPAnO = l02.AnO(i);
            if (interfaceC44543KyPAnO != null) {
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A04(this.A01, 0);
                C118825ig c118825ig = this.A03;
                c36443HSz.A04(c118825ig, 1);
                AbstractC36766Hcw.A03(l02, c118825ig, c36443HSz, interfaceC44543KyPAnO);
            }
            c36702Hbp.A00 = false;
        } else {
            L02 l022 = this.A02;
            InterfaceC44543KyP interfaceC44543KyPAnO2 = l022.AnO(36);
            if (interfaceC44543KyPAnO2 == null) {
                return false;
            }
            C36443HSz c36443HSz2 = new C36443HSz();
            c36443HSz2.A04(this.A01, 0);
            Object objA01 = AbstractC36766Hcw.A01(l022, this.A03, C36443HSz.A00(c36443HSz2), interfaceC44543KyPAnO2);
            if ((objA01 instanceof Number) || (objA01 instanceof Boolean)) {
                this.A00.A00 = AbstractC36841HeB.A01(objA01);
            } else {
                AbstractC36971HgL.A02("bk.components.FoaTouchExtension", "Got non-boolean result while evaluating touch down expression");
                c36702Hbp = this.A00;
                c36702Hbp.A00 = false;
            }
        }
        return this.A00.A00;
    }
}
