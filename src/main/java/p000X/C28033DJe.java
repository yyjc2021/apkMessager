package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.DJe */
/* loaded from: classes6.dex */
public final class C28033DJe implements C46L {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ JU9 A02;
    public final /* synthetic */ C27557CxW A03;

    public C28033DJe(JU9 ju9, C27557CxW c27557CxW, int i, int i2) {
        this.A03 = c27557CxW;
        this.A02 = ju9;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.C46L
    public boolean Cj3(int i) {
        Function2 function2;
        Function2 function22;
        C27557CxW c27557CxW = this.A03;
        JU9 ju9 = this.A02;
        int i2 = this.A01;
        int i3 = this.A00;
        if (c27557CxW.A03 == null || (function2 = c27557CxW.A04) == null || (function22 = c27557CxW.A05) == null) {
            return false;
        }
        if (i < i2 || i > i3) {
            function2 = function22;
        }
        function2.invoke(ju9, ju9.A05.get(i));
        return true;
    }
}
