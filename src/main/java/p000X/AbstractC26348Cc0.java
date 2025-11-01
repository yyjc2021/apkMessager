package p000X;

import com.facebook.messaging.communitymessaging.model.Member;

/* renamed from: X.Cc0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26348Cc0 {
    public static final Integer A00(Member member) {
        C5SY c5sy = member.A05;
        if (c5sy != null) {
            int iOrdinal = c5sy.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 5) {
                        return C0RG.A0N;
                    }
                }
                return C0RG.A0C;
            }
            return C0RG.A01;
        }
        if (!member.A0K) {
            if (!member.A0P) {
                return C0RG.A00;
            }
            return C0RG.A0C;
        }
        return C0RG.A01;
    }
}
