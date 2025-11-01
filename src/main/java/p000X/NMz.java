package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class NMz {
    public static final NMz A00 = new NMz();
    public static final Map A01;
    public static final Set A02;
    public static final Set A03;
    public static final Set A04;
    public static final Set A05;
    public static final Set A06;
    public static final Set A07;
    public static final Set A08;
    public static final Set A09;
    public static final Set A0A;
    public static final Set A0B;
    public static final Set A0C;
    public static final Set A0D;
    public static final Set A0E;
    public static final Set A0F;
    public static final Set A0G;
    public static final Set A0H;
    public static final Set A0I;
    public static final Set A0J;
    public static final Set A0K;
    public static final Set A0L;
    public static final Set A0M;
    public static final Pattern A0N;
    public static final Pattern A0O;

    static {
        Set setA01 = A01(new String[]{"name", "given-name", "family-name"});
        A08 = setA01;
        Set setA012 = A01(new String[]{"tel", "address-line1", "address-line2", "address-level1", "address-level2", "country", "email"});
        A0B = setA012;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(setA01);
        hashSetA0x.addAll(setA012);
        hashSetA0x.add("postal-code");
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSetA0x);
        C24750yX.A0C(setUnmodifiableSet);
        A06 = setUnmodifiableSet;
        A0G = A01(new String[]{"cc-number", "cc-exp", "cc-exp-month", "cc-exp-year", "cc-csc"});
        A0F = A01(new String[]{"cc-name", "cc-given-name", "cc-additional-name", "cc-family-name"});
        ArrayList arrayListA1S = AnonymousClass177.A1S(setA012);
        Iterator it = setA012.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(AbstractC10760Rg.A0Z("shipping ", AnonymousClass001.A0h(it)));
        }
        A0M = AbstractC12100Xa.A0x(arrayListA1S);
        Set set = A0B;
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(set);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            arrayListA1S2.add(AbstractC10760Rg.A0Z("billing ", AnonymousClass001.A0h(it2)));
        }
        Set setA0x = AbstractC12100Xa.A0x(arrayListA1S2);
        A03 = setA0x;
        NMz nMz = A00;
        Set set2 = A0M;
        A05 = nMz.A00(set, set2);
        A0J = nMz.A00(set2, setA0x);
        Set set3 = A08;
        ArrayList arrayListA1S3 = AnonymousClass177.A1S(set3);
        Iterator it3 = set3.iterator();
        while (it3.hasNext()) {
            arrayListA1S3.add(AbstractC10760Rg.A0Z("shipping ", AnonymousClass001.A0h(it3)));
        }
        A0L = AbstractC12100Xa.A0x(arrayListA1S3);
        ArrayList arrayListA1S4 = AnonymousClass177.A1S(set3);
        Iterator it4 = set3.iterator();
        while (it4.hasNext()) {
            arrayListA1S4.add(AbstractC10760Rg.A0Z("billing ", AnonymousClass001.A0h(it4)));
        }
        Set setA0x2 = AbstractC12100Xa.A0x(arrayListA1S4);
        A02 = setA0x2;
        NMz nMz2 = A00;
        Set setA00 = nMz2.A00(A0L, setA0x2);
        A0I = setA00;
        Set setA07 = AbstractC23750vr.A07("shipping postal-code", "billing postal-code");
        A0K = setA07;
        Set set4 = A0J;
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        hashSetA0x2.addAll(setA00);
        hashSetA0x2.addAll(set4);
        hashSetA0x2.addAll(setA07);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(hashSetA0x2);
        C24750yX.A0C(setUnmodifiableSet2);
        A0H = setUnmodifiableSet2;
        Set set5 = A06;
        Set setA002 = nMz2.A00(set5, setUnmodifiableSet2);
        A0A = setA002;
        Set set6 = A0G;
        Set set7 = A0F;
        Set setA003 = nMz2.A00(set6, set7);
        A0E = setA003;
        A04 = nMz2.A00(set5, setA003);
        A07 = nMz2.A00(set3, set7);
        A09 = nMz2.A00(setA002, set7);
        A0D = A01(new String[]{"ml-cc-exp", "ml-cc-exp-month", "ml-cc-exp-year", "ml-cc-csc"});
        A0C = A01(new String[]{"username", "email", "current-password"});
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("cc-number", "raw-cc-number");
        builderA0O.put("cc-csc", "raw-cc-csc");
        builderA0O.put("cc-exp", "raw-cc-exp");
        builderA0O.put("cc-exp-year", "raw-cc-exp-year");
        ImmutableMap immutableMapA16 = ECF.A16(builderA0O, "cc-exp-month", "raw-cc-exp-month");
        C24750yX.A0C(immutableMapA16);
        A01 = immutableMapA16;
        A0N = AbstractC36436HSr.A0r("(?:[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*|\"(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21\\x23-\\x5b\\x5d-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])*\")@(?:(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?|\\[(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?|[a-z0-9-]*[a-z0-9]:(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21-\\x5a\\x53-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])+)\\])");
        A0O = AbstractC36436HSr.A0r("^\\+?\\d{10,13}$");
    }

    private final Set A00(Set set, Set set2) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(set);
        hashSetA0x.addAll(set2);
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSetA0x);
        C24750yX.A0C(setUnmodifiableSet);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(setUnmodifiableSet);
        C24750yX.A0C(setUnmodifiableSet2);
        return setUnmodifiableSet2;
    }

    public static Set A01(Object[] objArr) {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(AbstractC16250gj.A1H(objArr)));
        C24750yX.A0C(setUnmodifiableSet);
        return setUnmodifiableSet;
    }
}
