package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.58f */
/* loaded from: classes4.dex */
public final class C1085858f implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        AnonymousClass575 anonymousClass575 = (AnonymousClass575) interfaceC163557ke;
        C110085Dz c110085Dz = (C110085Dz) C272118f.A01(49635);
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(anonymousClass575.A00);
        C58G c58gA2N = c58hA05.A2N();
        InterfaceC162267iS interfaceC162267iS = anonymousClass575.A01;
        ImmutableMap immutableMapBuild = c110085Dz.A00;
        if (immutableMapBuild == null) {
            Set<InterfaceC163567kf> setA02 = C272118f.A02(321);
            Set<InterfaceC163567kf> setA0A = AbstractC272018e.A0A(327);
            C110085Dz.A00(setA02);
            C110085Dz.A00(setA0A);
            ImmutableMap.Builder builderA0O = C18O.A0O();
            for (InterfaceC163567kf interfaceC163567kf : setA02) {
                builderA0O.put(interfaceC163567kf.BH9(), interfaceC163567kf);
            }
            for (InterfaceC163567kf interfaceC163567kf2 : setA0A) {
                builderA0O.put(interfaceC163567kf2.BH9(), interfaceC163567kf2);
            }
            immutableMapBuild = builderA0O.build();
            c110085Dz.A00 = immutableMapBuild;
        }
        Class<?> cls = interfaceC162267iS.getClass();
        InterfaceC163567kf interfaceC163567kf3 = (InterfaceC163567kf) immutableMapBuild.get(cls);
        if (interfaceC163567kf3 != null) {
            return interfaceC163567kf3.AJj(fbUserSession, c58gA2N, c41681s6, interfaceC162267iS);
        }
        throw C18O.A0T("Can't find a ListItemDecorationLayoutCreator for %s. It must be provided via multibind.", new Object[]{cls});
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass575.class;
    }
}
