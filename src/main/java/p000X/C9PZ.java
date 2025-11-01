package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PZ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C9PZ() {
        super("PendingApprovalsIndicator");
    }

    public static C9JX A05(C41681s6 c41681s6) {
        C9PZ c9pz = new C9PZ();
        C9JX c9jx = new C9JX(c9pz, c41681s6, 0, 0);
        c9jx.A03 = new String[]{"colorScheme", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9jx.A02 = bitSetA1D;
        c9jx.A01 = c9pz;
        c9jx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jx;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C9PZ) c4aq).A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(c45761zkA0O.A09(EnumC34131dQ.A3q));
        anonymousClass273A01.A2O(c49312FhA05);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A1s(AnonymousClass277.LEFT, 8.0f);
        c2heA0n.A2h(2132032182);
        c2heA0n.A2Z();
        c2heA0n.A2T();
        anonymousClass273A01.A2O(c2heA0n);
        AbstractC165607oQ.A1N(anonymousClass273A01, c41681s6, C9PZ.class, "PendingApprovalsIndicator");
        anonymousClass273A01.A0I();
        anonymousClass273A01.A0z(AbstractC165607oQ.A00());
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00};
    }
}
