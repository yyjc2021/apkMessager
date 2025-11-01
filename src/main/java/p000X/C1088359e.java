package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.59e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1088359e implements InterfaceC163557ke {
    public View.OnClickListener A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        boolean z;
        MigColorScheme migColorScheme;
        C1088359e c1088359e;
        if (this instanceof C1088559g) {
            C1088559g c1088559g = (C1088559g) this;
            z = false;
            if (!C24750yX.areEqual(interfaceC163557ke != null ? interfaceC163557ke.getClass() : null, C1088559g.class)) {
                return false;
            }
            C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.graph.plugins.indexrail.truncated.IndexRailTruncatedListItem");
            C1088559g c1088559g2 = (C1088559g) interfaceC163557ke;
            if (!AbstractC29281Ij.A0B(c1088559g.A02, c1088559g2.A02) || !AbstractC29281Ij.A0B(c1088559g.A00, c1088559g2.A00) || !AbstractC29281Ij.A0B(c1088559g.A01, c1088559g2.A01)) {
                return false;
            }
            migColorScheme = ((C1088359e) c1088559g).A01;
            c1088359e = c1088559g2;
        } else {
            z = false;
            if (!C24750yX.areEqual(interfaceC163557ke != null ? interfaceC163557ke.getClass() : null, C1088359e.class)) {
                return false;
            }
            C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.graph.plugins.indexrail.utils.IndexRailListItem");
            C1088359e c1088359e2 = (C1088359e) interfaceC163557ke;
            if (!C24750yX.areEqual(this.A02, c1088359e2 instanceof C1088559g ? ((C1088559g) c1088359e2).A00 : c1088359e2.A02)) {
                return false;
            }
            migColorScheme = this.A01;
            c1088359e = c1088359e2;
        }
        if (C24750yX.areEqual(migColorScheme, c1088359e.A01)) {
            return true;
        }
        return z;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return 0L;
    }
}
