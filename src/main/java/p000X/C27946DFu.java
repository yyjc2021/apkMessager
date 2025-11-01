package p000X;

import android.view.View;

/* renamed from: X.DFu */
/* loaded from: classes6.dex */
public final class C27946DFu implements InterfaceC11400Ue {
    public final /* synthetic */ C28172DOw A00;

    public C27946DFu(C28172DOw c28172DOw) {
        this.A00 = c28172DOw;
    }

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0G(c0a1, 1);
        C28172DOw c28172DOw = this.A00;
        C08290Eo c08290Eo = c0a1.A00;
        int i = c08290Eo.A0C(8).A00 - c08290Eo.A0C(2).A00;
        if (i < 0) {
            i = 0;
        }
        if (!c28172DOw.A07) {
            c28172DOw.A00 = i;
        }
        return c0a1;
    }
}
