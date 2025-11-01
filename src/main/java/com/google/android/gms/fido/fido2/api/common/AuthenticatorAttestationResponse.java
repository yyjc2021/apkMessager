package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47422Mhs;
import p000X.AbstractC48239Mxg;
import p000X.AbstractC48712Cu;
import p000X.AbstractC50195OGd;
import p000X.AbstractC50204OGm;
import p000X.AbstractC93734aB;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C46549MEz;
import p000X.C46816MRg;
import p000X.C46817MRh;
import p000X.C48068Mt2;
import p000X.MBp;
import p000X.MBq;
import p000X.MBr;
import p000X.MBv;
import p000X.MC3;
import p000X.MC9;
import p000X.MCA;
import p000X.MCB;
import p000X.MCC;
import p000X.MCD;
import p000X.MCE;
import p000X.MF0;
import p000X.NRw;
import p000X.O64;
import p000X.O6K;
import p000X.OGR;
import p000X.PMQ;
import p000X.RKU;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AuthenticatorAttestationResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator CREATOR = NRw.A01(10);
    public RKU A00;
    public RKU A01;
    public RKU A02;
    public String[] A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.MCD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.MC9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.MCA, java.lang.Object] */
    public static final O6K A01(O64 o64, InputStream inputStream) throws C46549MEz, MF0 {
        MCC mcc;
        MBr mBrA03;
        boolean z;
        boolean z2;
        try {
            C46817MRh c46817MRhA05 = o64.A05();
            if (c46817MRhA05 == null) {
                throw new MF0("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = c46817MRhA05.A01;
                byte b2 = c46817MRhA05.A00;
                int i = 0;
                if (b2 == -128) {
                    O64.A02(o64, (byte) -128);
                    O64.A01(o64);
                    long jA00 = O64.A00(o64);
                    if (jA00 < 0) {
                        throw AnonymousClass001.A0q(String.format("the maximum supported array length is %s", Long.MAX_VALUE));
                    }
                    if (jA00 > 0) {
                        o64.A01.A00.push(Long.valueOf(jA00));
                    }
                    if (jA00 > 1000) {
                        throw new MF0("Parser being asked to read a large CBOR array");
                    }
                    A02(jA00, b);
                    O6K[] o6kArr = new O6K[(int) jA00];
                    while (i < jA00) {
                        o6kArr[i] = A01(o64, inputStream);
                        i++;
                    }
                    MBq mBqA00 = MBq.A00(o6kArr);
                    MCC mcc2 = new MCC();
                    mcc2.A01 = mBqA00;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        MBq mBq = mcc2.A01;
                        if (i2 >= mBq.size()) {
                            break;
                        }
                        int iA02 = ((O6K) mBq.get(i2)).A02();
                        if (i3 < iA02) {
                            i3 = iA02;
                        }
                        i2++;
                    }
                    int i4 = i3 + 1;
                    mcc2.A00 = i4;
                    mcc = mcc2;
                    if (i4 > 8) {
                        throw new C46549MEz("Exceeded cutoff limit for max depth of cbor value");
                    }
                } else if (b2 == -96) {
                    O64.A02(o64, (byte) -96);
                    O64.A01(o64);
                    long jA002 = O64.A00(o64);
                    if (jA002 < 0 || jA002 > 4611686018427387903L) {
                        throw AnonymousClass001.A0q("the maximum supported map length is 4611686018427387903L");
                    }
                    if (jA002 > 0) {
                        o64.A01.A00.push(Long.valueOf(jA002 + jA002));
                    }
                    if (jA002 > 1000) {
                        throw new MF0("Parser being asked to read a large CBOR map");
                    }
                    A02(jA002, b);
                    int i5 = (int) jA002;
                    C46816MRg[] c46816MRgArr = new C46816MRg[i5];
                    O6K o6k = null;
                    int i6 = 0;
                    while (i6 < jA002) {
                        O6K o6kA01 = A01(o64, inputStream);
                        if (o6k != null && o6kA01.compareTo(o6k) <= 0) {
                            throw new C46549MEz(String.format("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: %s\nCurrent key: %s", o6k.toString(), o6kA01.toString()));
                        }
                        O6K o6kA012 = A01(o64, inputStream);
                        C46816MRg c46816MRg = new C46816MRg();
                        c46816MRg.A00 = o6kA01;
                        c46816MRg.A01 = o6kA012;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46816MRgArr[i6] = c46816MRg;
                        i6++;
                        o6k = o6kA01;
                    }
                    TreeMap treeMap = new TreeMap();
                    while (i < i5) {
                        C46816MRg c46816MRg2 = c46816MRgArr[i];
                        if (treeMap.containsKey(c46816MRg2.A00)) {
                            throw new C46549MEz("Attempted to add duplicate key to canonical CBOR Map.");
                        }
                        treeMap.put(c46816MRg2.A00, c46816MRg2.A01);
                        i++;
                    }
                    Comparator comparator = MBr.A03;
                    Comparator comparator2 = treeMap.comparator();
                    int i7 = 1;
                    boolean zEquals = comparator2 == null ? true : comparator.equals(comparator2);
                    ?? EntrySet = treeMap.entrySet();
                    Map.Entry[] entryArr = AbstractC50204OGm.A01;
                    if (!(EntrySet instanceof Collection)) {
                        Iterator it = EntrySet.iterator();
                        EntrySet = AnonymousClass001.A0t();
                        if (it == null) {
                            throw null;
                        }
                        while (it.hasNext()) {
                            AbstractC93734aB.A1a(EntrySet, it);
                        }
                    }
                    Map.Entry[] entryArr2 = (Map.Entry[]) EntrySet.toArray(entryArr);
                    int length = entryArr2.length;
                    if (length != 0) {
                        int i8 = 0;
                        if (length != 1) {
                            Object[] objArr = new Object[length];
                            Object[] objArr2 = new Object[length];
                            if (zEquals) {
                                do {
                                    Map.Entry entry = entryArr2[i8];
                                    entry.getClass();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    A03(key, value);
                                    objArr[i8] = key;
                                    objArr2[i8] = value;
                                    i8++;
                                } while (i8 < length);
                            } else {
                                OGR ogr = new OGR();
                                ogr.A00 = comparator;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Arrays.sort(entryArr2, 0, length, ogr);
                                Map.Entry entry2 = entryArr2[0];
                                entry2.getClass();
                                Object key2 = entry2.getKey();
                                objArr[0] = key2;
                                Object value2 = entry2.getValue();
                                objArr2[0] = value2;
                                A03(objArr[0], value2);
                                do {
                                    Map.Entry entry3 = entryArr2[i7 - 1];
                                    entry3.getClass();
                                    Map.Entry entry4 = entryArr2[i7];
                                    entry4.getClass();
                                    Object key3 = entry4.getKey();
                                    Object value3 = entry4.getValue();
                                    A03(key3, value3);
                                    objArr[i7] = key3;
                                    objArr2[i7] = value3;
                                    if (comparator.compare(key2, key3) == 0) {
                                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Multiple entries with same key: ", String.valueOf(entry3), " and ", String.valueOf(entry4)));
                                    }
                                    i7++;
                                    key2 = key3;
                                } while (i7 < length);
                            }
                            MBv mBv = MBv.A03;
                            MC3 mc3 = MBq.A00;
                            mBrA03 = new MBr(new MBp(objArr2, length), null, new MBv(new MBp(objArr, length), comparator));
                        } else {
                            Map.Entry entry5 = entryArr2[0];
                            entry5.getClass();
                            Object key4 = entry5.getKey();
                            Object value4 = entry5.getValue();
                            MBv mBv2 = MBv.A03;
                            mBrA03 = new MBr(MBq.A01(value4), null, new MBv(MBq.A01(key4), comparator));
                        }
                    } else {
                        mBrA03 = MBr.A03(comparator);
                    }
                    ?? mcd = new MCD();
                    mcd.A01 = mBrA03;
                    AbstractC50195OGd abstractC50195OGdA07 = mBrA03.entrySet().A07();
                    int i9 = 0;
                    while (abstractC50195OGdA07.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(abstractC50195OGdA07);
                        int iA022 = ((O6K) entryA13.getKey()).A02();
                        if (i9 < iA022) {
                            i9 = iA022;
                        }
                        int iA023 = ((O6K) entryA13.getValue()).A02();
                        if (i9 < iA023) {
                            i9 = iA023;
                        }
                    }
                    int i10 = i9 + 1;
                    mcd.A00 = i10;
                    mcc = mcd;
                    if (i10 > 8) {
                        throw new C46549MEz("Exceeded cutoff limit for max depth of cbor value");
                    }
                } else {
                    if (b2 == -64) {
                        throw new MF0("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        O64.A02(o64, (byte) -32);
                        if (o64.A00.A01 > 24) {
                            throw AnonymousClass001.A0P("expected simple value");
                        }
                        int iA00 = (int) O64.A00(o64);
                        if (iA00 == 20) {
                            z = false;
                        } else {
                            if (iA00 != 21) {
                                throw AnonymousClass001.A0P(String.format("expected FALSE or TRUE", new Object[0]));
                            }
                            z = true;
                        }
                        ?? mc9 = new MC9();
                        mc9.A00 = z;
                        mcc = mc9;
                    } else {
                        if (b2 == 0 || b2 == 32) {
                            o64.A05();
                            byte b3 = o64.A00.A00;
                            if (b3 == 0) {
                                z2 = true;
                            } else {
                                if (b3 != 32) {
                                    throw AnonymousClass001.A0P(String.format("expected major type 0 or 1 but found %s", Integer.valueOf((b3 >> 5) & 7)));
                                }
                                z2 = false;
                            }
                            long jA003 = O64.A00(o64);
                            if (jA003 < 0) {
                                throw AnonymousClass001.A0q(String.format("the maximum supported unsigned/negative integer is %s", Long.MAX_VALUE));
                            }
                            if (!z2) {
                                jA003 = (-1) ^ jA003;
                            }
                            A02(jA003 > 0 ? jA003 : (-1) ^ jA003, b);
                            MCE mce = new MCE();
                            mce.A00 = jA003;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return mce;
                        }
                        if (b2 != 64) {
                            if (b2 != 96) {
                                throw new MF0(AbstractC10760Rg.A0V("Unidentifiable major type: ", (b2 >> 5) & 7));
                            }
                            O64.A02(o64, (byte) 96);
                            String str = new String(O64.A04(o64), StandardCharsets.UTF_8);
                            A02(str.length(), b);
                            MCB mcb = new MCB();
                            mcb.A00 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return mcb;
                        }
                        O64.A02(o64, (byte) 64);
                        byte[] bArrA04 = O64.A04(o64);
                        int length2 = bArrA04.length;
                        A02(length2, b);
                        PMQ pmqA01 = RKU.A01(bArrA04, length2);
                        ?? mca = new MCA();
                        mca.A00 = pmqA01;
                        mcc = mca;
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mcc;
            } catch (IOException | RuntimeException e) {
                throw new MF0("Error in decoding CborValue from bytes", e);
            }
        } catch (IOException e2) {
            throw new MF0("Error in decoding CborValue from bytes", e2);
        }
    }

    public static final void A02(long j, byte b) throws C46549MEz {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new C46549MEz(AbstractC10760Rg.A0X("Integer value ", j, " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new C46549MEz(AbstractC10760Rg.A0X("Integer value ", j, " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) {
                    throw new C46549MEz(AbstractC10760Rg.A0X("Integer value ", j, " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new C46549MEz(AbstractC10760Rg.A0X("Integer value ", j, " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }

    public static void A03(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0R("null key in entry: null=".concat(String.valueOf(String.valueOf(obj2))));
        }
        if (obj2 == null) {
            throw AnonymousClass001.A0R(AbstractC10760Rg.A0k("null value in entry: ", obj.toString(), "=null"));
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return AbstractC94814cG.A01(this.A00, authenticatorAttestationResponse.A00) && AbstractC94814cG.A01(this.A01, authenticatorAttestationResponse.A01) && AbstractC94814cG.A01(this.A02, authenticatorAttestationResponse.A02);
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Integer.valueOf(AbstractC44811L6q.A01(this.A00)), Integer.valueOf(AbstractC44811L6q.A01(this.A01)), Integer.valueOf(AbstractC44811L6q.A01(this.A02)));
    }

    public String toString() {
        String strA0X = AnonymousClass001.A0X(this);
        C48068Mt2 c48068Mt2 = new C48068Mt2();
        if (strA0X == null) {
            throw null;
        }
        AbstractC48239Mxg abstractC48239Mxg = AbstractC48239Mxg.A00;
        C48068Mt2 c48068Mt2A00 = AuthenticatorResponse.A00(AuthenticatorResponse.A00(AuthenticatorResponse.A00(c48068Mt2, AbstractC44814L6t.A0o(abstractC48239Mxg, this.A00), "keyHandle"), AbstractC44814L6t.A0o(abstractC48239Mxg, this.A01), "clientDataJSON"), AbstractC44814L6t.A0o(abstractC48239Mxg, this.A02), "attestationObject");
        String string = Arrays.toString(this.A03);
        C48068Mt2 c48068Mt22 = new C48068Mt2();
        c48068Mt2A00.A00 = c48068Mt22;
        c48068Mt22.A01 = string;
        c48068Mt22.A02 = "transports";
        return AbstractC47422Mhs.A00(c48068Mt2, strA0X);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0D(parcel, this.A00.A05(), 2);
        AbstractC48712Cu.A0D(parcel, this.A01.A05(), 3);
        AbstractC48712Cu.A0D(parcel, this.A02.A05(), 4);
        String[] strArr = this.A03;
        if (strArr != null) {
            int iA01 = AbstractC48712Cu.A01(parcel, 5);
            parcel.writeStringArray(strArr);
            AbstractC48712Cu.A05(parcel, iA01);
        }
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
