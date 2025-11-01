package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.CwK */
/* loaded from: classes6.dex */
public final class C27505CwK {
    public final C273418w A01 = C273518x.A00(67668);
    public final C273418w A00 = C273318u.A00(81947);

    public final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, EnumC179428c2 enumC179428c2, C181488gO c181488gO) {
        Integer num;
        C476427v c476427v;
        Object die;
        C476427v c476427v2;
        boolean zA0Q = C24750yX.A0Q(0, enumC179428c2, c181488gO);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(c0x0, 4);
        int iOrdinal = enumC179428c2.ordinal();
        if (iOrdinal == 0) {
            Message message = c181488gO.A03;
            String str = message.A0F().A00;
            if (str == null || AbstractC18130li.A0Q(str)) {
                str = "\u1f44d";
            }
            ThreadKey threadKey = message.A0V;
            if (threadKey == null) {
                return;
            }
            ((D3m) C273418w.A0D(this.A00)).A01(context, c0x0, fbUserSession, threadKey, str);
            C476427v c476427v3 = (C476427v) C273418w.A0D(this.A01);
            num = C0RG.A0N;
            c476427v = c476427v3;
        } else if (iOrdinal == zA0Q) {
            C273418w.A0G(this.A00);
            D3m.A00(c0x0, fbUserSession, C9ZC.A04, null, null);
            C476427v c476427v4 = (C476427v) C273418w.A0D(this.A01);
            num = C0RG.A0Y;
            c476427v = c476427v4;
        } else if (iOrdinal == 2) {
            C273418w.A0D(this.A00);
            D3m.A00(c0x0, AbstractC93764aE.A08(context), C9ZC.A07, null, null);
            C476427v c476427v5 = (C476427v) C273418w.A0D(this.A01);
            num = C0RG.A0j;
            c476427v = c476427v5;
        } else {
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw C18N.A16();
                }
                C0M4 c0m4 = this.A01.A00;
                C476427v c476427v6 = (C476427v) c0m4.get();
                Integer num2 = C0RG.A1O;
                C24750yX.A0G(num2, zA0Q ? 1 : 0);
                AAS aas = new AAS();
                aas.A00 = num2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c476427v6.A03(aas);
                c476427v2 = (C476427v) c0m4.get();
                die = new DIE();
                c476427v2.A03(die);
            }
            C476427v c476427v7 = (C476427v) C273418w.A0D(this.A01);
            num = C0RG.A0u;
            c476427v = c476427v7;
        }
        C24750yX.A0G(num, zA0Q ? 1 : 0);
        AAS aas2 = new AAS();
        aas2.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v2 = c476427v;
        die = aas2;
        c476427v2.A03(die);
    }
}
