package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Oo */
/* loaded from: classes5.dex */
public final class C196699Oo extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A01;

    public C196699Oo() {
        super("CoPresenceHeadsCollectionComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        UserKey userKey;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0H(fbUserSession, 1, immutableList);
        if (immutableList.isEmpty() || (userKey = (UserKey) immutableList.get(0)) == null) {
            return null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        AbstractC165617oR.A1B(anonymousClass273A01, EnumC45451zD.A03);
        AbstractC93744aC.A1D(anonymousClass273A01, EnumC45451zD.A05);
        C9PQ c9pq = new C9PQ();
        C9J2 c9j2 = new C9J2(c9pq, c41681s6, 0, 0);
        c9j2.A03 = new String[]{"fbUserSession", "userKey", "visibilityListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9j2.A02 = bitSetA1D;
        c9j2.A01 = c9pq;
        c9j2.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pq.A00 = fbUserSession;
        bitSetA1D.set(0);
        c9pq.A01 = userKey;
        bitSetA1D.set(1);
        c9j2.A0p(28.0f);
        c9j2.A0a(28.0f);
        c9j2.A1T(C2OD.A01());
        anonymousClass273A01.A2O(c9j2);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
