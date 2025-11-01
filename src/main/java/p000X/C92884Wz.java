package p000X;

import com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler;

/* renamed from: X.4Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92884Wz implements AnonymousClass119 {

    /* renamed from: $t */
    public final int f375$t;
    public final Object A00;

    public C92884Wz(Object obj, int i) {
        this.f375$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        C0NH c0nhA06;
        String str2;
        int i = this.f375$t;
        C24750yX.A0G(str, 0);
        switch (i) {
            case 0:
                c0nhA06 = C273418w.A06(((AutoComposeAuthorityIntentHandler) this.A00).A03);
                str2 = "AutoComposeIntentHandler";
                break;
            case 1:
                c0nhA06 = C273418w.A06(((C4VF) this.A00).A01);
                str2 = "CallIntentHandlerPermissionChecker";
                break;
            default:
                String str3 = ((C40174J3o) this.A00).A01;
                C24750yX.A0G(str3, 0);
                NjU.A00().DBI(str3, str);
                return;
        }
        c0nhA06.DBI(str2, str);
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        String strA0Z;
        C273418w c273418w;
        C0NH c0nhA00;
        switch (this.f375$t) {
            case 0:
                C24750yX.A0I(str, str2);
                strA0Z = AbstractC10760Rg.A0Z("AutoComposeIntentHandler:", str);
                c273418w = ((AutoComposeAuthorityIntentHandler) this.A00).A03;
                break;
            case 1:
                C24750yX.A0I(str, str2);
                strA0Z = AbstractC10760Rg.A0Z("CallIntentHandlerPermissionChecker:", str);
                c273418w = ((C4VF) this.A00).A01;
                break;
            default:
                C24750yX.A0I(str, str2);
                strA0Z = AbstractC10760Rg.A0k(((C40174J3o) this.A00).A01, ": ", str);
                C24750yX.A0G(strA0Z, 0);
                c0nhA00 = NjU.A00();
                c0nhA00.softReport(strA0Z, str2, th);
        }
        c0nhA00 = (C0NH) C273418w.A0D(c273418w);
        if (th == null) {
            c0nhA00.DBI(strA0Z, str2);
            return;
        }
        c0nhA00.softReport(strA0Z, str2, th);
    }
}
