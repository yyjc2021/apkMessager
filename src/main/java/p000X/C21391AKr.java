package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.AKr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21391AKr implements InterfaceC22050Aem {
    public int A00;
    public int A01;
    public InterfaceC22133AgJ A02;
    public boolean A03;

    @Override // p000X.InterfaceC22050Aem
    public int CsF(Resources resources, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C18P.A1I(resources, interfaceC164647mX);
        return C27L.A00(((this.A02.BWl(interfaceC164647mX) || this.A03) ? this.A00 : this.A01) * resources.getDisplayMetrics().density);
    }
}
