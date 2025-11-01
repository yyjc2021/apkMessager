package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared;

/* renamed from: X.7qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166757qm implements InterfaceC30162EAw {
    public final Context A00;
    public final FbUserSession A01;
    public final C34781ei A02;
    public final C166767qn A03;
    public final InterfaceC875945w A04;

    public C166757qm(Context context, FbUserSession fbUserSession, C34781ei c34781ei, InterfaceC875945w interfaceC875945w) {
        C24750yX.A0G(c34781ei, 2);
        this.A01 = fbUserSession;
        this.A02 = c34781ei;
        this.A00 = context;
        this.A04 = interfaceC875945w;
        this.A03 = (C166767qn) C1C7.A02(null, fbUserSession, 68006);
    }

    @Override // p000X.InterfaceC30162EAw
    public Float AMW() {
        return Float.valueOf(24.0f);
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
        return this.A03.A03(EnumC170477xf.A07) ? 2132026442 : 2132026443;
    }

    @Override // p000X.InterfaceC30162EAw
    public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        return ((C131016Ek) interfaceC21908AcS).A01.A01.A00(C170347xR.A03) != null && C18N.A1X(C1CO.A08(), 36325665160780482L);
    }

    @Override // p000X.InterfaceC30162EAw
    public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        boolean zA03 = this.A03.A03(EnumC170477xf.A07);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C170347xR c170347xR = (C170347xR) c131016Ek.A01.A01.A00(C170347xR.A03);
        if (c170347xR != null) {
            String str = c170347xR.A02;
            Context context = this.A00;
            String strA0t = C18N.A0t(context, 2132031164);
            BTO bto = c170347xR.A01;
            long j = c170347xR.A00;
            String strA0t2 = C18N.A0t(context, 2132031163);
            String strA07 = C6EI.A07(c131016Ek.A00);
            if (strA07 == null) {
                strA07 = "";
            }
            this.A04.Cjl(new OnPSIQueryResultShared(bto, strA0t, str, strA0t2, strA07, j, zA03, true));
        }
    }

    @Override // p000X.InterfaceC30162EAw
    public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ boolean D9B() {
        return true;
    }
}
