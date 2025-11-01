package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

@Deprecated
/* renamed from: X.BuV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25307BuV extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C109415Bk A01;

    public C25307BuV() {
        super("M3MigFlatButtonAccessoryLayout");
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
        C109415Bk c109415Bk = ((C25307BuV) c4aq).A01;
        C24750yX.A0J(c109415Bk, view);
        c109415Bk.A00.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C109415Bk c109415Bk = this.A01;
        FbUserSession fbUserSession = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c109415Bk);
        C24750yX.A0G(fbUserSession, 2);
        BYB bybA05 = C25383Bvj.A05(c41681s6);
        C25383Bvj c25383Bvj = bybA05.A01;
        c25383Bvj.A00 = fbUserSession;
        BitSet bitSet = bybA05.A02;
        bitSet.set(0);
        c25383Bvj.A01 = c109415Bk.A01;
        bitSet.set(zA0Q ? 1 : 0);
        boolean z = c109415Bk.A02;
        c25383Bvj.A02 = z;
        bybA05.A1a(z ? c41681s6.A0B(C25307BuV.class, "M3MigFlatButtonAccessoryLayout") : null);
        AbstractC88894Cm.A05(bybA05.A02, bybA05.A03, 2);
        bybA05.A0D();
        C25383Bvj c25383Bvj2 = bybA05.A01;
        C24750yX.A0C(c25383Bvj2);
        return c25383Bvj2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
