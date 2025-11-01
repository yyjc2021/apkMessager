package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.GtX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35508GtX implements InterfaceC93394Yz {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public DialogC39082Ift A03;
    public C0M4 A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public ThreadSummary A09;
    public AbstractC32953Ffv A0A;
    public C34413GQe A0B;
    public C1722582r A0C;
    public MigColorScheme A0D;

    public void A00(boolean z) {
        C209069wg c209069wg;
        EnumC34141dR enumC34141dR;
        ArrayList arrayListA00 = C1722582r.A00(this.A02, this.A09);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            UserKey userKey = C18N.A0Z(it).A0n;
            C24750yX.A0C(userKey);
            arrayListA0t.add(userKey);
        }
        Context context = this.A00;
        C34413GQe c34413GQe = this.A0B;
        String strA03 = c34413GQe.A03(arrayListA00);
        String strA02 = c34413GQe.A02(arrayListA00);
        ThreadSummary threadSummary = this.A09;
        long j = threadSummary.A0i.A04;
        ImmutableList.Builder builder = ImmutableList.builder();
        C209069wg c209069wg2 = new C209069wg();
        c209069wg2.A01 = Gv5.A03(this, 101);
        C34413GQe c34413GQe2 = this.A0B;
        c209069wg2.A00(AbstractC22353AkE.A0v(c34413GQe2.A00, c34413GQe2.A02 ? 2132019322 : 2132019314));
        c209069wg2.A00 = EnumC34141dR.A2G;
        builder.add((Object) new C209369xS(c209069wg2));
        C209069wg c209069wg3 = new C209069wg();
        c209069wg3.A01 = new C35574Gub(this, arrayListA00, j);
        c209069wg3.A00(c34413GQe2.A01(arrayListA00.size()));
        c209069wg3.A00 = EnumC34141dR.A2P;
        builder.add((Object) new C209369xS(c209069wg3));
        FbUserSession fbUserSession = this.A02;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04 && C5T5.A04(threadSummary, fbUserSessionImpl.A00)) {
            C0M4 c0m4 = this.A04;
            C5TE c5te = (C5TE) c0m4.get();
            Context context2 = this.A00;
            boolean z2 = true;
            if (c5te.A02(context2, fbUserSession, threadSummary, null, null).A00(28)) {
                c209069wg = new C209069wg();
                c209069wg.A01 = Gv5.A03(this, 102);
                c209069wg.A00(AbstractC22353AkE.A0v(c34413GQe2.A00, c34413GQe2.A02 ? 2132019321 : 2132019312));
                enumC34141dR = EnumC34141dR.A1z;
            } else if (ECH.A0Q(this.A07).A0D(threadSummary) || !((C5TE) c0m4.get()).A02(context2, fbUserSession, threadSummary, null, null).A00(19)) {
                c209069wg = new C209069wg();
                c209069wg.A01 = Gv5.A03(this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                c209069wg.A00(C18N.A0t(c34413GQe2.A00, 2132023199));
                c209069wg.A00 = EnumC34141dR.A14;
                z2 = false;
                c209069wg.A03 = z2;
                builder.add((Object) new C209369xS(c209069wg));
            } else {
                c209069wg = new C209069wg();
                c209069wg.A01 = Gv5.A03(this, 103);
                c209069wg.A00(C18N.A0t(c34413GQe2.A00, 2132019313));
                enumC34141dR = EnumC34141dR.A0U;
            }
            c209069wg.A00 = enumC34141dR;
            c209069wg.A03 = z2;
            builder.add((Object) new C209369xS(c209069wg));
        }
        DialogC39082Ift dialogC39082IftA00 = AbstractC26499CeY.A00(context, this.A0D, C1C4.A01(builder), strA03, strA02, arrayListA0t, z);
        this.A03 = dialogC39082IftA00;
        C24750yX.A0F(dialogC39082IftA00);
        dialogC39082IftA00.setOnCancelListener(new GTI(this, 9));
        C1722582r c1722582r = this.A0C;
        C35508GtX c35508GtX = c1722582r.A03;
        C24750yX.A0F(c35508GtX);
        DialogC39082Ift dialogC39082Ift = c35508GtX.A03;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.show();
        }
        GLQ glq = c1722582r.A02;
        C24750yX.A0F(glq);
        glq.A03();
    }

    @Override // p000X.InterfaceC93394Yz
    public void dismiss() {
        DialogC39082Ift dialogC39082Ift = this.A03;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.dismiss();
        }
    }
}
