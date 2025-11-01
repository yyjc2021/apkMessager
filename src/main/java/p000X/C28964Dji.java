package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.peopletab.segments.friendrequests.usecase.C0170x6643554d;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dji, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28964Dji implements InterfaceC17470kT {
    public final /* synthetic */ C89744Gn A00;
    public final /* synthetic */ C89744Gn A01;
    public final /* synthetic */ EAE A02;
    public final /* synthetic */ C23368B5o A03;
    public final /* synthetic */ Function0 A04;
    public final /* synthetic */ Function1 A05;
    public final /* synthetic */ Function1 A06;
    public final /* synthetic */ C08Q A07;

    public C28964Dji(C89744Gn c89744Gn, C89744Gn c89744Gn2, EAE eae, C23368B5o c23368B5o, Function0 function0, Function1 function1, Function1 function12, C08Q c08q) {
        this.A03 = c23368B5o;
        this.A00 = c89744Gn;
        this.A06 = function1;
        this.A07 = c08q;
        this.A01 = c89744Gn2;
        this.A05 = function12;
        this.A04 = function0;
        this.A02 = eae;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        LithoView lithoView;
        String str;
        Bs5 bs5;
        C23953BSq c23953BSq = (C23953BSq) obj;
        BSb bSb = (BSb) c23953BSq.A01;
        if (bSb.A06) {
            C27286Cs0 c27286Cs0 = this.A03.A05;
            if (c27286Cs0 == null) {
                str = "peopleTabTTRCLogger";
                C24750yX.A0O(str);
            } else {
                InterfaceC140006gt interfaceC140006gt = c27286Cs0.A00;
                if (interfaceC140006gt != null) {
                    interfaceC140006gt.ATA("graphql_failure");
                    c27286Cs0.A01 = false;
                } else {
                    C18960nH.A0F("PeopleTabTTRCLogger", "Cannot mark failure: No active trace");
                }
                if (!bSb.A09) {
                }
            }
        } else {
            if (!bSb.A09) {
                C23368B5o c23368B5o = this.A03;
                lithoView = c23368B5o.A03;
                if (lithoView != null) {
                    C34841eo c34841eo = (C34841eo) C273418w.A0D(c23368B5o.A0A);
                    FbUserSession fbUserSession = c23368B5o.A00;
                    if (fbUserSession != null) {
                        boolean zA06 = c34841eo.A06(fbUserSession);
                        str = "friendingActionHandler";
                        FbUserSession fbUserSession2 = c23368B5o.A00;
                        if (zA06) {
                            if (fbUserSession2 != null) {
                                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23368B5o.A09);
                                DAH dah = (DAH) c23368B5o.A0C.getValue();
                                C273418w c273418w = c23368B5o.A02;
                                if (c273418w != null) {
                                    C26173CVz c26173CVz = (C26173CVz) C273418w.A0D(c273418w);
                                    C89744Gn c89744Gn = this.A00;
                                    Function1 function1 = this.A06;
                                    C08Q c08q = this.A07;
                                    C89744Gn c89744Gn2 = this.A01;
                                    Function1 function12 = this.A05;
                                    Function0 function0 = this.A04;
                                    EAE eae = this.A02;
                                    AbstractC22363AkO.A1V(migColorSchemeA0o, dah, c26173CVz, c89744Gn, function1);
                                    AbstractC22360AkL.A1Q(c08q, c89744Gn2);
                                    AbstractC93764aE.A15(function12, function0, eae);
                                    C24822Blz c24822Blz = new C24822Blz();
                                    c24822Blz.A00 = fbUserSession2;
                                    c24822Blz.A07 = migColorSchemeA0o;
                                    c24822Blz.A06 = dah;
                                    c24822Blz.A05 = c26173CVz;
                                    c24822Blz.A02 = c89744Gn;
                                    c24822Blz.A0A = function1;
                                    c24822Blz.A0B = c08q;
                                    c24822Blz.A03 = c89744Gn2;
                                    c24822Blz.A01 = c23953BSq;
                                    c24822Blz.A09 = function12;
                                    c24822Blz.A08 = function0;
                                    c24822Blz.A04 = eae;
                                    bs5 = c24822Blz;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView.A11(bs5);
                                }
                                C24750yX.A0O(str);
                            }
                        } else if (fbUserSession2 != null) {
                            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c23368B5o.A09);
                            DAH dah2 = (DAH) c23368B5o.A0C.getValue();
                            C273418w c273418w2 = c23368B5o.A02;
                            if (c273418w2 != null) {
                                C26173CVz c26173CVz2 = (C26173CVz) C273418w.A0D(c273418w2);
                                C89744Gn c89744Gn3 = this.A00;
                                Function1 function13 = this.A06;
                                C08Q c08q2 = this.A07;
                                C89744Gn c89744Gn4 = this.A01;
                                Function1 function14 = this.A05;
                                Function0 function02 = this.A04;
                                AbstractC22363AkO.A1V(migColorSchemeA0o2, dah2, c26173CVz2, c89744Gn3, function13);
                                AbstractC22360AkL.A1Q(c08q2, c89744Gn4);
                                AbstractC165617oR.A1V(function14, 10, function02);
                                Bs5 bs52 = new Bs5();
                                bs52.A00 = fbUserSession2;
                                bs52.A07 = migColorSchemeA0o2;
                                bs52.A06 = dah2;
                                bs52.A05 = c26173CVz2;
                                bs52.A03 = c89744Gn3;
                                bs52.A0A = function13;
                                bs52.A0B = c08q2;
                                bs52.A04 = c89744Gn4;
                                bs52.A02 = c23953BSq;
                                bs52.A09 = function14;
                                bs52.A08 = function02;
                                bs52.A01 = C273518x.A00(82999);
                                bs5 = bs52;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(bs5);
                            }
                            C24750yX.A0O(str);
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                }
                return C0Es.A00;
            }
            C27791D4j c27791D4j = this.A03.A06;
            if (c27791D4j != null) {
                CLL cll = (CLL) c23953BSq.A00;
                int iA03 = AbstractC22359AkK.A03(cll);
                if ((iA03 == 6 || iA03 == 4 || iA03 == 5 || iA03 == 3) && ((C34841eo) C273418w.A0D(c27791D4j.A03)).A05(c27791D4j.A01)) {
                    AbstractC42681u7.A02(null, new C0170x6643554d(CoroutineExceptionHandler.Key), new C22380Akg(cll, c27791D4j, (InterfaceC09350Kg) null, 43), c27791D4j.A0A, 2);
                }
                C23368B5o c23368B5o2 = this.A03;
                lithoView = c23368B5o2.A03;
                if (lithoView != null) {
                }
                return C0Es.A00;
            }
            str = "peopleTabPYMKHandler";
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }
}
