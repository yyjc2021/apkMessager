package p000X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.4yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C106104yk {
    public Integer A00 = C0RG.A01;
    public final Set A01 = new HashSet(7, 1.0f);

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('{');
        for (Object obj : this.A01) {
            if (sbA0k.length() > 1) {
                sbA0k.append(", ");
            }
            sbA0k.append(AnonymousClass001.A0X(obj));
            sbA0k.append('=');
            sbA0k.append(obj);
        }
        sbA0k.append(", ");
        sbA0k.append("UserVisitationState=");
        switch (this.A00.intValue()) {
            case 0:
                str = "ACTIVE";
                break;
            case 1:
                str = "DAP";
                break;
            case 2:
                str = "WAP";
                break;
            case 3:
                str = "MAP";
                break;
            default:
                str = "NON_MAP";
                break;
        }
        sbA0k.append(str);
        return AnonymousClass001.A0f(sbA0k);
    }
}
