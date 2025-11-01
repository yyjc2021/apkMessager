package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.5Ap */
/* loaded from: classes4.dex */
public final class C109205Ap extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC162277iT A01;

    public C109205Ap() {
        super("Accessory");
    }

    @NeverInline
    public static C109215Aq A05(C41681s6 c41681s6) {
        return new C109215Aq(c41681s6, new C109205Ap());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableMap immutableMapBuild;
        FbUserSession fbUserSession = this.A00;
        InterfaceC162277iT interfaceC162277iT = this.A01;
        C109235As c109235As = (C109235As) C272118f.A01(49626);
        if (interfaceC162277iT == null) {
            return null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        synchronized (c109235As) {
            immutableMapBuild = c109235As.A00;
            if (immutableMapBuild == null) {
                Set<InterfaceC163587kh> setA0A = AbstractC272018e.A0A(320);
                C109235As.A00(setA0A);
                Set<InterfaceC163587kh> setA02 = C272118f.A02(343);
                C109235As.A00(setA0A);
                C109235As.A00(setA02);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                for (InterfaceC163587kh interfaceC163587kh : setA0A) {
                    builderA0O.put(interfaceC163587kh.BH9(), interfaceC163587kh);
                }
                for (InterfaceC163587kh interfaceC163587kh2 : setA02) {
                    builderA0O.put(interfaceC163587kh2.BH9(), interfaceC163587kh2);
                }
                immutableMapBuild = builderA0O.build();
                c109235As.A00 = immutableMapBuild;
            }
        }
        Class<?> cls = interfaceC162277iT.getClass();
        InterfaceC163587kh interfaceC163587kh3 = (InterfaceC163587kh) immutableMapBuild.get(cls);
        if (interfaceC163587kh3 == null) {
            throw C18O.A0T("Can't find an AccessoryLayoutCreator for %s. It must be provided via multibind.", new Object[]{cls});
        }
        anonymousClass273A01.A2P(interfaceC163587kh3.AKi(fbUserSession, c41681s6, interfaceC162277iT));
        anonymousClass273A01.A2A("accessory");
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
