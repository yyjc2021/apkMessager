package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5DH */
/* loaded from: classes4.dex */
public final class C5DH implements InterfaceC163597ki {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.CharSequence] */
    @Override // p000X.InterfaceC163597ki
    public /* bridge */ /* synthetic */ C1GB AKj(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162287iU interfaceC162287iU, C5CG c5cg) {
        SpannableStringBuilder spannableStringBuilder;
        C5DI c5di = (C5DI) interfaceC162287iU;
        AbstractC93764aE.A0j(1, c41681s6, c5di, c5cg);
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA02 = C0CS.A02(contextA00, c5cg.A02);
        if (c5cg.A05) {
            InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(c5di.A01);
            interfaceC77103i2.A7c(spannableStringBuilder2, iA02);
            spannableStringBuilder = spannableStringBuilder2;
        } else {
            spannableStringBuilder = c5di.A01;
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2U();
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A36(false);
        c2imA05.A34(spannableStringBuilder);
        c2imA05.A2s(iA02);
        c2imA05.A2o(c5cg.A00);
        c2imA05.A2v(c5cg.A03);
        c2imA05.A2l(1);
        c2imA05.A2R();
        c2imA05.A2y(AbstractC109225Ar.A00(contextA00));
        anonymousClass273A00.A2P(c2imA05.A2N());
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(c45761zkA0O.A0A(EnumC34131dQ.A0x, c5di.A00));
        c49312FhA05.A0a(20.0f);
        c49312FhA05.A0p(20.0f);
        anonymousClass273A00.A2P(c49312FhA05.A2N());
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163597ki
    public Class BH9() {
        return C5DI.class;
    }
}
