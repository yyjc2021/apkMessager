package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bq1 */
/* loaded from: classes6.dex */
public final class C25072Bq1 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Note A03;
    public BS3 A04;
    public List A05;
    public Function1 A06;
    public Function1 A07;

    public static final EnumC53342Zk A05(EnumC51172Oe enumC51172Oe) {
        int iOrdinal = enumC51172Oe.ordinal();
        return iOrdinal != 15 ? iOrdinal != 0 ? EnumC53342Zk.A03 : EnumC53342Zk.A0G : EnumC53342Zk.A0H;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c120995n2;
        C24750yX.A0G(c479229a, 0);
        Object objA05 = AbstractC272018e.A05(68418);
        C41681s6 c41681s6 = c479229a.A06;
        float f = AbstractC22358AkJ.A0J(c41681s6).heightPixels;
        float f2 = 100.0f - ((this.A00 * 100.0f) / f);
        Object objA06 = AbstractC29061Hl.A06(this.A01, 16670);
        float f3 = (f / 2.0f) + (r3 / 2);
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "interactions_list_animation");
        AbstractC165607oQ.A1R(c51932RwA0L, 180);
        c51932RwA0L.A01(f3);
        c51932RwA0L.A02(f3);
        AbstractC22352AkD.A1L(c51932RwA0L);
        AbstractC165607oQ.A1R(c51932RwA0L, 180);
        AbstractC22358AkJ.A1J(c51932RwA0L);
        C2S1.A00(c479229a, c51932RwA0L);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0j;
        C29X c29xA0b = AbstractC22362AkN.A0b(AbstractC165627oS.A0X(c41681s6, AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, f2, 0)), EnumC51922Rv.LOCAL, "interactions_list_animation"), EnumC49692Gu.A04, num, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132029255);
        MigColorScheme migColorScheme = this.A02;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2b();
        c2heA05.A2V();
        c2heA05.A2g(1);
        c2heA05.A0w(16.0f);
        c2heA05.A0r(8.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        List list = this.A05;
        if (list.isEmpty()) {
            C2HE c2heA052 = C2H9.A05(c41681s62, 0);
            AbstractC165607oQ.A1S(c2heA052, c2h4A0V, 2132029254);
            c2heA052.A2p(migColorScheme);
            c2heA052.A2W();
            c2heA052.A2V();
            c2heA052.A2g(1);
            c2heA052.A0w(16.0f);
            c2heA052.A0r(8.0f);
            c120995n2 = c2heA052.A2N();
        } else {
            C29X c29xA01 = C61692qy.A01(null, C0RG.A08, "note_reactions_list", 2);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            AnonymousClass655.A02(anonymousClass655A0Y, AbstractC16250gj.A1J(list), C22663ApP.A01(this, 21), new C22608AoS(30, objA06, this, objA05));
            c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA01, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        }
        return AbstractC165607oQ.A0Y(c120995n2, c41681s6, c2h4A0V, c29xA0b);
    }
}
