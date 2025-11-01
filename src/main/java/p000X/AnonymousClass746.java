package p000X;

import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.746 */
/* loaded from: classes4.dex */
public final class AnonymousClass746 implements InterfaceC163097jt {
    public final AnonymousClass747 A00;

    public AnonymousClass746(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list.isEmpty() ? AnonymousClass747.A01 : new AnonymousClass747(list);
    }

    @Override // p000X.InterfaceC163097jt
    public /* bridge */ /* synthetic */ Object AGt(Object obj, Object obj2) {
        C186358pr c186358pr = (C186358pr) obj;
        C186358pr c186358pr2 = (C186358pr) obj2;
        C24750yX.A0G(c186358pr2, 1);
        if (c186358pr == null) {
            return c186358pr2;
        }
        C60X c60xAGt = this.A00.AGt((C60X) c186358pr.A01, (C60X) c186358pr2.A01);
        if (c60xAGt == null) {
            throw AnonymousClass001.A0O();
        }
        MigComposerColorTheme migComposerColorTheme = (MigComposerColorTheme) c186358pr2.A05;
        C130886Ds c130886Ds = (C130886Ds) c186358pr2.A06;
        Capabilities capabilities = (Capabilities) c186358pr2.A04;
        C142566lf c142566lf = (C142566lf) c186358pr2.A00;
        C186398pv c186398pv = (C186398pv) c186358pr2.A03;
        C74F c74f = (C74F) c186358pr2.A02;
        C24750yX.A0G(c142566lf, 4);
        C24750yX.A0G(c186398pv, 5);
        C24750yX.A0G(c74f, 6);
        return new C186358pr(c186398pv, migComposerColorTheme, c142566lf, capabilities, c130886Ds, c74f, c60xAGt);
    }

    public AnonymousClass746() {
        this(C17700kr.A00);
    }
}
