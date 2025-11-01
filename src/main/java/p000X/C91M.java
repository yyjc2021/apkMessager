package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.91M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C91M extends ADH {

    /* renamed from: $t */
    public final int f619$t;
    public final Object A00;

    public C91M(Object obj, int i) {
        this.f619$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC21970AdT
    public void CZf() throws Resources.NotFoundException {
        InterfaceC78183kB interfaceC78183kBA00;
        InterfaceC78183kB interfaceC78183kBA002;
        switch (this.f619$t) {
            case 0:
                C8GI.A0E((C8GI) this.A00);
                break;
            case 1:
                C176258Ku c176258Ku = (C176258Ku) this.A00;
                FbUserSession fbUserSession = c176258Ku.A01;
                Context context = c176258Ku.A00;
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC29061Hl.A04(context, fbUserSession, 68177)).A01();
                InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                abstractC186988qxA01.A05(interfaceC881448s);
                if (((C40531pn) ((C49W) AbstractC29061Hl.A04(context, fbUserSession, 65713))).A0Q) {
                    C273418w.A0G(c176258Ku.A03);
                    interfaceC78183kBA00 = GS8.A00(fbUserSession);
                } else {
                    interfaceC78183kBA00 = ((C8LI) C273418w.A0D(c176258Ku.A02)).A02;
                }
                int iA01 = AnonymousClass001.A01(c176258Ku.A05.getValue());
                C21220ADb c21220ADb = new C21220ADb();
                c21220ADb.A01 = interfaceC78183kBA00;
                c21220ADb.A00 = iA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c176258Ku.A0a(c21220ADb);
                break;
            case 2:
                C176138Kc.A03((C176138Kc) this.A00);
                break;
            case 3:
                C8Kq c8Kq = (C8Kq) this.A00;
                if (((C40531pn) ((C49W) c8Kq.A03.A00.get())).A0Q) {
                    C273418w.A0G(c8Kq.A07);
                    interfaceC78183kBA002 = GS8.A00(c8Kq.A02);
                } else {
                    interfaceC78183kBA002 = ((C8LI) c8Kq.A06.A00.get()).A02;
                }
                c8Kq.A0a(new C91S(c8Kq.A01));
                if (interfaceC78183kBA002 != null && !c8Kq.A00) {
                    int dimensionPixelSize = ((Resources) c8Kq.A05.A00.get()).getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
                    ImmutableList immutableListBMX = interfaceC78183kBA002.BMX();
                    C24750yX.A0C(immutableListBMX);
                    if (!immutableListBMX.isEmpty() && interfaceC78183kBA002.B2h() > 0) {
                        ImmutableList immutableListBMH = interfaceC78183kBA002.BMH(dimensionPixelSize, dimensionPixelSize);
                        if (!immutableListBMH.isEmpty()) {
                            E e = interfaceC78183kBA002.BMX().get(0);
                            C24750yX.A0C(e);
                            C36552HYf c36552HYf = (C36552HYf) c8Kq.A04.A00.get();
                            E e2 = immutableListBMH.get(0);
                            C24750yX.A0C(e2);
                            c36552HYf.A00((Uri) e2, c8Kq.A02, (UserKey) e, new C186548qD(c8Kq, 43), new C186618qK(c8Kq, 27));
                            break;
                        }
                    }
                }
                break;
            default:
                ((C176238Kr) this.A00).A0b();
                break;
        }
    }
}
