package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109545Bx implements InterfaceC165347no {
    public View.OnClickListener A00;
    public MigColorScheme A01;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        if (!(interfaceC162277iT instanceof C109545Bx)) {
            return false;
        }
        C109545Bx c109545Bx = (C109545Bx) interfaceC162277iT;
        return C24750yX.areEqual(this.A01, c109545Bx.A01) && C24750yX.areEqual(this.A00, c109545Bx.A00);
    }
}
