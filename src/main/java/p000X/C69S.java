package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import redex.C$StoreFenceHelper;

/* renamed from: X.69S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C69S implements InterfaceC163187k2 {
    public final FbUserSession A00;

    public C69S(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163187k2
    public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
        C24750yX.A0G(interfaceC165277nf, 0);
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC165277nf;
        C7GP c7gp = AbstractC93754aD.A01(abstractC187648sH) != 574464262 ? null : new C7GP(abstractC187648sH.A00);
        if (c7gp != null) {
            String strA00 = AbstractC44809L6o.A00(157);
            if (c7gp.A0A(strA00) == null || C18N.A1X(C1CO.A03(), 72343286672533292L)) {
                String strValueOf = String.valueOf(c7gp.A0A(strA00));
                String strValueOf2 = String.valueOf(c7gp.A0A("song_title"));
                String strValueOf3 = String.valueOf(c7gp.A0A("song_subtitle"));
                long jOptLong = c7gp.A00.optLong(TraceFieldType.StartTime);
                boolean zA0C = c7gp.A0C(ECE.A00(14));
                AbstractC187648sH abstractC187648sHA02 = c7gp.A02(C7GO.class, "cta_artist");
                String strA0A = abstractC187648sHA02 != null ? new C188558ug(abstractC187648sHA02.A00).A0A("action_url") : null;
                C18Q.A0W(strValueOf, strValueOf2, strValueOf3);
                C7pV c7pV = new C7pV();
                c7pV.A02 = strValueOf;
                c7pV.A04 = strValueOf2;
                c7pV.A03 = strValueOf3;
                c7pV.A00 = jOptLong;
                c7pV.A05 = zA0C;
                c7pV.A01 = strA0A;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7pV;
            }
        }
        return null;
    }
}
