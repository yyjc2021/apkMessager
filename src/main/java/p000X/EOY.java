package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class EOY extends AbstractC57294Skh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC36325HOa A01;
    public final /* synthetic */ C78273kL A02;

    public EOY(FbUserSession fbUserSession, InterfaceC36325HOa interfaceC36325HOa, C78273kL c78273kL) {
        this.A01 = interfaceC36325HOa;
        this.A02 = c78273kL;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // p000X.AbstractC57294Skh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(int i, CharSequence charSequence) throws Throwable {
        C48701NLn c48701NLn;
        C24750yX.A0G(charSequence, 1);
        if (i != 10 && i != 1 && i != 11) {
            if (i != 13) {
            }
            c48701NLn = this.A02.A01;
            if (c48701NLn != null) {
                c48701NLn.A01();
            }
            this.A01.C3C(i, charSequence.toString());
        }
        this.A01.C3C(i, charSequence.toString());
        C78273kL c78273kL = this.A02;
        ((GDC) C273418w.A0D(c78273kL.A03)).A02(C18N.A0l(i), (String) charSequence, c78273kL.A00, C273418w.A01(c78273kL.A07), false, c78273kL.A02);
        if (i != 7) {
            return;
        }
        c48701NLn = this.A02.A01;
        if (c48701NLn != null) {
        }
        this.A01.C3C(i, charSequence.toString());
    }

    @Override // p000X.AbstractC57294Skh
    public void A02(C57118Sel c57118Sel) {
        C78273kL c78273kL = this.A02;
        ((GDC) C273418w.A0D(c78273kL.A03)).A02(null, null, c78273kL.A00, C273418w.A01(c78273kL.A07), true, c78273kL.A02);
        C0M4 c0m4 = c78273kL.A05.A00;
        ((C461120t) c0m4.get()).A07.set(true);
        ((C461120t) c0m4.get()).A01();
        this.A01.onSuccess();
    }
}
