package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.2f9 */
/* loaded from: classes2.dex */
public final class C56212f9 implements InterfaceC89954Hn, InterfaceC883149n {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    /* JADX WARN: Removed duplicated region for block: B:85:0x008b A[PHI: r7
      0x008b: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:83:0x0088, B:66:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(FbUserSession fbUserSession, String str, String str2, Map map) {
        String string;
        String string2;
        String str3;
        String str4;
        if (str == null && str2 == null) {
            return;
        }
        String string3 = (map == null || map.get("click_point") == null) ? "not inspected" : map.get("click_point").toString();
        if (map == null || map.get("thread_key") == null) {
            string = null;
            if (map == null) {
                string2 = null;
            }
            C56292fH c56292fH = (C56292fH) C1C7.A04(fbUserSession, 68365);
            str3 = this.A01;
            if (str3 != null || (str4 = this.A03) == null || str == null) {
                if (str2 == null) {
                    return;
                }
            } else {
                if (str2 == null) {
                    return;
                }
                String str5 = this.A00;
                if (str5 != null) {
                    if (str.equals(str3)) {
                        c56292fH.A01(str4, str2, string3, string, string2);
                    } else {
                        c56292fH.A01(str4, str3, str5, this.A04, this.A02);
                        c56292fH.A01(str, str2, string3, string, string2);
                    }
                    this.A01 = null;
                    this.A03 = null;
                    this.A00 = null;
                    this.A04 = null;
                    this.A02 = null;
                    return;
                }
            }
            if (str2.endsWith("module")) {
                if (str != null) {
                    c56292fH.A01(str, str2, string3, string, string2);
                    return;
                }
                return;
            } else {
                this.A03 = str;
                this.A01 = str2;
                this.A00 = string3;
                this.A04 = string;
                this.A02 = string2;
                return;
            }
        }
        string = map.get("thread_key").toString();
        if (map.get("server_thread_key") != null) {
            string2 = map.get("server_thread_key").toString();
        }
        C56292fH c56292fH2 = (C56292fH) C1C7.A04(fbUserSession, 68365);
        str3 = this.A01;
        if (str3 != null) {
            if (str2 == null) {
            }
        }
        if (str2.endsWith("module")) {
        }
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        A00(C1BN.A01(), c48442Bl.A05, c48442Bl.A03, c48442Bl.A05());
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "BugReportNavigationEventListener";
    }

    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        A00(C1BN.A06(interfaceC90234Iy), str, str2, map);
    }
}
