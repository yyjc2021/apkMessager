package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public abstract class NKW {
    public static final Pattern A00;
    public static final Pattern A01;
    public static final Pattern A02;
    public static final Pattern A03;
    public static final Pattern A04;
    public static final Pattern A05;

    static {
        String strA0k = AbstractC10760Rg.A0k("3|", MIA.A02.prefixMatchRegexPattern.pattern(), "[\\d]*");
        String strA0k2 = AbstractC10760Rg.A0k("6|60|601|64|62|622|622[19]|62212|62292|65|652|6521|653|6531|", MIA.A03.prefixMatchRegexPattern.pattern(), "[\\d]*");
        String strA0k3 = AbstractC10760Rg.A0k("3|35|352|", MIA.A04.prefixMatchRegexPattern.pattern(), "[\\d]*");
        String strA0k4 = AbstractC10760Rg.A0k("5|2|2[2-7]|22[2-9]|27[0-2]|", MIA.A05.prefixMatchRegexPattern.pattern(), "[\\d]*");
        String strA0k5 = AbstractC10760Rg.A0k("5|50|508|6|65|652|6521|653|6530|6531|60|", MIA.A06.prefixMatchRegexPattern.pattern(), "[\\d]*");
        String strA0Z = AbstractC10760Rg.A0Z(MIA.A08.prefixMatchRegexPattern.pattern(), "[\\d]*");
        A00 = Pattern.compile(strA0k);
        A01 = Pattern.compile(strA0k2);
        A02 = Pattern.compile(strA0k3);
        A03 = Pattern.compile(strA0k4);
        A04 = Pattern.compile(strA0k5);
        A05 = Pattern.compile(strA0Z);
    }

    public static final MIA A00(String str) {
        if (str == null || str.length() == 0) {
            return MIA.A07;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (MIA mia : MIA.values()) {
            if (mia != MIA.A07) {
                arrayListA0t.add(mia);
            }
        }
        return A01(AbstractC44812L6r.A15(str, "[^\\d+]"), arrayListA0t);
    }

    public static final MIA A01(String str, List list) {
        if (str.length() != 0) {
            String strA15 = AbstractC44812L6r.A15(str, "[^\\d+]");
            MIA mia = MIA.A08;
            if (list.contains(mia)) {
                Pattern pattern = A05;
                C24750yX.A0D(pattern);
                if (C18O.A1V(strA15, pattern)) {
                    return mia;
                }
            }
            MIA mia2 = MIA.A05;
            if (list.contains(mia2)) {
                Pattern pattern2 = A03;
                C24750yX.A0D(pattern2);
                if (C18O.A1V(strA15, pattern2)) {
                    return mia2;
                }
            }
            MIA mia3 = MIA.A02;
            if (list.contains(mia3)) {
                Pattern pattern3 = A00;
                C24750yX.A0D(pattern3);
                if (C18O.A1V(strA15, pattern3)) {
                    return mia3;
                }
            }
            MIA mia4 = MIA.A04;
            if (list.contains(mia4)) {
                Pattern pattern4 = A02;
                C24750yX.A0D(pattern4);
                if (C18O.A1V(strA15, pattern4)) {
                    return mia4;
                }
            }
            MIA mia5 = MIA.A03;
            if (list.contains(mia5)) {
                Pattern pattern5 = A01;
                C24750yX.A0D(pattern5);
                if (C18O.A1V(strA15, pattern5)) {
                    return mia5;
                }
            }
            MIA mia6 = MIA.A06;
            if (list.contains(mia6)) {
                Pattern pattern6 = A04;
                C24750yX.A0D(pattern6);
                if (C18O.A1V(strA15, pattern6)) {
                    return mia6;
                }
            }
        }
        return MIA.A07;
    }
}
