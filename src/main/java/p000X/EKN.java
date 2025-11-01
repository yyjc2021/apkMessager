package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class EKN {
    public EHW A00;
    public final C30300EHf A01;
    public final FbUserSession A02;

    public EKN(FbUserSession fbUserSession, C30300EHf c30300EHf) {
        this.A02 = fbUserSession;
        this.A01 = c30300EHf;
        if (c30300EHf != null) {
            this.A00 = c30300EHf.A01;
        }
    }

    public void A00(boolean z) {
        C30281EGj c30281EGj;
        C30300EHf c30300EHf = this.A01;
        if (c30300EHf == null || (c30281EGj = c30300EHf.A00) == null) {
            return;
        }
        C30317EHx c30317EHxA00 = C30281EGj.A00(c30281EGj);
        EnumC30323EIe enumC30323EIe = EnumC30323EIe.A0q;
        if (z) {
            c30317EHxA00.A02(enumC30323EIe);
        } else {
            c30317EHxA00.A01(enumC30323EIe);
        }
    }
}
