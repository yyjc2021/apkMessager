package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gsb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35457Gsb implements InterfaceC36311HNm {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public AbstractC32578FQc A05;
    public InterfaceC36314HNp A06;
    public InterfaceC36404HRe A07;
    public InterfaceC12750aj A08;

    @Override // p000X.InterfaceC36311HNm
    public void BtP(String str) {
        if (str == null) {
            str = "";
        }
        InterfaceC36404HRe interfaceC36404HRe = this.A07;
        if (C24750yX.areEqual(interfaceC36404HRe.B0k().A0U, str)) {
            return;
        }
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A0U = str;
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
        C24750yX.areEqual(((C32941FfZ) this.A08.get()).A06, str);
    }
}
