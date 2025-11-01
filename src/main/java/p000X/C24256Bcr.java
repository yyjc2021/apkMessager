package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Bcr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24256Bcr extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC60216UDy A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InterfaceC60216UDy interfaceC60216UDy = this.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(interfaceC60216UDy);
        Iterator<E> it = interfaceC60216UDy.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(C18N.A0a(((C186438pz) it.next()).A01));
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, C28u.CENTER, 1));
        return new C56822gc(this.A00, c29xA0d, this.A01, new C56812gb(null, arrayListA1R), null, null, null, null, 2, 0, false, false);
    }
}
