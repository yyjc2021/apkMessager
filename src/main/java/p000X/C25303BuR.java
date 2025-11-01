package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BuR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25303BuR extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass576 A01;

    public C25303BuR() {
        super("MigIconButtonAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        View view = ((C4b5) obj).A00;
        AnonymousClass576 anonymousClass576 = ((C25303BuR) c4aq).A01;
        C24750yX.A0J(anonymousClass576, view);
        anonymousClass576.A05.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        AnonymousClass576 anonymousClass576 = this.A01;
        AbstractC93764aE.A13(c41681s6, fbUserSession, anonymousClass576);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s6);
        c79063luA0f.A2S(anonymousClass576.A01);
        c79063luA0f.A2T(anonymousClass576.A02);
        boolean z = anonymousClass576.A09;
        c79063luA0f.A2M(z);
        c79063luA0f.A2Y(anonymousClass576.A06);
        c79063luA0f.A2V(anonymousClass576.A03);
        c79063luA0f.A2L(anonymousClass576.A08);
        c79063luA0f.A1a(z ? c41681s6.A0B(C25303BuR.class, "MigIconButtonAccessoryLayout") : null);
        c79063luA0f.A2X(anonymousClass576.A04);
        c79063luA0f.A1B(anonymousClass576.A00);
        return c79063luA0f.A2O();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
