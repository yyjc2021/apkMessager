package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AKn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21387AKn implements InterfaceC22237AiH {
    public final Context A00;

    public C21387AKn(Context context) {
        this.A00 = context;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ int B2p(Context context, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
        return AbstractC188538ue.A00(context, this, interfaceC22182AhB, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22237AiH
    public CharSequence B2u(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        C6Ef c6Ef;
        Context context;
        int i;
        C24750yX.A0G(interfaceC21908AcS, 1);
        C6Ee c6Ee = (C6Ee) ((C131016Ek) interfaceC21908AcS).A01.A01.A00(C6Ee.A01);
        if (c6Ee == null || (c6Ef = c6Ee.A00) == null) {
            return "";
        }
        int iOrdinal = c6Ef.ordinal();
        if (iOrdinal == 1) {
            context = this.A00;
            i = 2132021814;
        } else {
            if (iOrdinal != 2) {
                return "";
            }
            context = this.A00;
            i = 2132021815;
        }
        return C18N.A0t(context, i);
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C6Ef c6Ef;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C6Ee c6Ee = (C6Ee) ((C131016Ek) interfaceC21908AcS).A01.A01.A00(C6Ee.A01);
        return (c6Ee == null || (c6Ef = c6Ee.A00) == null || c6Ef == C6Ef.A04) ? false : true;
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BZD() {
        return true;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ void CF9(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ void CFA(InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
        C187078r9.A00(c187078r9);
    }
}
