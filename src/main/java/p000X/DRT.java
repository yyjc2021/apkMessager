package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class DRT implements E8K {
    public final /* synthetic */ C27449CvI A00;
    public final /* synthetic */ C34297GHb A01;
    public final /* synthetic */ AnonymousClass644 A02;
    public final /* synthetic */ User A03;

    public DRT(C27449CvI c27449CvI, C34297GHb c34297GHb, AnonymousClass644 anonymousClass644, User user) {
        this.A01 = c34297GHb;
        this.A03 = user;
        this.A02 = anonymousClass644;
        this.A00 = c27449CvI;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x006a  */
    @Override // p000X.E8K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Buc() {
        FbUserSession fbUserSession;
        String str;
        User user = this.A03;
        MontageBucketPreview montageBucketPreviewA00 = C34297GHb.A00(this.A02, user);
        if (montageBucketPreviewA00 == null) {
            this.A00.A00(user);
            return;
        }
        C27449CvI c27449CvI = this.A00;
        long j = montageBucketPreviewA00.A03.A00;
        EVe eVe = c27449CvI.A00;
        EVe eVe2 = eVe.A0L.A00;
        if (eVe2.getContext() != null) {
            EnumC143056mU enumC143056mU = EnumC143056mU.A02;
            C145666r4 c145666r4 = eVe2.A07;
            if (c145666r4 == null) {
                str = "montageViewerFragmentLauncher";
            } else {
                FbUserSession fbUserSession2 = eVe2.A01;
                if (fbUserSession2 == null) {
                    str = "fbUserSession";
                } else {
                    C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession2, enumC143056mU);
                    c34365GKbA02.A0K = ImmutableList.m411of((Object) String.valueOf(j));
                    AbstractC30342EIz f1u = eVe2.A08;
                    if (f1u == null) {
                        f1u = new F1U(eVe2, 0);
                        eVe2.A08 = f1u;
                    }
                    c34365GKbA02.A09 = f1u;
                    c34365GKbA02.A02(eVe2.getChildFragmentManager());
                    C27569Cxn c27569Cxn = (C27569Cxn) C273418w.A0D(eVe.A0F);
                    fbUserSession = eVe.A01;
                    str = "fbUserSession";
                    if (fbUserSession != null) {
                        long jA06 = AbstractC22355AkG.A06(fbUserSession);
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27569Cxn.A00), "messenger_active_now_contact_click_event");
                        if (c62112rgA0A.isSampled()) {
                            C23263Azv c23263Azv = new C23263Azv();
                            AbstractC22360AkL.A14(C2KN.A01, c23263Azv);
                            c23263Azv.A01(EnumC131656Hr.A06, "entry_point");
                            B00 b00 = new B00();
                            b00.A06("id", Long.valueOf(jA06));
                            C23267Azz c23267Azz = new C23267Azz();
                            c23267Azz.A06("id", Long.valueOf(j));
                            C23265Azx c23265Azx = new C23265Azx();
                            AbstractC22352AkD.A1A(C2KS.A16, c23265Azx);
                            c23265Azx.A02(b00, "user");
                            AbstractC22363AkO.A1A(c23265Azx, c23267Azz, c23263Azv, c62112rgA0A, AbstractC76793hO.A00(44));
                            return;
                        }
                        return;
                    }
                }
            }
        } else {
            C27569Cxn c27569Cxn2 = (C27569Cxn) C273418w.A0D(eVe.A0F);
            fbUserSession = eVe.A01;
            str = "fbUserSession";
            if (fbUserSession != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
