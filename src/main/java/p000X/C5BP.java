package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BP extends AbstractC156937Xd implements InterfaceC165347no {
    public View.OnClickListener A00;
    public MigColorScheme A01;
    public String A02;
    public boolean A03;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162277iT, 0), C5BP.class)) {
            return false;
        }
        C5BP c5bp = (C5BP) interfaceC162277iT;
        return this.A03 == c5bp.A03 && C24750yX.areEqual(this.A01, c5bp.A01);
    }
}
