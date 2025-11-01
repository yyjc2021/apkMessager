package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AKs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21392AKs implements InterfaceC22050Aem {
    public final FbUserSession A00;
    public final C0K4 A01;

    @NeverInline
    public C21392AKs(FbUserSession fbUserSession, C0K4 c0k4) {
        C18P.A1I(fbUserSession, c0k4);
        this.A00 = fbUserSession;
        this.A01 = c0k4;
    }

    @Override // p000X.InterfaceC22050Aem
    public int CsF(Resources resources, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(resources, 1);
        if (interfaceC21908AcS == null || ((InterfaceC22135AgL) this.A01.getValue()).B7Q(interfaceC21908AcS) == null) {
            return 0;
        }
        return resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
    }
}
