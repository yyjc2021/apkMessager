package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.3s2 */
/* loaded from: classes3.dex */
public final class C82423s2 implements InterfaceC76163eb {
    @Override // p000X.InterfaceC76163eb
    public Integer AoW() {
        return C0RG.A08;
    }

    @Override // p000X.InterfaceC76163eb
    public double AoX(FbUserSession fbUserSession, String str, String... strArr) {
        String str2 = (strArr == null || strArr.length <= 0) ? null : strArr[0];
        C30345EJc c30345EJc = (C30345EJc) C1C7.A04(fbUserSession, 98512);
        if (c30345EJc == null || str2 == null) {
            return 0.0d;
        }
        Map map = c30345EJc.A00;
        return (map.get(str2) == null || !((C0SN) map.get(str2)).contains(str)) ? 0.0d : 1.0d;
    }
}
