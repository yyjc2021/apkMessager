package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;

/* renamed from: X.GpU */
/* loaded from: classes7.dex */
public final class C35287GpU implements C45J {

    /* renamed from: $t */
    public final int f1902$t;
    public final Object A00;

    public C35287GpU(Object obj, int i) {
        this.f1902$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C45J
    public final void Buc() {
        String str;
        Integer num;
        switch (this.f1902$t) {
            case 0:
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                int i = C30604EVu.A0e;
                C34558GbV c34558GbV = c30604EVu.A05;
                str = "viewDataModel";
                if (c34558GbV != null) {
                    c34558GbV.A0u = true;
                    C30604EVu.A0C(c30604EVu);
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    if (c34558GbV2 != null) {
                        int i2 = c34558GbV2.A01;
                        int iA00 = AbstractC33026Fie.A00(C0RG.A0C);
                        String strValueOf = i2 == iA00 ? String.valueOf(c34558GbV2.A02) : c34558GbV2.A0b;
                        if (strValueOf == null) {
                            return;
                        }
                        if (i2 == iA00) {
                            num = C0RG.A0u;
                        } else if (i2 == AbstractC33026Fie.A00(C0RG.A01)) {
                            Integer num2 = c34558GbV2.A0V;
                            num = C0RG.A0j;
                            if (num2 != num) {
                                num = C0RG.A0Y;
                            }
                        } else {
                            num = c34558GbV2.A0V == C0RG.A0j ? C0RG.A0N : C0RG.A00;
                        }
                        c30604EVu.mFragmentManager.A1M(new C34550GbN(c30604EVu, 1), c30604EVu.getViewLifecycleOwner(), "realtime_request_key");
                        InterfaceC875145m interfaceC875145m = c30604EVu.A01;
                        if (interfaceC875145m == null) {
                            return;
                        }
                        C34558GbV c34558GbV3 = c30604EVu.A05;
                        if (c34558GbV3 != null) {
                            ThreadKey threadKey = c34558GbV3.A0O;
                            String strA07 = c34558GbV3.A07();
                            C34558GbV c34558GbV4 = c30604EVu.A05;
                            if (c34558GbV4 != null) {
                                ThreadSummary threadSummary = c34558GbV4.A0P;
                                ArrayList arrayListA0v = AnonymousClass001.A0v(c34558GbV4.A0m.values());
                                C34558GbV c34558GbV5 = c30604EVu.A05;
                                if (c34558GbV5 != null) {
                                    ArrayList arrayListA0v2 = AnonymousClass001.A0v(c34558GbV5.A0l.values());
                                    C34558GbV c34558GbV6 = c30604EVu.A05;
                                    if (c34558GbV6 != null) {
                                        AbstractC33027Fif.A00(interfaceC875145m, c34558GbV6.A0J, threadKey, threadSummary, num, strValueOf, strA07, arrayListA0v, arrayListA0v2, c34558GbV6.A0p);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                C30600EVo c30600EVo = (C30600EVo) this.A00;
                c30600EVo.A1X().A0C = true;
                C30600EVo.A05(c30600EVo, true);
                C30600EVo.A06(c30600EVo, false);
                return;
            case 2:
                F0B f0b = (F0B) this.A00;
                Fh4 fh4 = f0b.A0C;
                if (fh4 != null) {
                    FbUserSession fbUserSession = f0b.A01;
                    if (fbUserSession != null) {
                        fh4.A02(fbUserSession, "cm_search_tap");
                        return;
                    } else {
                        str = "fbUserSession";
                        break;
                    }
                } else {
                    return;
                }
            case 3:
                return;
            case 4:
                F2j f2j = (F2j) this.A00;
                GRi gRi = f2j.A06;
                gRi.A0g = true;
                gRi.A0i = false;
                gRi.A0j = false;
                F2j.A0B(f2j, f2j.A0C, true);
                return;
            case 5:
                F2m f2m = (F2m) this.A00;
                f2m.A0e = true;
                f2m.A0h = false;
                if (f2m.A0Y) {
                    GLJ glj = f2m.A0I;
                    glj.A08 = true;
                    GLJ.A00(glj);
                }
                F2m.A0N(f2m, f2m.A0P, true);
                return;
            case 6:
                ((C31984Ewo) this.A00).A17(true);
                return;
            case 7:
                ((InterfaceC36405HRf) this.A00).ARx();
                return;
            default:
                ((GQ0) this.A00).A0P.ARx();
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
