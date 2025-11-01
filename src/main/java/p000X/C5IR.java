package p000X;

import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.5IR */
/* loaded from: classes4.dex */
public abstract class C5IR {
    public static final C5IU A00 = new C5IU();

    public static final int A00(String str, String str2, SerialDescriptor serialDescriptor, C5I4 c5i4) {
        C18Q.A0W(c5i4, str, str2);
        int iA01 = A01(str, serialDescriptor, c5i4);
        if (iA01 != -3) {
            return iA01;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(serialDescriptor.BD6());
        sbA0k.append(" does not contain element with name '");
        sbA0k.append(str);
        sbA0k.append('\'');
        throw new C79363mS(AnonymousClass001.A0e(str2, sbA0k));
    }

    public static final int A01(String str, SerialDescriptor serialDescriptor, C5I4 c5i4) {
        C24750yX.A0G(c5i4, 1);
        C24750yX.A0G(str, 2);
        C5I6 c5i6 = c5i4.A00;
        if (c5i6.A08 && C24750yX.areEqual(serialDescriptor.AvE(), C55418RhY.A00)) {
            str = C24750yX.A04(str);
        } else {
            C24750yX.areEqual(serialDescriptor.AvE(), C5IL.A00);
            int iAlM = serialDescriptor.AlM(str);
            if (iAlM != -3 || !c5i6.A0E) {
                return iAlM;
            }
        }
        Number numberA0m = C18N.A0m(str, (Map) c5i4.A01.A00(new C55050RYn(serialDescriptor, c5i4), serialDescriptor, A00));
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return -3;
    }

    public static final void A02(String str, Map map, SerialDescriptor serialDescriptor, int i) {
        String str2 = C24750yX.areEqual(serialDescriptor.AvE(), C55418RhY.A00) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            C18N.A1N(str, map, i);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("The suggested name '");
        sbA0k.append(str);
        sbA0k.append("' for ");
        sbA0k.append(str2);
        sbA0k.append(' ');
        sbA0k.append(serialDescriptor.AlO(i));
        sbA0k.append(" is already one of the names for ");
        sbA0k.append(str2);
        sbA0k.append(' ');
        sbA0k.append(serialDescriptor.AlO(AnonymousClass001.A01(C05A.A02(str, map))));
        String strA0Z = AnonymousClass001.A0Z(serialDescriptor, " in ", sbA0k);
        C24750yX.A0G(strA0Z, 1);
        throw new C55410RhQ(strA0Z);
    }
}
