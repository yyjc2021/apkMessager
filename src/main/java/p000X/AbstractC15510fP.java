package p000X;

import com.facebook.common.mindeputils.IVerboseDebuggable;

/* renamed from: X.0fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC15510fP implements IVerboseDebuggable {
    public static final C09990Nr A05 = C09990Nr.A00("ActivityLifecycleCodes");
    public EnumC15550fT A00 = EnumC15550fT.A0B;
    public AbstractC15500fO[] A01 = null;
    public final Class A02;
    public final String A03;
    public final AbstractC15500fO[] A04;

    public void A00(StringBuilder sb) {
        AbstractC15500fO[] abstractC15500fOArr = this.A04;
        AbstractC15500fO[] abstractC15500fOArr2 = this.A01;
        if (abstractC15500fOArr2 != null) {
            sb.append("Proccessed codes");
            abstractC15500fOArr = abstractC15500fOArr2;
        } else {
            sb.append("Potential codes");
        }
        sb.append(": [");
        for (AbstractC15500fO abstractC15500fO : abstractC15500fOArr) {
            if (abstractC15500fO != null) {
                sb.append(AbstractC15500fO.A00(abstractC15500fO));
                AnonymousClass001.A1G(sb);
            }
        }
        sb.append(']');
    }

    public AbstractC15510fP(String str, AbstractC15500fO... abstractC15500fOArr) {
        this.A03 = str;
        this.A04 = abstractC15500fOArr;
        this.A02 = abstractC15500fOArr.getClass();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC17840l7.A00(this.A03));
        sbA0k.append(" ");
        sbA0k.append(this.A00.friendlyName);
        sbA0k.append(" ");
        A00(sbA0k);
        return sbA0k.toString();
    }
}
