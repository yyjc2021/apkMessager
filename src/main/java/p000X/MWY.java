package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public abstract class MWY {
    public InterfaceC50567OZc A00;

    public OY7 A00() {
        int i;
        C48164Mv3 c48164Mv3;
        FbUserSession fbUserSession;
        InterfaceC50567OZc interfaceC50567OZc;
        String str;
        if (!(this instanceof C46326Lwm)) {
            return null;
        }
        C46326Lwm c46326Lwm = (C46326Lwm) this;
        switch (c46326Lwm.f2775$t) {
            case 2:
                C46338Lwy c46338Lwy = (C46338Lwy) c46326Lwm.A00;
                c48164Mv3 = c46338Lwy.A00;
                fbUserSession = (FbUserSession) c46326Lwm.A01;
                interfaceC50567OZc = (InterfaceC50567OZc) c46326Lwm.A02;
                str = c46338Lwy.A03;
                return new C49679Nto(fbUserSession, interfaceC50567OZc, c48164Mv3, str);
            case 3:
            case 4:
            default:
                return null;
            case 5:
                C46336Lww c46336Lww = (C46336Lww) c46326Lwm.A00;
                c48164Mv3 = (C48164Mv3) c46336Lww.A05.get();
                fbUserSession = (FbUserSession) c46326Lwm.A01;
                interfaceC50567OZc = (InterfaceC50567OZc) c46326Lwm.A02;
                str = c46336Lww.A03;
                return new C49679Nto(fbUserSession, interfaceC50567OZc, c48164Mv3, str);
            case 6:
                i = 2;
                break;
            case 7:
                C46337Lwx c46337Lwx = (C46337Lwx) c46326Lwm.A00;
                c48164Mv3 = (C48164Mv3) c46337Lwx.A05.get();
                fbUserSession = (FbUserSession) c46326Lwm.A01;
                interfaceC50567OZc = (InterfaceC50567OZc) c46326Lwm.A02;
                str = c46337Lwx.A04;
                return new C49679Nto(fbUserSession, interfaceC50567OZc, c48164Mv3, str);
            case 8:
                i = 3;
                break;
            case 9:
                i = 4;
                break;
        }
        return new C49678Ntn(c46326Lwm, i);
    }
}
