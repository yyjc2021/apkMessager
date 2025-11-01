package p000X;

import android.content.SharedPreferences;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Myu */
/* loaded from: classes9.dex */
public final class C48302Myu {
    public SharedPreferences A00;
    public InterfaceC17960lN A01;

    public static final Map A00(C48302Myu c48302Myu) throws JSONException {
        Object next;
        Object next2;
        Map<String, ?> all = c48302Myu.A00.getAll();
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(all);
        Iterator itA12 = AnonymousClass001.A12(all);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object value = entryA13.getValue();
            AbstractC44810L6p.A1J(value);
            String str = (String) value;
            C24750yX.A0G(str, 0);
            C46073Lpa c46073Lpa = null;
            try {
                JSONObject jSONObjectA18 = C18N.A18(str);
                JSONArray jSONArray = jSONObjectA18.getJSONArray("allowed_operations");
                C066307b c066307bA09 = AbstractC066207a.A09(0, jSONArray.length());
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    AbstractC44813L6s.A1B(arrayListA1R, jSONArray, AbstractC22352AkD.A03(it));
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : arrayListA1R) {
                    C24750yX.A0G(obj, 0);
                    Iterator<E> it2 = MH6.A00.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        if (C24750yX.areEqual(((MH6) next2).value, obj)) {
                            break;
                        }
                    }
                    if (next2 != null) {
                        arrayListA0t.add(next2);
                    }
                }
                Set setA0x = AbstractC12100Xa.A0x(arrayListA0t);
                JSONObject jSONObjectA13 = AbstractC44810L6p.A13("secret", jSONObjectA18);
                try {
                    C44961LEk c44961LEkA00 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("root_scope", jSONObjectA13));
                    if (c44961LEkA00 == null) {
                        C18960nH.A0E("AccountLevelEncryptionKey", "Failed to parse derivation spec: root_scope is null");
                    } else {
                        C44961LEk c44961LEkA002 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("root_rotatable_scope", jSONObjectA13));
                        if (c44961LEkA002 == null) {
                            C18960nH.A0E("AccountLevelEncryptionKey", "Failed to parse derivation spec: root_rotatable_scope is null");
                        } else {
                            C44961LEk c44961LEkA003 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("root_stored_scope", jSONObjectA13));
                            if (c44961LEkA003 == null) {
                                C18960nH.A0E("AccountLevelEncryptionKey", "Failed to parse derivation spec: root_stored_scope is null");
                            } else {
                                try {
                                    try {
                                        byte[] bArrDecode = Base64.decode(AbstractC44810L6p.A13("derivable_secret", jSONObjectA13).getString("secret"), 0);
                                        if (bArrDecode != null) {
                                            MZA mza = new MZA();
                                            mza.A00 = bArrDecode;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C46074Lpb c46074Lpb = new C46074Lpb();
                                            c46074Lpb.A00 = mza;
                                            c46074Lpb.A02 = c44961LEkA00;
                                            c46074Lpb.A01 = c44961LEkA002;
                                            c46074Lpb.A03 = c44961LEkA003;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            long j = jSONObjectA18.getLong(AbstractC93724aA.A00(36));
                                            C46073Lpa c46073Lpa2 = new C46073Lpa();
                                            c46073Lpa2.A01 = c46074Lpb;
                                            c46073Lpa2.A02 = setA0x;
                                            c46073Lpa2.A00 = j;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c46073Lpa = c46073Lpa2;
                                        }
                                    } catch (IllegalArgumentException unused) {
                                    }
                                    C18960nH.A0E("DerivableSecret", "Failed to parse DerivableSecret: secret is null");
                                } catch (JSONException e) {
                                    C18960nH.A0H("DerivableSecret", "Failed to parse DerivableSecret ", e);
                                }
                                C18960nH.A0E("AccountLevelEncryptionKey", "Failed to parse derivable secret: derivable_secret is null");
                            }
                        }
                    }
                } catch (JSONException e2) {
                    C18960nH.A0H("AccountLevelEncryptionKey", "Failed to parse AccountLevelEncryptionKey ", e2);
                }
            } catch (JSONException e3) {
                C18960nH.A0H("PasskeySecretManagerImpl", "Failed to parse secret", e3);
            }
            if (c46073Lpa != null) {
                Object key = entryA13.getKey();
                C24750yX.A0C(key);
                String str2 = (String) key;
                C24750yX.A0G(str2, 0);
                C46084Lpl c46084Lpl = null;
                try {
                    JSONObject jSONObjectA182 = C18N.A18(str2);
                    String string = jSONObjectA182.getString("uid");
                    String string2 = jSONObjectA182.getString("at");
                    C24750yX.A0G(string2, 0);
                    Iterator<E> it3 = MH0.A00.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        if (C24750yX.areEqual(((MH0) next).typeName, string2)) {
                            break;
                        }
                    }
                    MH0 mh0 = (MH0) next;
                    if (mh0 != null) {
                        String string3 = jSONObjectA182.getString("credentialId");
                        C44961LEk c44961LEkA004 = AbstractC44960LEj.A00(jSONObjectA182.getString("prfInput"));
                        if (c44961LEkA004 != null) {
                            C46090Lpv c46090Lpv = new C46090Lpv();
                            c46090Lpv.A00 = c44961LEkA004;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24750yX.A0F(string);
                            C24750yX.A0F(string3);
                            C18P.A1J(string, string3);
                            C46084Lpl c46084Lpl2 = new C46084Lpl();
                            c46084Lpl2.A03 = string;
                            c46084Lpl2.A00 = mh0;
                            c46084Lpl2.A02 = string3;
                            c46084Lpl2.A01 = c46090Lpv;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c46084Lpl = c46084Lpl2;
                        }
                    }
                } catch (JSONException e4) {
                    C18960nH.A0H("PkLocatorKey", "Failed to parse from json", e4);
                }
                if (c46084Lpl != null) {
                    AbstractC22356AkH.A1V(c46084Lpl, c46073Lpa, arrayListA0y);
                }
            }
        }
        return C05A.A08(arrayListA0y);
    }

    public List A01(MH6 mh6, String str, Set set) throws JSONException {
        C24750yX.A0G(str, 0);
        Map mapA00 = A00(this);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(mapA00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C46084Lpl c46084Lpl = (C46084Lpl) entryA13.getKey();
            if (C24750yX.areEqual(c46084Lpl.A03, str) && (set == null || set.contains(c46084Lpl.A02))) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(mh6, linkedHashMapA102, entryA132, ((C46073Lpa) entryA132.getValue()).A02);
        }
        LinkedHashMap linkedHashMapA103 = AbstractC36438HSt.A10(linkedHashMapA102);
        Iterator itA102 = AnonymousClass001.A10(linkedHashMapA102);
        while (itA102.hasNext()) {
            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA102);
            linkedHashMapA103.put(entryA0z.getKey(), ((C46073Lpa) entryA0z.getValue()).A01);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA103 = AnonymousClass001.A10(linkedHashMapA103);
        while (itA103.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(itA103);
            Object key = entryA133.getKey();
            Object value = entryA133.getValue();
            if (value != null) {
                AbstractC22356AkH.A1V(key, value, arrayListA0t);
            }
        }
        Map mapA08 = C05A.A08(arrayListA0t);
        ArrayList arrayListA11 = ECH.A11(mapA08);
        Iterator itA122 = AnonymousClass001.A12(mapA08);
        while (itA122.hasNext()) {
            Map.Entry entryA134 = AnonymousClass001.A13(itA122);
            AbstractC22356AkH.A1V(entryA134.getKey(), entryA134.getValue(), arrayListA11);
        }
        return arrayListA11;
    }
}
