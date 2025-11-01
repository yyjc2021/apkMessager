package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.5CQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5CQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC162287iU A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5CG A02;

    public C5CQ() {
        super("Name");
    }

    public static C5CR A05(C41681s6 c41681s6) {
        return new C5CR(c41681s6, new C5CQ());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableMap immutableMapBuild;
        FbUserSession fbUserSession = this.A00;
        InterfaceC162287iU interfaceC162287iU = this.A01;
        C5CG c5cg = this.A02;
        C5DD c5dd = (C5DD) C272118f.A01(49631);
        if (interfaceC162287iU == null) {
            return null;
        }
        C2GO c2goA00 = C2GL.A00(c41681s6);
        synchronized (c5dd) {
            immutableMapBuild = c5dd.A00;
            if (immutableMapBuild == null) {
                Set<InterfaceC163597ki> setA02 = C272118f.A02(322);
                C5DD.A00(setA02);
                Set<InterfaceC163597ki> setA0A = AbstractC272018e.A0A(337);
                C5DD.A00(setA0A);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                for (InterfaceC163597ki interfaceC163597ki : setA02) {
                    builderA0O.put(interfaceC163597ki.BH9(), interfaceC163597ki);
                }
                for (InterfaceC163597ki interfaceC163597ki2 : setA0A) {
                    builderA0O.put(interfaceC163597ki2.BH9(), interfaceC163597ki2);
                }
                immutableMapBuild = builderA0O.build();
                c5dd.A00 = immutableMapBuild;
            }
        }
        Class<?> cls = interfaceC162287iU.getClass();
        InterfaceC163597ki interfaceC163597ki3 = (InterfaceC163597ki) immutableMapBuild.get(cls);
        if (interfaceC163597ki3 == null) {
            throw C18O.A0T("Can't find an NameLayoutCreator for %s. It must be provided via multibind.", new Object[]{cls});
        }
        c2goA00.A2P(interfaceC163597ki3.AKj(fbUserSession, c41681s6, interfaceC162287iU, c5cg));
        c2goA00.A2A("name");
        return c2goA00.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
