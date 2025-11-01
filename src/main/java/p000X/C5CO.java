package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5CO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5CO extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7D A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C79793nF A02;

    public C5CO() {
        super("Tile");
    }

    public static C5CP A05(C41681s6 c41681s6) {
        return new C5CP(c41681s6, new C5CO());
    }

    public static final void A06(Set set) {
        C0SN c0snA0A = AbstractC93744aC.A0A();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC163617kk interfaceC163617kk = (InterfaceC163617kk) it.next();
            Class clsBH9 = interfaceC163617kk.BH9();
            if (c0snA0A.contains(clsBH9)) {
                throw AnonymousClass001.A0L(AbstractC93744aC.A0v("%s specifies a duplicate item type %s", Arrays.copyOf(new Object[]{interfaceC163617kk, clsBH9}, 2)));
            }
            c0snA0A.add(clsBH9);
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableMap immutableMapA0R;
        FbUserSession fbUserSession = this.A00;
        E7D e7d = this.A01;
        C79793nF c79793nF = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c79793nF, 3);
        if (e7d == null) {
            return null;
        }
        C2GO c2goA00 = C2GL.A00(c41681s6);
        C5CU c5cu = (C5CU) C272118f.A01(68662);
        synchronized (c5cu) {
            immutableMapA0R = c5cu.A00;
            if (immutableMapA0R == null) {
                Set<InterfaceC163617kk> setA0A = AbstractC272018e.A0A(316);
                C24750yX.A0C(setA0A);
                A06(setA0A);
                Set<InterfaceC163617kk> setA02 = C272118f.A02(325);
                C24750yX.A0C(setA02);
                A06(setA02);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                for (InterfaceC163617kk interfaceC163617kk : setA0A) {
                    builderA0O.put(interfaceC163617kk.BH9(), interfaceC163617kk);
                }
                for (InterfaceC163617kk interfaceC163617kk2 : setA02) {
                    builderA0O.put(interfaceC163617kk2.BH9(), interfaceC163617kk2);
                }
                immutableMapA0R = AbstractC93744aC.A0R(builderA0O);
                c5cu.A00 = immutableMapA0R;
            }
        }
        Class<?> cls = e7d.getClass();
        InterfaceC163617kk interfaceC163617kk3 = (InterfaceC163617kk) immutableMapA0R.get(cls);
        if (interfaceC163617kk3 == null) {
            throw AnonymousClass001.A0L(AbstractC93744aC.A0v("Can't find an TileLayoutCreator for %s. It must be provided via multibind.", Arrays.copyOf(new Object[]{cls}, 1)));
        }
        c2goA00.A2P(interfaceC163617kk3.AKl(fbUserSession, c41681s6, e7d, c79793nF));
        c2goA00.A2A("tile");
        return c2goA00.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
