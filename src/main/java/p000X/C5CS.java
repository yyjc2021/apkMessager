package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.5CS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5CS extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC162297iV A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5CH A02;

    public C5CS() {
        super("Snippet");
    }

    public static C5CT A05(C41681s6 c41681s6) {
        return new C5CT(c41681s6, new C5CS());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableMap immutableMapBuild;
        FbUserSession fbUserSession = this.A00;
        InterfaceC162297iV interfaceC162297iV = this.A01;
        C5CH c5ch = this.A02;
        C5DV c5dv = (C5DV) C272118f.A01(49633);
        if (interfaceC162297iV == null) {
            return null;
        }
        C2GO c2goA00 = C2GL.A00(c41681s6);
        synchronized (c5dv) {
            immutableMapBuild = c5dv.A00;
            if (immutableMapBuild == null) {
                Set<InterfaceC163607kj> setA0A = AbstractC272018e.A0A(323);
                C5DV.A00(setA0A);
                Set<InterfaceC163607kj> setA02 = C272118f.A02(336);
                C5DV.A00(setA0A);
                C5DV.A00(setA02);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                for (InterfaceC163607kj interfaceC163607kj : setA0A) {
                    builderA0O.put(interfaceC163607kj.BH9(), interfaceC163607kj);
                }
                for (InterfaceC163607kj interfaceC163607kj2 : setA02) {
                    builderA0O.put(interfaceC163607kj2.BH9(), interfaceC163607kj2);
                }
                immutableMapBuild = builderA0O.build();
                c5dv.A00 = immutableMapBuild;
            }
        }
        Class<?> cls = interfaceC162297iV.getClass();
        InterfaceC163607kj interfaceC163607kj3 = (InterfaceC163607kj) immutableMapBuild.get(cls);
        if (interfaceC163607kj3 == null) {
            throw C18O.A0T("Can't find an SnippetLayoutCreator for %s. It must be provided via multibind.", new Object[]{cls});
        }
        c2goA00.A2P(interfaceC163607kj3.AKk(fbUserSession, c41681s6, interfaceC162297iV, c5ch));
        c2goA00.A2A("snippet");
        return c2goA00.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
