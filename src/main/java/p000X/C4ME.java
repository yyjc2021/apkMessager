package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4ME, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4ME extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f345$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4ME(int i, Object obj, Object obj2) {
        super(0);
        this.f345$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        C76933hh c76933hh;
        switch (this.f345$t) {
            case 0:
                c76933hh = ((C91274Nw) ((C2JG) this.A01).A00()).A00;
                break;
            case 1:
                c76933hh = ((C76943hi) ((C2JG) this.A01).A00()).A00;
                break;
            case 2:
                return new GestureDetector((Context) this.A00, (C1932199q) C273418w.A0D(((ViewOnTouchListenerC866441m) this.A01).A00));
            case 3:
                Drawable drawableA07 = ((C45761zk) this.A00).A07(EnumC34141dR.A1k, C2JK.SIZE_32);
                drawableA07.setBounds(0, 0, (int) (drawableA07.getIntrinsicWidth() * 0.75f), (int) (drawableA07.getIntrinsicHeight() * 0.75f));
                return drawableA07;
            default:
                C189608wU c189608wU = (C189608wU) this.A00;
                c189608wU.A06 = false;
                ((C80113nm) this.A01).A00.invoke(new C185168nL(c189608wU));
                return C0Es.A00;
        }
        C0RO c0ro = (C0RO) this.A00;
        C24750yX.A0G(c0ro, 0);
        c76933hh.A00 = c0ro;
        return null;
    }
}
