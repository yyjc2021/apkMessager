package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes6.dex */
public final class D10 {
    public static final void A00(FbUserSession fbUserSession, EnumC122555pn enumC122555pn, String str) {
        EnumC26003CNd enumC26003CNd;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, enumC122555pn);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "mwb_safe_browsing_warning_events");
        if (c62112rgA0A.isSampled()) {
            int iOrdinal = enumC122555pn.ordinal();
            if (iOrdinal != zA0Q) {
                String strA00 = AbstractC44809L6o.A00(578);
                if (iOrdinal == 2) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA00);
                    AbstractC93734aB.A1M(c62112rgA0A, str);
                    enumC26003CNd = EnumC26003CNd.STANDARD_SB;
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    return;
                } else {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA00);
                    AbstractC93734aB.A1M(c62112rgA0A, str);
                    enumC26003CNd = EnumC26003CNd.ADVANCED_SB;
                }
            } else {
                c62112rgA0A.A7f(TraceFieldType.AdhocEventName, AbstractC44809L6o.A00(577));
                AbstractC93734aB.A1M(c62112rgA0A, str);
                enumC26003CNd = EnumC26003CNd.OFF_SB;
            }
            c62112rgA0A.A5q(enumC26003CNd, "setting_value");
            c62112rgA0A.Beo();
        }
    }
}
