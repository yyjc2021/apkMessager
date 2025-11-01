package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AKm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21386AKm implements InterfaceC22237AiH {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadKey A03;
    public C201049gH A04;
    public C6Ed A05;
    public InterfaceC164647mX A06;

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22237AiH
    public int B2p(Context context, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
        AbstractC93764aE.A13(context, interfaceC164647mX, interfaceC22182AhB);
        return BZD() ? interfaceC22182AhB.B2n(context) : this.A05.A00 == C0RG.A0Y ? interfaceC22182AhB.B2q(context) : interfaceC22182AhB.B2v(context);
    }

    @Override // p000X.InterfaceC22237AiH
    public CharSequence B2u(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        Context context;
        int i;
        int iIntValue = this.A05.A00.intValue();
        if (iIntValue == 2) {
            context = this.A00;
            i = 2132032755;
        } else if (iIntValue == 3) {
            context = this.A00;
            i = 2132032756;
        } else {
            if (iIntValue != 1) {
                if (iIntValue != 4) {
                    return "";
                }
                Context context2 = this.A00;
                return AbstractC10760Rg.A0k(context2.getString(2132034669), " \u00b7 ", context2.getString(2132034670));
            }
            context = this.A00;
            i = 2132034666;
        }
        return C18N.A0t(context, i);
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        return AbstractC165627oS.A11(interfaceC21908AcS).A01.A06;
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BZD() {
        Integer num = this.A05.A00;
        return num == C0RG.A0N || num == C0RG.A0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // p000X.InterfaceC22237AiH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CF9(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        Integer num;
        Integer num2;
        C24750yX.A0G(fbUserSession, 0);
        Integer num3 = this.A05.A00;
        int iIntValue = num3.intValue();
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                num = C0RG.A0j;
            }
            C201049gH c201049gH = this.A04;
            InterfaceC164647mX interfaceC164647mX = this.A06;
            num2 = C0RG.A0N;
            if (num3 == num2) {
                num2 = C0RG.A0C;
            }
            c201049gH.A00(interfaceC164647mX, num2);
        }
        num = C0RG.A15;
        C273418w.A0G(this.A02);
        A2F.A00(fbUserSession, this.A03, num);
        C201049gH c201049gH2 = this.A04;
        InterfaceC164647mX interfaceC164647mX2 = this.A06;
        num2 = C0RG.A0N;
        if (num3 == num2) {
        }
        c201049gH2.A00(interfaceC164647mX2, num2);
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ void CFA(InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
        C187078r9.A00(c187078r9);
    }
}
