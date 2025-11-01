package p000X;

import android.os.Message;
import java.lang.reflect.Method;

/* renamed from: X.Oyp */
/* loaded from: classes10.dex */
public final class C51720Oyp extends C0N1 {

    /* renamed from: $t */
    public final int f3108$t;
    public final Object A00;

    public C51720Oyp(Object obj, int i) {
        this.f3108$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0N1, p000X.C0LE
    public void A3d(Message message, C09970Np c09970Np, String str) {
        if (1 - this.f3108$t == 0 && "ActivityThread".equals(str)) {
            c09970Np.A00(message);
            try {
                if (AbstractC96574fi.A01 != null) {
                    if (AbstractC96574fi.A02() == AbstractC96574fi.A01) {
                        return;
                    }
                }
            } catch (IllegalAccessException unused) {
            }
            R4Z.A00((R4Z) this.A00);
        }
    }

    @Override // p000X.C0N1, p000X.C0LE
    public C03V AdB(C03F c03f, String str, Method method, Object[] objArr) {
        if (this.f3108$t != 0) {
            return null;
        }
        if ((str.equals(C18M.A00(816)) || str.equals("activity")) && method.getName().equals("sendTheiaEvent")) {
            return new C03V(null);
        }
        return null;
    }

    @Override // p000X.C0N1, p000X.C0LE
    public boolean CEw(Message message, C09970Np c09970Np, String str) {
        switch (this.f3108$t) {
            case 1:
                if (!"ActivityThread".equals(str)) {
                    return false;
                }
                int i = message.what;
                return i == 115 || i == 116 || i == 159;
            case 2:
                if ("queued-pending-work".equals(str)) {
                    AbstractC96574fi.A00().removeMessages(1);
                    try {
                        if (AbstractC96574fi.A01 != null) {
                            if (AbstractC96574fi.A02() == AbstractC96574fi.A01) {
                                return true;
                            }
                        }
                    } catch (IllegalAccessException unused) {
                    }
                    R4Z.A00((R4Z) this.A00);
                    return true;
                }
            default:
                return false;
        }
    }
}
