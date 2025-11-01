package p000X;

import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.UpdatableAnimationState;

/* loaded from: classes11.dex */
public final class U0L extends C0M7 {

    /* renamed from: $t */
    public final int f3460$t;
    public float A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0L(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f3460$t = i;
        this.A05 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f3460$t;
        this.A04 = obj;
        this.A01 |= Integer.MIN_VALUE;
        Object obj2 = this.A05;
        return i != 0 ? ((UpdatableAnimationState) obj2).A00(this, null, null) : MouseWheelScrollingLogic.A02(null, (MouseWheelScrollingLogic) obj2, null, this, 0.0f, 0.0f);
    }
}
