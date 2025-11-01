package p000X;

import android.database.Cursor;
import android.util.Patterns;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NF2 {
    public Cursor A00;
    public OV5 A01;
    public String A02;

    public static final String A00(String str, String str2) {
        C24750yX.A0G(str, 0);
        byte[] bArrDigest = MessageDigest.getInstance(str2).digest(AbstractC44812L6r.A1Z(str));
        StringBuilder sbA0l = AnonymousClass001.A0l(bArrDigest.length * 2);
        for (byte b : bArrDigest) {
            sbA0l.append("0123456789ABCDEF".charAt((b >> 4) & 15));
            sbA0l.append("0123456789ABCDEF".charAt(b & 15));
        }
        return C24750yX.A03(sbA0l);
    }

    private final void A01(C46110LqZ c46110LqZ, LinkedHashSet linkedHashSet, Set set) {
        boolean zA1V;
        String strA0m = AbstractC93744aC.A0m(this.A00, "data1");
        if (strA0m == null || strA0m.length() == 0) {
            return;
        }
        if (linkedHashSet.isEmpty()) {
            zA1V = C18O.A1V(strA0m, Patterns.PHONE);
        } else {
            Iterator itA0z = C18N.A0z(linkedHashSet);
            String strAVS = null;
            while (true) {
                if (!itA0z.hasNext()) {
                    zA1V = false;
                    break;
                }
                strAVS = this.A01.AVS(strA0m, (String) C18N.A0o(itA0z));
                if (strAVS != null && strAVS.length() != 0) {
                    zA1V = true;
                    break;
                }
            }
            strA0m = strAVS;
            if (strAVS == null) {
                return;
            }
        }
        if (strA0m.length() == 0 || set.contains(strA0m) || !zA1V) {
            return;
        }
        set.add(strA0m);
        ((Set) c46110LqZ.A04).add(new BTR(C0RG.A00, strA0m, 34));
    }

    public BTR A02(OZX ozx, LinkedHashSet linkedHashSet, int i) throws IllegalArgumentException {
        C46110LqZ c46110LqZ;
        HashMap mapA0w = AnonymousClass001.A0w();
        Cursor cursor = this.A00;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("deleted");
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("contact_id");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("mimetype");
        Set setA1B = AbstractC165607oQ.A1B();
        O19 o19 = (O19) ozx;
        o19.A00.markerAnnotate(614284135, "cursor_count", cursor.getCount());
        long jCurrentTimeMillis = 0;
        long jCurrentTimeMillis2 = 0;
        long jCurrentTimeMillis3 = 0;
        while (cursor.moveToNext()) {
            if (cursor.getInt(columnIndexOrThrow) == 0) {
                String string = cursor.getString(columnIndexOrThrow2);
                if (!mapA0w.containsKey(string)) {
                    Collection collectionValues = mapA0w.values();
                    C24750yX.A0C(collectionValues);
                    if (collectionValues.size() >= i) {
                        break;
                    }
                    C24750yX.A0F(string);
                    c46110LqZ = new C46110LqZ(string);
                    mapA0w.put(string, c46110LqZ);
                } else {
                    Object obj = mapA0w.get(string);
                    if (obj == null) {
                        throw AnonymousClass001.A0P("invalid ContactPoint in HashMap");
                    }
                    c46110LqZ = (C46110LqZ) obj;
                }
                String string2 = cursor.getString(columnIndexOrThrow3);
                if ("vnd.android.cursor.item/phone_v2".equals(string2)) {
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    A01(c46110LqZ, linkedHashSet, setA1B);
                    jCurrentTimeMillis += System.currentTimeMillis() - jCurrentTimeMillis4;
                } else if ("vnd.android.cursor.item/email_v2".equals(string2)) {
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    String strA0m = AbstractC93744aC.A0m(this.A00, "data1");
                    if (strA0m != null && strA0m.length() != 0) {
                        List listA0w = C18O.A0w(strA0m, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        if (listA0w.size() == 2) {
                            strA0m = C18N.A0w(listA0w, 1);
                        }
                        if (!C18O.A1V(strA0m, Pattern.compile("[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z0-9-]{2,64}")) || strA0m == null || setA1B.contains(strA0m)) {
                            A01(c46110LqZ, linkedHashSet, setA1B);
                        } else {
                            setA1B.add(strA0m);
                            ((Set) c46110LqZ.A03).add(new BTR(C0RG.A00, strA0m, 33));
                        }
                    }
                    jCurrentTimeMillis2 += System.currentTimeMillis() - jCurrentTimeMillis5;
                } else if ("vnd.android.cursor.item/name".equals(string2)) {
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    c46110LqZ.A00 = AbstractC93744aC.A0m(this.A00, "data1");
                    c46110LqZ.A01 = AbstractC93744aC.A0m(this.A00, "data2");
                    c46110LqZ.A02 = AbstractC93744aC.A0m(this.A00, "data3");
                    jCurrentTimeMillis3 += System.currentTimeMillis() - jCurrentTimeMillis6;
                }
            }
        }
        o19.A00.markerAnnotate(614284135, "time_spent_phone_formatting", jCurrentTimeMillis);
        o19.A00.markerAnnotate(614284135, "time_spent_email_formatting", jCurrentTimeMillis2);
        o19.A00.markerAnnotate(614284135, "time_spent_name_extraction", jCurrentTimeMillis3);
        ozx.Bga("create_contact_hashes");
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            C46110LqZ c46110LqZ2 = (C46110LqZ) entryA13.getValue();
            if (!((Set) c46110LqZ2.A03).isEmpty() || !((Set) c46110LqZ2.A04).isEmpty()) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        Iterator itA102 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA102.hasNext()) {
            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA102);
            Object key = entryA0z.getKey();
            C46110LqZ c46110LqZ3 = (C46110LqZ) entryA0z.getValue();
            String str = this.A02;
            StringBuilder sbA13 = ECI.A13(str);
            String str2 = c46110LqZ3.A05;
            sbA13.append(str2);
            sbA13.append(';');
            sbA13.append(c46110LqZ3.A00);
            sbA13.append(';');
            sbA13.append(c46110LqZ3.A01);
            sbA13.append(';');
            String strA00 = A00(AnonymousClass001.A0e(c46110LqZ3.A02, sbA13), str);
            Set set = (Set) c46110LqZ3.A03;
            int iA00 = C03S.A00(AnonymousClass177.A1Q(set, 10));
            if (iA00 < 16) {
                iA00 = 16;
            }
            LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
            for (Object obj2 : set) {
                linkedHashMapA0s.put(((BTR) obj2).A01, obj2);
            }
            LinkedHashMap linkedHashMapA102 = AbstractC36438HSt.A10(linkedHashMapA0s);
            Iterator itA103 = AnonymousClass001.A10(linkedHashMapA0s);
            while (itA103.hasNext()) {
                Map.Entry entryA0z2 = AbstractC44810L6p.A0z(itA103);
                linkedHashMapA102.put(entryA0z2.getKey(), new BTO(C0RG.A00, ((BTR) entryA0z2.getValue()).A01, A00(AbstractC10760Rg.A0b(strA00, ((BTR) entryA0z2.getValue()).A01, ';'), str)));
            }
            Set set2 = (Set) c46110LqZ3.A04;
            int iA002 = C03S.A00(AnonymousClass177.A1Q(set2, 10));
            if (iA002 < 16) {
                iA002 = 16;
            }
            LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(iA002);
            for (Object obj3 : set2) {
                linkedHashMapA0s2.put(((BTR) obj3).A01, obj3);
            }
            LinkedHashMap linkedHashMapA103 = AbstractC36438HSt.A10(linkedHashMapA0s2);
            Iterator itA104 = AnonymousClass001.A10(linkedHashMapA0s2);
            while (itA104.hasNext()) {
                Map.Entry entryA0z3 = AbstractC44810L6p.A0z(itA104);
                linkedHashMapA103.put(entryA0z3.getKey(), new BTO(C0RG.A01, ((BTR) entryA0z3.getValue()).A01, A00(AbstractC10760Rg.A0b(strA00, ((BTR) entryA0z3.getValue()).A01, ';'), str)));
            }
            LinkedHashMap linkedHashMapA05 = C05A.A05(linkedHashMapA102, linkedHashMapA103);
            String str3 = c46110LqZ3.A00;
            String str4 = c46110LqZ3.A01;
            String str5 = c46110LqZ3.A02;
            String strA002 = A00(AbstractC10760Rg.A0o(strA00, AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", set, C50383OPt.A00, -1), AbstractC12100Xa.A0b(", ", "", "", set2, C50384OPu.A00, -1), ';', ';'), str);
            C24750yX.A0G(str2, 1);
            C46080Lph c46080Lph = new C46080Lph();
            c46080Lph.A00 = str2;
            c46080Lph.A01 = str3;
            c46080Lph.A02 = str4;
            c46080Lph.A05 = str5;
            c46080Lph.A06 = linkedHashMapA05;
            c46080Lph.A04 = strA00;
            c46080Lph.A03 = strA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w2.put(key, c46080Lph);
        }
        ozx.Bga("create_client_hash");
        Collection collectionValues2 = mapA0w2.values();
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(collectionValues2);
        Iterator it = collectionValues2.iterator();
        while (it.hasNext()) {
            Collection collectionValues3 = ((C46080Lph) it.next()).A06.values();
            ArrayList arrayListA1R = AnonymousClass177.A1R(collectionValues3);
            Iterator it2 = collectionValues3.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(((BTO) it2.next()).A02);
            }
            AbstractC11850Vz.A05(arrayListA1R, arrayListA0y);
        }
        String str6 = "";
        if (!arrayListA0y.isEmpty()) {
            Iterator it3 = arrayListA0y.iterator();
            if (!it3.hasNext()) {
                throw AnonymousClass001.A0q("Empty collection can't be reduced.");
            }
            Object next = it3.next();
            while (it3.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it3);
                String str7 = (String) next;
                if (str7.length() != 0) {
                    C24750yX.A0G(strA0h, 1);
                    int iMin = Math.min(str7.length(), strA0h.length());
                    ArrayList arrayListA0u = AnonymousClass001.A0u(iMin);
                    for (int i2 = 0; i2 < iMin; i2++) {
                        AbstractC22356AkH.A1V(Character.valueOf(str7.charAt(i2)), Character.valueOf(strA0h.charAt(i2)), arrayListA0u);
                    }
                    Iterator it4 = arrayListA0u.iterator();
                    strA0h = "";
                    while (it4.hasNext()) {
                        C03R c03rA12 = AbstractC22353AkE.A12(it4);
                        char cCharValue = ((Character) c03rA12.first).charValue();
                        int iDigit = Character.digit((int) cCharValue, 16);
                        Integer numValueOf = Integer.valueOf(iDigit);
                        if (iDigit < 0 || numValueOf == null) {
                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0f("Char ", " is not a digit in the given radix=", cCharValue, 16));
                        }
                        char cCharValue2 = ((Character) c03rA12.second).charValue();
                        int iDigit2 = Character.digit((int) cCharValue2, 16);
                        Integer numValueOf2 = Integer.valueOf(iDigit2);
                        if (iDigit2 < 0 || numValueOf2 == null) {
                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0f("Char ", " is not a digit in the given radix=", cCharValue2, 16));
                        }
                        strA0h = AbstractC10760Rg.A0Z(strA0h, AbstractC93744aC.A0v("%x", Arrays.copyOf(AnonymousClass001.A1Z(iDigit2 ^ iDigit), 1)));
                    }
                }
                next = strA0h;
            }
            str6 = (String) next;
        }
        return new BTR(str6, mapA0w2);
    }
}
