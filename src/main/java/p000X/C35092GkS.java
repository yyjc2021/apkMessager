package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.GkS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35092GkS implements InterfaceC75793dd {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C27746D2h A03;
    public final /* synthetic */ C144716pH A04;
    public final /* synthetic */ E81 A05;
    public final /* synthetic */ DAU A06;
    public final /* synthetic */ C1CQ A07;
    public final /* synthetic */ C34218GDb A08;
    public final /* synthetic */ C5W0 A09;
    public final /* synthetic */ boolean A0A;

    public C35092GkS(Context context, C0X0 c0x0, FbUserSession fbUserSession, C27746D2h c27746D2h, C144716pH c144716pH, E81 e81, DAU dau, C1CQ c1cq, C34218GDb c34218GDb, C5W0 c5w0, boolean z) {
        this.A07 = c1cq;
        this.A08 = c34218GDb;
        this.A02 = fbUserSession;
        this.A03 = c27746D2h;
        this.A06 = dau;
        this.A00 = context;
        this.A05 = e81;
        this.A0A = z;
        this.A01 = c0x0;
        this.A09 = c5w0;
        this.A04 = c144716pH;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        C1CQ c1cq;
        if (user == null || (c1cq = this.A07) == null) {
            return;
        }
        int iOrdinal = c1cq.ordinal();
        if (iOrdinal == 5) {
            C34218GDb c34218GDb = this.A08;
            FbUserSession fbUserSession = this.A02;
            c34218GDb.A01(fbUserSession, "ADD_FRIEND");
            C35250Goj c35250Goj = new C35250Goj(this.A04, 2);
            boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36321408848381483L);
            DAU dau = this.A06;
            Context context = this.A00;
            E81 e81 = this.A05;
            C2KN c2kn = C2KN.A0W;
            C2KO c2ko = C2KO.A1H;
            boolean z = this.A0A;
            if (zA1X) {
                dau.A05(context, c2kn, c2ko, fbUserSession, e81, null, c35250Goj, user, "MESSENGER_THREADVIEW", z);
                return;
            } else {
                dau.A07(context, c2kn, c2ko, fbUserSession, null, c35250Goj, user, "MESSENGER_THREADVIEW", z);
                return;
            }
        }
        if (iOrdinal != 4) {
            if (iOrdinal == 3) {
                C34218GDb c34218GDb2 = this.A08;
                FbUserSession fbUserSession2 = this.A02;
                c34218GDb2.A01(fbUserSession2, "RESPOND_FRIEND");
                this.A06.A08(this.A01, Pj5.A03, C2KN.A0W, C2KO.A1H, fbUserSession2, null, new C35250Goj(this.A04, 0), user, c34218GDb2, this.A0A);
                return;
            }
            if (iOrdinal == 2) {
                C27791Ba.A02(this.A00, 100128);
                this.A06.A09(this.A01, C2KN.A0W, C2KO.A1H, this.A02, null, AbstractC93734aB.A09(this.A09.A06), this.A0A);
                return;
            }
            return;
        }
        C35250Goj c35250Goj2 = new C35250Goj(this.A04, 1);
        FbUserSession fbUserSession3 = this.A02;
        boolean zA1X2 = C18N.A1X(C1CO.A0A(fbUserSession3), 36321408848381483L);
        DAU dau2 = this.A06;
        Context context2 = this.A00;
        E81 e812 = this.A05;
        C2KN c2kn2 = C2KN.A0W;
        C2KO c2ko2 = C2KO.A1H;
        boolean z2 = this.A0A;
        if (zA1X2) {
            dau2.A04(context2, c2kn2, c2ko2, fbUserSession3, e812, null, c35250Goj2, user, "MESSENGER_THREADVIEW", z2);
        } else {
            dau2.A06(context2, c2kn2, c2ko2, fbUserSession3, null, c35250Goj2, user, "MESSENGER_THREADVIEW", z2);
        }
    }
}
