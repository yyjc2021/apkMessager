package p000X;

import com.facebook.proxygen.LigerHttpResponseHandler;

/* renamed from: X.FdD */
/* loaded from: classes7.dex */
public final class C32845FdD {
    public C1Ae A00;

    public final InterfaceC36390HQp A00(String str) {
        int i;
        Object objA0f;
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1338910485) {
            if (iHashCode == 96634189) {
                if (!str.equals(LigerHttpResponseHandler.DEFAULT_REASON)) {
                    return null;
                }
                objA0f = new C35188Gm2();
                return (InterfaceC36390HQp) objA0f;
            }
            if (iHashCode != 300911179 || !str.equals("marketplace")) {
                return null;
            }
            i = 99875;
        } else {
            if (!str.equals("dating")) {
                return null;
            }
            i = 99874;
        }
        objA0f = AbstractC93744aC.A0f(this.A00, i);
        return (InterfaceC36390HQp) objA0f;
    }
}
