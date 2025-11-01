package p000X;

import com.facebook.messaging.common.bitmaps.BitmapExtKt;

/* loaded from: classes11.dex */
public final class U0O extends C0M7 {

    /* renamed from: $t */
    public final int f3462$t;
    public int A00;
    public int A01;
    public int A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0O(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f3462$t = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f3462$t;
        this.A08 = obj;
        this.A02 |= Integer.MIN_VALUE;
        return i != 0 ? BitmapExtKt.A01(null, null, this) : BitmapExtKt.A00(null, null, this);
    }
}
