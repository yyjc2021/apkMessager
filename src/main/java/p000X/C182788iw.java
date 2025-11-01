package p000X;

import android.content.Context;
import android.provider.Settings;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8iw */
/* loaded from: classes5.dex */
public final class C182788iw implements InterfaceC17960lN {
    public long A00;
    public long A01;
    public Context A02;
    public C0Js A03;
    public Integer A04;
    public C1068650b A05;
    public final InterfaceC17960lN A06;
    public final C49Y A07;
    public final FbSharedPreferences A08;

    public C182788iw() {
        Context contextA00 = FbInjector.A00();
        this.A02 = contextA00;
        this.A07 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A04 = C0RG.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C1068650b c1068650b = (C1068650b) AbstractC272018e.A07(FbInjector.A00(), 49239);
        this.A08 = fbSharedPreferences;
        this.A06 = interfaceC17960lN;
        this.A03 = c0Js;
        this.A05 = c1068650b;
        this.A00 = interfaceC17960lN.now() - c0Js.now();
        if (Settings.Global.getInt(this.A05.A02, "auto_time", 0) != 0) {
            A00(0L);
            this.A04 = C0RG.A01;
        } else {
            C28051Cd c28051Cd = C95W.A00;
            if (fbSharedPreferences.BRj(c28051Cd)) {
                A00(fbSharedPreferences.AxM(c28051Cd, 0L));
            }
        }
    }

    public void A00(long j) {
        if (this.A01 != j) {
            this.A01 = j;
            this.A04 = Math.abs(j) > 60000 ? C0RG.A0C : C0RG.A01;
            C48c c48cEdit = this.A08.edit();
            c48cEdit.CkB(C95W.A00, j);
            c48cEdit.commit();
            this.A07.Cus("com.facebook.orca.SKEW_CHANGED");
        }
    }

    @Override // p000X.InterfaceC17960lN
    @NeverInline
    public long now() {
        long jNow = this.A06.now();
        return this.A04.intValue() == 2 ? jNow - this.A01 : jNow;
    }
}
