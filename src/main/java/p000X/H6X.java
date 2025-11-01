package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class H6X implements C2YB {
    public FbUserSession A00;
    public ThreadKey A01;
    public FVp A02;
    public MigColorScheme A03;

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        CJ8 cj8;
        C5D0 c5d0A00;
        int iB7P;
        C31788EtO c31788EtO = (C31788EtO) obj;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c31788EtO);
        GCK gckA12 = AbstractC22355AkG.A0H(634).A12(this.A01);
        DAl dAl = new DAl();
        dAl.A00 = 0L;
        dAl.A07 = this.A03;
        String str = c31788EtO.A06;
        dAl.A08(str);
        Integer num = c31788EtO.A03;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            cj8 = CJ8.REGULAR;
        } else {
            if (iIntValue != zA0Q) {
                throw C18N.A16();
            }
            cj8 = CJ8.DESTRUCTIVE;
        }
        dAl.A06 = cj8;
        boolean z = c31788EtO.A08;
        String str2 = c31788EtO.A05;
        dAl.A02 = z ? AbstractC22743Aqr.A00(str2) : AnonymousClass570.A00(str2);
        C35586Gun c35586Gun = new C35586Gun(3, c41681s6, gckA12, this, c31788EtO);
        if (str2 == null) {
            str2 = "";
        }
        dAl.A06(new C57A(null, c35586Gun, null, AbstractC10760Rg.A0b(str, str2, ' '), null, "android.widget.Button", 0, false, false));
        C4F8 c4f8 = c31788EtO.A01;
        if (c4f8 instanceof C2ZU) {
            EnumC34131dQ enumC34131dQ = ((C2ZU) c4f8).A00;
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            int iIntValue2 = num.intValue();
            if (iIntValue2 == 0) {
                iB7P = this.A03.B7P();
            } else {
                if (iIntValue2 != zA0Q) {
                    throw C18N.A16();
                }
                iB7P = this.A03.Ajl();
            }
            Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, iB7P);
            C24750yX.A0F(drawableA0A);
            c5d0A00 = C158027b5.A00(drawableA0A, c41681s6.A0P(2132026330), iB7P, 0);
        } else {
            c5d0A00 = null;
        }
        dAl.A03 = c5d0A00;
        InterfaceC163557ke interfaceC163557keA05 = dAl.A05();
        C24750yX.A0C(interfaceC163557keA05);
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(interfaceC163557keA05);
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(c58hA05, null, C0RG.A00, new C22428AlS(4, c41681s6, gckA12, c31788EtO, this));
        return c58hA05.A2N();
    }
}
