package p000X;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DOw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28172DOw implements InterfaceC30082E7t {
    public int A00;
    public C22948AuL A01;
    public C26954CmI A02;
    public WeakReference A03;
    public Function1 A04;
    public Function1 A05;
    public Function2 A06;
    public boolean A07;

    public boolean A00() {
        C0A1 c0a1A00;
        View view = (View) this.A03.get();
        if (view == null || (c0a1A00 = AbstractC09630Lu.A00(view)) == null) {
            return false;
        }
        return c0a1A00.A00.A0J(8);
    }

    @Override // p000X.InterfaceC30082E7t
    public void destroy() {
        View view = (View) this.A03.get();
        if (view != null) {
            C0VV.A01(view, null);
            C0B9.A00(view, null);
            C22948AuL c22948AuL = this.A01;
            if (c22948AuL != null) {
                C26954CmI c26954CmI = this.A02;
                C24750yX.A0G(c26954CmI, 0);
                c22948AuL.A00.remove(c26954CmI);
            }
        }
    }
}
