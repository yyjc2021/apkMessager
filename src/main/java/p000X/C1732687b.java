package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.87b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1732687b implements InterfaceC22149AgZ {
    public final FbUserSession A00;
    public final C4H5 A01;
    public final ThreadKey A02;
    public final MigColorScheme A03;

    public C1732687b(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, C4H5 c4h5) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(c4h5, 4);
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A03 = migColorScheme;
        this.A01 = c4h5;
    }

    @Override // p000X.InterfaceC22149AgZ
    public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C18O.A1M(fbUserSession, 0, interfaceC21908AcS);
        EnumC34141dR enumC34141dR = EnumC34141dR.A1j;
        C2JK c2jk = C2JK.SIZE_36;
        A7j a7j = new A7j(this, interfaceC21908AcS, 7);
        MigColorScheme migColorScheme = this.A03;
        C29Y c29y = C29X.A02;
        return new C83C(a7j, fbUserSession, enumC34141dR, c2jk, C61692qy.A01(C61672qw.A00(AbstractC165637oT.A0U(null, "", 0), C0RG.A0C, 0.0f, 1), C0RG.A01, "android.widget.Button", 0), migColorScheme, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // p000X.InterfaceC22149AgZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC21908AcS, 1);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (interfaceC164647mX instanceof C5WZ) {
            ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
            if (immutableList.size() == 1) {
                z = ((Photo) immutableList.get(0)).A0K ? false : true;
            }
        }
        boolean zA0B = C6EI.A09(interfaceC164647mX) ? C6EI.A0B(interfaceC164647mX) : true;
        if (z && zA0B) {
            C272118f.A01(67762);
            FbUserSession fbUserSession2 = this.A00;
            if (!C18N.A1X(C1CO.A08(), 36324380963395089L) || !C6EI.A0I(interfaceC21908AcS, ((FbUserSessionImpl) fbUserSession2).A02)) {
                C272118f.A01(67762);
                ThreadKey threadKey = this.A02;
                if ((threadKey.A1R() || threadKey.A16()) && C18N.A1X(C1CO.A08(), 36324634366924563L)) {
                    return true;
                }
            }
        }
        return false;
    }
}
