package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.58I */
/* loaded from: classes4.dex */
public final class C58I {
    public ImmutableMap A00;

    public C1GB A00(C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        ImmutableMap immutableMapBuild;
        synchronized (this) {
            immutableMapBuild = this.A00;
            if (immutableMapBuild == null) {
                C28961Hb<InterfaceC163577kg> c28961HbA00 = C28961Hb.A00(AbstractC272018e.A0B(FbInjector.A00(), 315), C272118f.A02(333));
                C0SN c0snA0A = AbstractC93744aC.A0A();
                for (InterfaceC163577kg interfaceC163577kg : c28961HbA00) {
                    Class clsBH9 = interfaceC163577kg.BH9();
                    if (c0snA0A.contains(clsBH9)) {
                        throw C18O.A0T("%s specifies a duplicate item type %s", new Object[]{interfaceC163577kg, clsBH9});
                    }
                    c0snA0A.add(clsBH9);
                }
                ImmutableMap.Builder builderA0O = C18O.A0O();
                for (InterfaceC163577kg interfaceC163577kg2 : c28961HbA00) {
                    builderA0O.put(interfaceC163577kg2.BH9(), interfaceC163577kg2);
                }
                immutableMapBuild = builderA0O.build();
                this.A00 = immutableMapBuild;
            }
        }
        Class<?> cls = interfaceC163557ke.getClass();
        InterfaceC163577kg interfaceC163577kg3 = (InterfaceC163577kg) immutableMapBuild.get(cls);
        if (interfaceC163577kg3 == null) {
            throw C18O.A0T("Can't find a ListItemLayoutCreator for %s. It must be provided via multibind.", new Object[]{cls});
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(c41681s6.A0C, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return interfaceC163577kg3.AJh(C1BN.A06(interfaceC90234Iy), c41681s6, interfaceC163557ke);
    }
}
