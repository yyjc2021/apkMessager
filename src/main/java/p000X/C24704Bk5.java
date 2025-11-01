package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bk5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24704Bk5 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Note A02;
    public BS3 A03;
    public List A04;
    public List A05;
    public Function0 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        MigColorScheme migColorScheme;
        C1GB c1gbA2N;
        boolean zA1Z = AbstractC22360AkL.A1Z(c479229a);
        FbUserSession fbUserSession = this.A00;
        Object objA06 = AbstractC29061Hl.A06(fbUserSession, 83211);
        Object objA062 = AbstractC29061Hl.A06(fbUserSession, 83130);
        String strA08 = AbstractC480029j.A08(c479229a, C18N.A1X(AbstractC93734aB.A0o(fbUserSession, zA1Z ? 1 : 0), 72340576555374117L) ? 2132029261 : 2132029213);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165637oT.A0U(null, strA08, zA1Z ? 1 : 0), C29978E3t.A00(objA062, this, 34));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        List list = this.A05;
        if (list.isEmpty()) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            c41681s6 = c2h4A0V.A00;
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, zA1Z ? 1 : 0);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A02;
            migColorScheme = this.A01;
            AbstractC22353AkE.A1D(enumC34131dQ, c45761zkA0O, c49312FhA05, migColorScheme.B7S());
            AbstractC22356AkH.A1D(c49312FhA05);
            c49312FhA05.A2T(ImageView.ScaleType.FIT_END);
            c49312FhA05.A0G();
            AbstractC22360AkL.A1D(c49312FhA05, null, C0RG.A00, C29978E3t.A00(objA062, this, 35));
            c1gbA2N = c49312FhA05.A2N();
        } else {
            c41681s6 = c2h4A0V.A00;
            C56842ge c56842geA05 = C56832gd.A05(c41681s6);
            c56842geA05.A2T(fbUserSession);
            List list2 = this.A04;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((LightweightInteractions) it.next()).A00.A0n);
            }
            AbstractC22356AkH.A1M(c56842geA05, null, arrayListA1R);
            c56842geA05.A2R(24.0f);
            c56842geA05.A0r(6.0f);
            migColorScheme = this.A01;
            c56842geA05.A2U(migColorScheme);
            AbstractC22360AkL.A1D(c56842geA05, null, C0RG.A00, new C22667ApT(49, objA062, this, objA06));
            c1gbA2N = c56842geA05.A2N();
        }
        c2h4A0V.A00(c1gbA2N);
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, strA08, zA1Z ? 1 : 0);
        c2heA0f.A2p(migColorScheme);
        c2heA0f.A2o(C29T.A0A);
        c2heA0f.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0f);
        if (!list.isEmpty()) {
            c2h4A0V.A00(new C22662ApO(fbUserSession, list, zA1Z));
        }
        return C2H5.A0F(c41681s62, c2h4A0V, c29xA0P);
    }
}
