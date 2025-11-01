package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.G9h */
/* loaded from: classes7.dex */
public final class C34147G9h {
    public final HTL A01 = AbstractC22355AkG.A0H(591);
    public final Context A00 = C18N.A0D();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.Gq4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.F3U] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.Gpw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.Gq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableMap A00(FbUserSession fbUserSession, C2B8 c2b8, GDU gdu) {
        Object c35322Gq4;
        EL0 el0;
        HQE hqe;
        ImmutableSet immutableSetA08;
        String str;
        AbstractC93754aD.A1L(c2b8, fbUserSession);
        ImmutableList immutableList = gdu.A00;
        C24750yX.A0C(immutableList);
        ImmutableMap.Builder builderA15 = ECF.A15();
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            GCF gcf = (GCF) immutableList.get(i);
            ClientDataSourceIdentifier clientDataSourceIdentifier = gcf.A00;
            AbstractC33308FnO abstractC33308FnO = AbstractC33308FnO.$redex_init_class;
            boolean zA1Z = false;
            switch (clientDataSourceIdentifier.ordinal()) {
                case 2:
                    AbstractC272018e.A05(164287);
                    HQE c35359Gqg = new C35359Gqg(this.A00, fbUserSession, c2b8);
                    el0 = EL0.A0L;
                    hqe = c35359Gqg;
                    F3N f3n = new F3N();
                    f3n.A00 = fbUserSession;
                    f3n.A01 = el0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(hqe, 1);
                    c35322Gq4 = new C35314Gpw();
                    c35322Gq4.A01 = hqe;
                    c35322Gq4.A00 = f3n;
                    c35322Gq4.A02 = AbstractC10760Rg.A0a("SynchronousDataSourceListTransformerWrapper wrapping {", hqe.getFriendlyName(), '}');
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 9:
                    AbstractC272018e.A05(99175);
                    c35322Gq4 = C34263GFh.A00(this.A00, fbUserSession, c2b8);
                    C273418w c273418wA0H = ECG.A0H();
                    C2B8 c2b82 = C2B8.A0S;
                    if (c2b82 == c2b8) {
                        c273418wA0H.get();
                        boolean z = C18N.A1X(C1CO.A03(), 72341444132936609L);
                        if (C2B8.A0K == c2b8 || C2B8.A0L.equals(c2b8) || C2B8.A0O == c2b8 || C2B8.A0M == c2b8 || C2B8.A0P == c2b8 || C2B8.A0N == c2b8) {
                            c273418wA0H.get();
                            if (C18N.A1X(C1CO.A03(), 72341444132936609L)) {
                                c273418wA0H.get();
                                zA1Z = AbstractC93754aD.A1Z(C1CO.A03(), 72341976708292685L);
                            }
                        }
                        if (z || zA1Z) {
                            c35322Gq4.A0A = (C122825qL) C1C7.A05(fbUserSession, 98541);
                        }
                        if (c2b82 == c2b8 && ECH.A0R(c273418wA0H).A04()) {
                            c35322Gq4.A0B = (C32826Fct) C1C7.A05(fbUserSession, 99457);
                        }
                        builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                        break;
                    }
                    break;
                case 18:
                    AbstractC272018e.A05(164288);
                    Context context = this.A00;
                    c35322Gq4 = new C35322Gq4();
                    c35322Gq4.A03 = new C30239EEm();
                    c35322Gq4.A00 = context;
                    c35322Gq4.A01 = fbUserSession;
                    AbstractC272018e.A05(148005);
                    C32712FZr c32712FZr = new C32712FZr();
                    c32712FZr.A00 = context;
                    c32712FZr.A01 = fbUserSession;
                    c32712FZr.A03 = C273518x.A00(16469);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35322Gq4.A02 = c32712FZr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 21:
                    ImmutableList immutableList2 = gcf.A01;
                    if (immutableList2 != null) {
                        ImmutableSet immutableSet = GK7.A03;
                        immutableSetA08 = ImmutableSet.A08(immutableList2);
                        C24750yX.A0C(immutableSetA08);
                        str = "SINGLE_SERVER_QUERY";
                    } else {
                        immutableSetA08 = GK7.A03;
                        C24750yX.A0G(immutableSetA08, 0);
                        str = "SINGLE_SERVER_QUERY";
                    }
                    GK7 gk7 = new GK7(immutableSetA08, str);
                    AbstractC272018e.A05(99216);
                    c35322Gq4 = C34264GFi.A00(this.A00, fbUserSession, c2b8, gk7);
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 22:
                    ImmutableList immutableList3 = gcf.A01;
                    if (immutableList3 != null) {
                        ImmutableSet immutableSet2 = GK7.A03;
                        immutableSetA08 = ImmutableSet.A08(immutableList3);
                        C24750yX.A0C(immutableSetA08);
                        str = "DOUBLE_SERVER_QUERY_PRIMARY";
                    } else {
                        immutableSetA08 = GK7.A03;
                        C24750yX.A0G(immutableSetA08, 0);
                        str = "DOUBLE_SERVER_QUERY_PRIMARY";
                    }
                    GK7 gk72 = new GK7(immutableSetA08, str);
                    AbstractC272018e.A05(99216);
                    c35322Gq4 = C34264GFi.A00(this.A00, fbUserSession, c2b8, gk72);
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 23:
                    ImmutableList immutableList4 = gcf.A01;
                    if (immutableList4 != null) {
                        ImmutableSet immutableSet3 = GK7.A03;
                        immutableSetA08 = ImmutableSet.A08(immutableList4);
                        C24750yX.A0C(immutableSetA08);
                        str = "DOUBLE_SERVER_QUERY_SECONDARY";
                    } else {
                        immutableSetA08 = GK7.A03;
                        C24750yX.A0G(immutableSetA08, 0);
                        str = "DOUBLE_SERVER_QUERY_SECONDARY";
                    }
                    GK7 gk722 = new GK7(immutableSetA08, str);
                    AbstractC272018e.A05(99216);
                    c35322Gq4 = C34264GFi.A00(this.A00, fbUserSession, c2b8, gk722);
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 28:
                    HQE hqe2 = (C35357Gqe) AbstractC272018e.A05(99181);
                    el0 = EL0.A0K;
                    hqe = hqe2;
                    F3N f3n2 = new F3N();
                    f3n2.A00 = fbUserSession;
                    f3n2.A01 = el0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(hqe, 1);
                    c35322Gq4 = new C35314Gpw();
                    c35322Gq4.A01 = hqe;
                    c35322Gq4.A00 = f3n2;
                    c35322Gq4.A02 = AbstractC10760Rg.A0a("SynchronousDataSourceListTransformerWrapper wrapping {", hqe.getFriendlyName(), '}');
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 29:
                    AbstractC272018e.A05(164285);
                    HQE f3v = new F3V(this.A00, fbUserSession, c2b8);
                    el0 = EL0.A0L;
                    hqe = f3v;
                    F3N f3n22 = new F3N();
                    f3n22.A00 = fbUserSession;
                    f3n22.A01 = el0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(hqe, 1);
                    c35322Gq4 = new C35314Gpw();
                    c35322Gq4.A01 = hqe;
                    c35322Gq4.A00 = f3n22;
                    c35322Gq4.A02 = AbstractC10760Rg.A0a("SynchronousDataSourceListTransformerWrapper wrapping {", hqe.getFriendlyName(), '}');
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 30:
                    AbstractC272018e.A05(99196);
                    HQE hqeA00 = C34262GFg.A00(this.A00, fbUserSession, c2b8);
                    el0 = EL0.A0M;
                    hqe = hqeA00;
                    F3N f3n222 = new F3N();
                    f3n222.A00 = fbUserSession;
                    f3n222.A01 = el0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(hqe, 1);
                    c35322Gq4 = new C35314Gpw();
                    c35322Gq4.A01 = hqe;
                    c35322Gq4.A00 = f3n222;
                    c35322Gq4.A02 = AbstractC10760Rg.A0a("SynchronousDataSourceListTransformerWrapper wrapping {", hqe.getFriendlyName(), '}');
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 31:
                    HQE hqeA0y = AbstractC22355AkG.A0H(481).A0y(fbUserSession);
                    el0 = EL0.A0N;
                    hqe = hqeA0y;
                    F3N f3n2222 = new F3N();
                    f3n2222.A00 = fbUserSession;
                    f3n2222.A01 = el0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(hqe, 1);
                    c35322Gq4 = new C35314Gpw();
                    c35322Gq4.A01 = hqe;
                    c35322Gq4.A00 = f3n2222;
                    c35322Gq4.A02 = AbstractC10760Rg.A0a("SynchronousDataSourceListTransformerWrapper wrapping {", hqe.getFriendlyName(), '}');
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 32:
                    AbstractC272018e.A05(164286);
                    HQE c35358Gqf = new C35358Gqf(fbUserSession);
                    el0 = EL0.A0O;
                    hqe = c35358Gqf;
                    F3N f3n22222 = new F3N();
                    f3n22222.A00 = fbUserSession;
                    f3n22222.A01 = el0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(hqe, 1);
                    c35322Gq4 = new C35314Gpw();
                    c35322Gq4.A01 = hqe;
                    c35322Gq4.A00 = f3n22222;
                    c35322Gq4.A02 = AbstractC10760Rg.A0a("SynchronousDataSourceListTransformerWrapper wrapping {", hqe.getFriendlyName(), '}');
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                case 57:
                    break;
                case 58:
                    AbstractC272018e.A05(164289);
                    Context context2 = this.A00;
                    C35361Gqi c35361Gqi = new C35361Gqi();
                    c35361Gqi.A04 = ClientDataSourceIdentifier.A0w;
                    c35361Gqi.A05 = C2B8.A0S;
                    c35361Gqi.A08 = ImmutableList.m410of();
                    c35361Gqi.A07 = ImmutableList.m410of();
                    c35361Gqi.A0A = new C056602h(EGU.A00(c35361Gqi, 17));
                    c35361Gqi.A09 = new C056602h(EGU.A00(c35361Gqi, 18));
                    c35361Gqi.A06 = ECW.A00(c35361Gqi, 44);
                    c35361Gqi.A03 = AbstractC22352AkD.A0J(context2, 99294);
                    c35361Gqi.A02 = AbstractC22352AkD.A0J(context2, 99282);
                    c35361Gqi.A01 = fbUserSession;
                    c35361Gqi.A00 = context2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    el0 = EL0.A0U;
                    hqe = c35361Gqi;
                    F3N f3n222222 = new F3N();
                    f3n222222.A00 = fbUserSession;
                    f3n222222.A01 = el0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(hqe, 1);
                    c35322Gq4 = new C35314Gpw();
                    c35322Gq4.A01 = hqe;
                    c35322Gq4.A00 = f3n222222;
                    c35322Gq4.A02 = AbstractC10760Rg.A0a("SynchronousDataSourceListTransformerWrapper wrapping {", hqe.getFriendlyName(), '}');
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(c35322Gq4, clientDataSourceIdentifier);
                    break;
                default:
                    C18960nH.A0P("DataSourcesProvider", "Cannot provide DataSource for identifier: %s", clientDataSourceIdentifier._loggingName);
                    break;
            }
        }
        return AbstractC93744aC.A0R(builderA15);
    }
}
