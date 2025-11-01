package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class AMQ implements InterfaceC22149AgZ {
    public final ThreadKey A00;
    public final C21373AJy A01;
    public final FbUserSession A02;
    public final MigColorScheme A03;

    @NeverInline
    public AMQ(FbUserSession fbUserSession, ThreadKey threadKey, C21373AJy c21373AJy, MigColorScheme migColorScheme) {
        C18P.A1J(fbUserSession, migColorScheme);
        this.A02 = fbUserSession;
        this.A00 = threadKey;
        this.A03 = migColorScheme;
        this.A01 = c21373AJy;
    }

    @Override // p000X.InterfaceC22149AgZ
    public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C18O.A1M(fbUserSession, 0, interfaceC21908AcS);
        return new C1926796q(fbUserSession, AbstractC165607oQ.A0b(new C22549AnT(44, fbUserSession, interfaceC21908AcS, this)), this.A03);
    }

    @Override // p000X.InterfaceC22149AgZ
    public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, interfaceC21908AcS);
        if (!this.A01.BZY(interfaceC21908AcS, 0)) {
            return false;
        }
        C4A5 c4a5A03 = C1CO.A03();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        boolean zA1X = C18N.A1X(c4a5A03, 72342041132212385L);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C186258ph c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00);
        if (c186258ph == null) {
            return C18N.A1X(interfaceC90164IoA08, 36318990789327722L);
        }
        if ((c186258ph.A00 && !c186258ph.A01) || zA1X) {
            if (!(interfaceC164647mX instanceof C5W2)) {
                if ((interfaceC164647mX instanceof C5WZ) || (interfaceC164647mX instanceof C113955Wf)) {
                    try {
                        String str2 = C18N.A0D().getPackageManager().getPackageInfo("com.facebook.katana", 0).versionName;
                        if (str2 != null && (str = C18N.A1b(new C03L("\\.").A04(str2, 2), 0)[0]) != null) {
                            if (Integer.parseInt(str) <= 533 || !C18N.A1X(C1CO.A08(), 36318990789262185L)) {
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return zA0Q;
        }
        return false;
    }
}
