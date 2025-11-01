package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Btk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25283Btk extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    public C25283Btk() {
        super("DefaultAppModuleLoadingComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        int i = 0;
        do {
            BZJ bzjA05 = C25379Bvf.A05(c41681s6);
            bzjA05.A2R(EnumC25909CJh.A04);
            C27773D3j.A00(bzjA05, i);
            bzjA05.A2P(8.0f);
            bzjA05.A0q(50.0f);
            bzjA05.A0b(20.0f);
            bzjA05.A10(3.0f);
            bzjA05.A11(3.8999999f);
            anonymousClass273A00.A2O(bzjA05);
            i++;
        } while (i < 10);
        anonymousClass273A00.A00.A03 = EnumC25949CKv.WRAP;
        anonymousClass273A00.A10(1.5f);
        anonymousClass273A00.A11(1.9499999f);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
