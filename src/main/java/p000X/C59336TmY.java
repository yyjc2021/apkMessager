package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.TmY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59336TmY implements InterfaceC163277kB {
    public final /* synthetic */ TBK A00;

    public C59336TmY(TBK tbk) {
        this.A00 = tbk;
    }

    @Override // p000X.InterfaceC163277kB
    public Object DFb(Object[] objArr) {
        TBK tbk = this.A00;
        Object obj = objArr[1];
        String str = (String) objArr[2];
        if (str == null) {
            return obj;
        }
        C58381TCh c58381TCh = tbk.A00;
        TG1 tg1 = c58381TCh.A01;
        FbUserSession fbUserSession = c58381TCh.A00;
        C118455hk c118455hkA00 = AbstractC93754aD.A0P(tg1.A00, fbUserSession).A00(str, c58381TCh.A02, null);
        if (c118455hkA00 == null) {
            return null;
        }
        String str2 = c118455hkA00.A02;
        if (AbstractC57703Std.A00(str2)) {
            return null;
        }
        long j = c118455hkA00.A01;
        String str3 = c118455hkA00.A03;
        int i = c118455hkA00.A00;
        C57261Sjt c57261Sjt = new C57261Sjt();
        c57261Sjt.A01 = j;
        c57261Sjt.A02 = str2;
        c57261Sjt.A03 = str3;
        c57261Sjt.A00 = i;
        return c57261Sjt;
    }
}
