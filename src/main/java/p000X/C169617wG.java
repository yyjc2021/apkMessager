package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.7wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169617wG implements InterfaceC22050Aem {
    public static final C169617wG A00 = new C169617wG();

    @Override // p000X.InterfaceC22050Aem
    public int CsF(Resources resources, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        int size;
        int i2;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(resources, 1);
        C24750yX.A0G(interfaceC164647mX, 2);
        C271818c c271818c = new C271818c(68538);
        if ((interfaceC164647mX instanceof C5WZ) || (interfaceC164647mX instanceof C6BU)) {
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            if (abstractC187088rA instanceof C5WZ) {
                C85Y c85y = C85Y.A00;
                ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                c271818c.get();
                size = c85y.A01(immutableList, ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72339421202744607L));
            } else {
                if (!(abstractC187088rA instanceof C6BU)) {
                    throw C18P.A0d(interfaceC164647mX, "Unsupported message type ", AnonymousClass001.A0k());
                }
                size = ((C7MC) interfaceC164647mX).A00.size();
            }
            c271818c.get();
            if (size >= C1514072p.A00(fbUserSession)) {
                i2 = C01882._name_removed__res_0x7f19000e;
            } else {
                c271818c.get();
                if (size >= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxU(C1DO.A0A, 72620896178798811L)) && !abstractC187088rA.A0F) {
                    i2 = C01882._name_removed__res_0x7f190039;
                }
            }
            return resources.getDimensionPixelSize(i2);
        }
        return 0;
    }
}
