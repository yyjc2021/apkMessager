package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Nps, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49519Nps implements InterfaceC75683dS {
    public double A00;
    public long A01;
    public final MediaResource A02;
    public final ArrayList A03;
    public final /* synthetic */ MWC A04;

    public C49519Nps(MWC mwc, MediaResource mediaResource) {
        this.A04 = mwc;
        this.A02 = mediaResource;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A03 = arrayListA0t;
        NNH nnh = mwc.A0D;
        FbUserSession fbUserSession = mwc.A01;
        C24750yX.A0G(fbUserSession, 0);
        arrayListA0t.add(new C49518Npr(fbUserSession, nnh));
        arrayListA0t.add(new C49517Npq(mwc.A0G));
    }

    @Override // p000X.InterfaceC75683dS
    public void CMt(long j, long j2) {
        Iterator itA0z = C18N.A0z(this.A03);
        while (itA0z.hasNext()) {
            ((InterfaceC75683dS) C18N.A0o(itA0z)).CMt(j, j2);
        }
        MWC mwc = this.A04;
        long jA00 = C273418w.A00(mwc.A05);
        if (jA00 - this.A01 >= 15 || j == j2) {
            double d = j / j2;
            if (d != this.A00) {
                this.A00 = d;
                this.A01 = jA00;
                AbstractC44813L6s.A0r(this.A02, mwc.A02, AbstractC93724aA.A00(34), d);
            }
        }
    }
}
