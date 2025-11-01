package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gpo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35306Gpo implements E87 {
    public final /* synthetic */ C30229EEa A00;

    public C35306Gpo(C30229EEa c30229EEa) {
        this.A00 = c30229EEa;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        r0 = p000X.C0RG.A0N;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.E87
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C5d(int i) throws Resources.NotFoundException {
        C35423Grn c35423Grn;
        C30229EEa c30229EEa = this.A00;
        C31770EsN c31770EsN = c30229EEa.A0P;
        if (c31770EsN != null) {
            c31770EsN.A00 = i;
        }
        C32788Fbp c32788Fbp = c30229EEa.A0X;
        if (c32788Fbp != null) {
            C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0G(c41321rLA0R, 1);
            int iIntValue = c32788Fbp.A05.intValue();
            Integer num = iIntValue != 0 ? iIntValue != 1 ? C0RG.A00 : C0RG.A00 : i == 0 ? C0RG.A01 : C0RG.A0C;
            c32788Fbp.A05 = num;
            int iIntValue2 = num.intValue();
            if (iIntValue2 == 0) {
                G8U g8u = c32788Fbp.A02;
                Context context = c32788Fbp.A00;
                C24750yX.A0H(g8u, 1, context);
                C35423Grn c35423Grn2 = new C35423Grn();
                c35423Grn2.A02 = g8u;
                c35423Grn2.A00 = context;
                c35423Grn2.A03 = c41321rLA0R;
                c35423Grn2.A01 = fbUserSession;
                c35423Grn = c35423Grn2;
            } else {
                if (iIntValue2 != 1 && iIntValue2 == 3) {
                    G8U g8u2 = c32788Fbp.A02;
                    Context context2 = c32788Fbp.A00;
                    C24750yX.A0H(g8u2, 1, context2);
                    C35421Grl c35421Grl = new C35421Grl();
                    c35421Grl.A01 = g8u2;
                    c35421Grl.A00 = context2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32788Fbp.A04 = c35421Grl;
                    c35421Grl.CSO(i);
                    return;
                }
                G8U g8u3 = c32788Fbp.A02;
                Context context3 = c32788Fbp.A00;
                C24750yX.A0H(g8u3, 1, context3);
                C35422Grm c35422Grm = new C35422Grm();
                c35422Grm.A02 = g8u3;
                c35422Grm.A00 = context3;
                c35422Grm.A03 = c41321rLA0R;
                c35422Grm.A01 = fbUserSession;
                c35423Grn = c35422Grm;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C35423Grn c35423Grn3 = c35423Grn;
            c32788Fbp.A04 = c35423Grn3;
            c35423Grn3.CSO(i);
        }
    }
}
