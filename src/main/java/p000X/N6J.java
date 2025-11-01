package p000X;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N6J {
    /* JADX WARN: Removed duplicated region for block: B:96:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static N3N A00(Context context, AbstractC46711MMr abstractC46711MMr, MRB mrb, String str, String str2) {
        Either eitherA00;
        NDE nde;
        C4MP c4mp = (C4MP) AbstractC272018e.A05(770);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        AbstractC272018e.A0F(c4mp);
        try {
            N3N n3n = new N3N();
            n3n.A0E = false;
            if (str2 == null) {
                if (str != null) {
                    eitherA00 = Either.A00(str);
                    n3n.A03 = eitherA00;
                    synchronized (NDE.class) {
                    }
                }
                throw AnonymousClass001.A0L("Either one of configEnum or flowName must be provided and not both");
            }
            if (str == null) {
                eitherA00 = new Either();
                eitherA00.A00 = null;
                eitherA00.A01 = str2;
                eitherA00.A02 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                n3n.A03 = eitherA00;
                synchronized (NDE.class) {
                    try {
                        nde = NDE.A02;
                        if (nde == null) {
                            nde = new NDE();
                            NDE.A02 = nde;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n3n.A0A = nde;
                n3n.A09 = abstractC46711MMr;
                n3n.A0B = mrb;
                n3n.A06 = C271818c.A00(132678);
                n3n.A08 = ECK.A0N();
                n3n.A02 = fbUserSessionA0N;
                n3n.A07 = ECF.A0U(context, 114764);
                n3n.A01 = context;
                Dialog dialog = new Dialog(context);
                dialog.setCancelable(false);
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawableResource(R.color.transparent);
                }
                n3n.A00 = dialog;
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(n3n.A01);
                c37893HzjA0T.A0C(false);
                c37893HzjA0T.A02(2132023194);
                c37893HzjA0T.A05(new NQZ(fbUserSessionA0N, n3n, 10), 2132034698);
                n3n.A04 = DialogInterfaceOnClickListenerC48749NQv.A00(c37893HzjA0T, n3n, 64, 2132021593);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return n3n;
            }
            throw AnonymousClass001.A0L("Either one of configEnum or flowName must be provided and not both");
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
