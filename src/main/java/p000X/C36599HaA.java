package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.HaA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36599HaA {
    public String A00;
    public final Map A02 = Collections.synchronizedMap(AnonymousClass001.A0w());
    public final Map A01 = Collections.synchronizedMap(AnonymousClass001.A0w());

    public static InterfaceC44590KzA A00(FbUserSession fbUserSession, C36599HaA c36599HaA, C118825ig c118825ig, String str, int i, boolean z) throws JSONException {
        String str2;
        InterfaceC44590KzA interfaceC44590KzA;
        Map map = c36599HaA.A02;
        InterfaceC44590KzA interfaceC44590KzA2 = (InterfaceC44590KzA) map.get(str);
        if (interfaceC44590KzA2 == null && ((str2 = c36599HaA.A00) == null || (interfaceC44590KzA2 = (InterfaceC44590KzA) map.get(AbstractC10760Rg.A0Z(str2, str))) == null)) {
            interfaceC44590KzA2 = null;
            if (i > 32) {
                C36600HaB.A00(c118825ig).BQM(AnonymousClass001.A0T("Max recursive find parent BloksContext reached."), AbstractC42032JuC.A08(c118825ig));
                return null;
            }
            C118825ig c118825ig2 = (C118825ig) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0f9b);
            if (c118825ig2 != null) {
                return A00(fbUserSession, AbstractC42032JuC.A04(c118825ig2), c118825ig2, str, i + 1, z);
            }
            C18960nH.A0O("ModelIDMap", "State scope for key %s not in current model ID map, searching all model ID maps", str);
            C38916IcM c38916IcMA00 = AbstractC42032JuC.A00(c118825ig, "NTState");
            if (c38916IcMA00 != null) {
                Iterator it = c38916IcMA00.A0A().iterator();
                while (it.hasNext()) {
                    C118825ig c118825ig3 = (C118825ig) AbstractC36438HSt.A0t(it);
                    if (c118825ig3 != null && (interfaceC44590KzA = (InterfaceC44590KzA) AbstractC42032JuC.A04(c118825ig3).A02.get(str)) != null) {
                        map.put(str, interfaceC44590KzA);
                        return interfaceC44590KzA;
                    }
                }
                if (z) {
                    AbstractC36436HSr.A1T(c118825ig);
                    AbstractC41934Js0.A01(c118825ig, AnonymousClass001.A0P(String.format("Cannot find state with ID %s. Please see https://fburl.com/nt_state_debug for tips to resolve this bug.", str)));
                    return null;
                }
            }
        }
        return interfaceC44590KzA2;
    }

    public InterfaceC44590KzA A01(C118825ig c118825ig, String str) {
        return A00(AbstractC36939Hfp.A00(c118825ig), this, c118825ig, str, 0, true);
    }

    public void A02(C36599HaA c36599HaA) {
        Map map = this.A02;
        synchronized (map) {
            c36599HaA.A02.putAll(map);
        }
        Map map2 = this.A01;
        synchronized (map2) {
            c36599HaA.A01.putAll(map2);
        }
    }

    public void A03(C118825ig c118825ig, Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            InterfaceC44590KzA interfaceC44590KzAA01 = A01(c118825ig, AnonymousClass001.A0j(entryA13));
            if (interfaceC44590KzAA01 == null) {
                String strA09 = AbstractC42032JuC.A09(c118825ig);
                if (strA09 == null) {
                    strA09 = StrictModeDI.empty;
                }
                String strA0k = AbstractC10760Rg.A0k("Unknown state scope: %s for context ", strA09, ". Did you forget to set 'initial-state' on one of your components in www??? :( (https://fburl.com/wiki/kxfzl0oh)");
                entryA13.getKey();
                C42033JuD.A06(interfaceC44590KzAA01, strA0k);
                throw C0RU.createAndThrow();
            }
            interfaceC44590KzAA01.DJ1(entryA13.getValue());
        }
    }
}
