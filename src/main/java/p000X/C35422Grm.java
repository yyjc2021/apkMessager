package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Grm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35422Grm implements InterfaceC36306HNh {
    public Context A00;
    public FbUserSession A01;
    public G8U A02;
    public C41321rL A03;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r1 != 2) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r7 != 3) goto L9;
     */
    @Override // p000X.InterfaceC36306HNh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CSO(int i) throws Resources.NotFoundException {
        String strA0t;
        Integer num;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C41321rL c41321rL = this.A03;
        FbUserSession fbUserSession = this.A01;
        boolean zA0D = c41321rL.A0D(fbUserSession);
        int iA08 = C18N.A08(C1CO.A05(fbUserSession), 72625079476881145L);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (zA0D) {
                        if (iA08 != 1) {
                        }
                        C34421dv c34421dv = C34323GIe.A03;
                        strA0t = C18N.A0t(this.A00, 2132026067);
                        num = C0RG.A0j;
                    }
                    C34421dv c34421dv2 = C34323GIe.A03;
                    strA0t = C18N.A0t(this.A00, 2132026059);
                    num = C0RG.A0Y;
                }
            } else if (zA0D && iA08 == 1) {
                C34421dv c34421dv3 = C34323GIe.A03;
                strA0t = C18N.A0t(this.A00, 2132026064);
                num = C0RG.A0u;
            } else {
                C34421dv c34421dv4 = C34323GIe.A03;
                strA0t = C18N.A0t(this.A00, 2132026067);
                num = C0RG.A0j;
            }
            builderA0x.add((Object) new C34323GIe(num, strA0t, true));
        } else {
            C34421dv c34421dv5 = C34323GIe.A03;
            Context context = this.A00;
            builderA0x.add((Object) new C34323GIe(C0RG.A0N, C18N.A0t(context, 2132026069), true));
            builderA0x.addAll(AbstractC34392GLp.A00(context));
        }
        this.A02.A00(C1C4.A01(builderA0x), i);
    }
}
