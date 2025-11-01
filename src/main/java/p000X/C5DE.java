package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5DE */
/* loaded from: classes4.dex */
public final class C5DE implements InterfaceC163597ki {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.CharSequence] */
    @Override // p000X.InterfaceC163597ki
    public /* bridge */ /* synthetic */ C1GB AKj(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162287iU interfaceC162287iU, C5CG c5cg) {
        SpannableStringBuilder spannableStringBuilder;
        C1083956z c1083956z = (C1083956z) interfaceC162287iU;
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c1083956z, 2);
        C24750yX.A0G(c5cg, 3);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        int iA02 = C0CS.A02(context, c5cg.A02);
        if (c5cg.A05) {
            InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(c1083956z.A00);
            interfaceC77103i2.A7c(spannableStringBuilder2, iA02);
            spannableStringBuilder = spannableStringBuilder2;
        } else {
            spannableStringBuilder = c1083956z.A00;
        }
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A36(false);
        c2imA05.A34(spannableStringBuilder);
        c2imA05.A2s(iA02);
        Integer num = c1083956z.A01;
        c2imA05.A2o(num != null ? num.intValue() : c5cg.A00);
        c2imA05.A2v(c5cg.A03);
        c2imA05.A2l(1);
        c2imA05.A2x(TextUtils.TruncateAt.END);
        c2imA05.A2y(AbstractC109225Ar.A00(context));
        return c2imA05.A2N();
    }

    @Override // p000X.InterfaceC163597ki
    public Class BH9() {
        return C1083956z.class;
    }
}
