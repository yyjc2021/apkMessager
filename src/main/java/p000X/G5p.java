package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class G5p {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public G7g A05;
    public ThreadKey A06;
    public InterfaceC76223ei A07;
    public Integer A08;
    public Long A09;
    public String A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, G7g g7g, G5p g5p, String str, boolean z) {
        Long l;
        boolean z2;
        Context context = g5p.A01;
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 67855);
        Integer num = g5p.A08;
        if (((num == C0RG.A00 || num == C0RG.A0N) && (l = g5p.A09) != null && ((C52712Wn) C273418w.A0D(c273418wA00)).A00(57, l.longValue())) || num == C0RG.A0Y || num == C0RG.A0j) {
            z2 = true;
        } else {
            z2 = false;
            if (num == C0RG.A0u) {
            }
        }
        C1070651d c1070651d = (C1070651d) AbstractC29061Hl.A04(context, fbUserSession, 99116);
        C35649Gwy c35649Gwy = new C35649Gwy(g7g, g5p, str, 0, z);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651d, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA00 = AbstractC62092re.A00(c35649Gwy, c1070751eA07, "loadCommunitySearchResults");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new Gx1(c1070751eA07, c1070651d, str, iA00, z2), false), iA00);
    }
}
