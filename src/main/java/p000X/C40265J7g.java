package p000X;

import android.content.Context;
import android.view.Display;
import java.util.Set;

/* renamed from: X.J7g */
/* loaded from: classes8.dex */
public final class C40265J7g {
    public Context A00;
    public Display A01;
    public C273418w A02;
    public EnumC39923Ix6 A03;
    public EnumC39923Ix6 A04;
    public C37223Hkf A05;
    public Jv1 A06;
    public Set A07;
    public boolean A08;

    public final void A00() {
        if (this.A08) {
            return;
        }
        this.A08 = true;
        this.A04 = AbstractC41092Jc1.A01(this.A01.getRotation());
        this.A05.enable();
        this.A00.registerComponentCallbacks(this.A06);
    }
}
