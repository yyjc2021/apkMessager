package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dx6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29713Dx6 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1531$t;
    public final int A00;
    public final int A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29713Dx6(Object obj, int i, int i2, int i3) {
        super(1);
        this.f1531$t = i3;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2JG c2jg;
        int i;
        int i2;
        if (this.f1531$t == 0) {
            Map mapA0y = AbstractC22355AkG.A0y(obj);
            mapA0y.put("event", "RaisedButNotAtDesiredLevel");
            mapA0y.put("originalThreadPriority", String.valueOf(this.A00));
            mapA0y.put("targetThreadPriority", String.valueOf(this.A01));
            mapA0y.put("threadPriority", String.valueOf(((C0CN) this.A02).element));
            return C0Es.A00;
        }
        int iA01 = AbstractC22359AkK.A01((C112665Pu) obj);
        if (iA01 != 0) {
            if (iA01 == 1) {
                c2jg = (C2JG) this.A02;
                i = this.A01;
                i2 = 3;
            }
            return false;
        }
        c2jg = (C2JG) this.A02;
        i = this.A00;
        i2 = 2;
        c2jg.A05(new C22397Akx(i, i2));
        return false;
    }
}
