package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.simplejni.NativeHolder;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.1kB */
/* loaded from: classes2.dex */
public final class C37771kB extends MailboxFeature {
    public static L7B A00 = new C62422sC(8);

    public C1070751e A00(MailboxOrca$ThreadViewDataObserverCallback mailboxOrca$ThreadViewDataObserverCallback, Number number, Number number2, Number number3, String str, String str2, String str3, int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("createThreadViewDataObserver", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new MailboxCallback() { // from class: X.5OT
            public final /* synthetic */ int A00;
            public final /* synthetic */ int A01;
            public final /* synthetic */ int A02;
            public final /* synthetic */ int A03;
            public final /* synthetic */ long A04;
            public final /* synthetic */ C1070751e A05;
            public final /* synthetic */ MailboxOrca$ThreadViewDataObserverCallback A06;
            public final /* synthetic */ C5OS A07;
            public final /* synthetic */ C37771kB A08;
            public final /* synthetic */ Number A09;
            public final /* synthetic */ Number A0A;
            public final /* synthetic */ Number A0B;
            public final /* synthetic */ String A0C;
            public final /* synthetic */ String A0D;
            public final /* synthetic */ String A0E;
            public final /* synthetic */ boolean A0F;
            public final /* synthetic */ boolean A0G;
            public final /* synthetic */ boolean A0H;
            public final /* synthetic */ boolean A0I;
            public final /* synthetic */ boolean A0J;
            public final /* synthetic */ boolean A0K;
            public final /* synthetic */ boolean A0L;
            public final /* synthetic */ boolean A0M;
            public final /* synthetic */ boolean A0N;
            public final /* synthetic */ boolean A0O;
            public final /* synthetic */ boolean A0P;
            public final /* synthetic */ boolean A0Q;
            public final /* synthetic */ boolean A0R;
            public final /* synthetic */ boolean A0S;
            public final /* synthetic */ boolean A0T;
            public final /* synthetic */ boolean A0U;
            public final /* synthetic */ boolean A0V;
            public final /* synthetic */ boolean A0W;
            public final /* synthetic */ boolean A0X;
            public final /* synthetic */ boolean A0Y;
            public final /* synthetic */ boolean A0Z;

            public C5OT(C1070751e c1070751e2, MailboxOrca$ThreadViewDataObserverCallback mailboxOrca$ThreadViewDataObserverCallback2, C5OS c5os, C37771kB this, Number number4, Number number22, Number number32, String str4, String str22, String str32, int iA002, int i4, int i22, int i32, long j2, boolean z22, boolean z23, boolean z32, boolean z42, boolean z52, boolean z62, boolean z72, boolean z82, boolean z92, boolean z102, boolean z112, boolean z122, boolean z132, boolean z142, boolean z152, boolean z162, boolean z172, boolean z182, boolean z192, boolean z202, boolean z212) {
                c37771kB = this;
                i = iA002;
                i = i4;
                i = i22;
                i = i32;
                j = j2;
                str = str4;
                number = number4;
                number = number22;
                str = str22;
                c5os = c5os;
                mailboxOrca$ThreadViewDataObserverCallback = mailboxOrca$ThreadViewDataObserverCallback2;
                number = number32;
                str = str32;
                z = z22;
                z = z23;
                z = z32;
                z = z42;
                z = z52;
                z = z62;
                z = z72;
                z = z82;
                z = z92;
                z = z102;
                z = z112;
                z = z122;
                z = z132;
                z = z142;
                z = z152;
                z = z162;
                z = z172;
                z = z182;
                z = z192;
                z = z202;
                z = z212;
                c1070751e = c1070751e2;
            }

            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                AbstractC1070851f.A06(i);
                int i4 = i;
                int i5 = i;
                int i6 = i;
                long j2 = j;
                String str4 = str;
                Number number4 = number;
                Number number5 = number;
                String str5 = str;
                C5OS c5os = c5os;
                NativeHolder nativeHolder = (NativeHolder) MailboxOrcaJNI.dispatchOIIIJOOOOOOOOOZZZZZZZZZZZZZZZZZZZZZZZZZZZ(5, i4, i5, i6, j2, obj, str4, number4, number5, str5, new MailboxOrca$ThreadViewDataObserverCallback(c5os, mailboxOrca$ThreadViewDataObserverCallback) { // from class: X.5OU
                    public final AbstractC89134Dp A00;
                    public final MailboxOrca$ThreadViewDataObserverCallback A01;

                    public C5OU(AbstractC89134Dp c5os2, MailboxOrca$ThreadViewDataObserverCallback mailboxOrca$ThreadViewDataObserverCallback2) {
                        this.A00 = c5os2;
                        this.A01 = mailboxOrca$ThreadViewDataObserverCallback2;
                    }

                    @Override // com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback
                    public void callback(C112335Oa c112335Oa, C112345Ob c112345Ob, C112355Oc c112355Oc, C112365Od c112365Od, C112375Oe c112375Oe, C112385Of c112385Of, long j3, long j4, int i7, int i8, C5SJ c5sj, C5Xf c5Xf, C112395Og c112395Og, C180768er c180768er, Number number6, Number number7, Number number8, String str6) {
                        this.A00.setResult(new Object(c112375Oe, c112395Og, c112355Oc, c112345Ob, c112385Of, c112365Od, c112335Oa, c180768er, c5Xf, c5sj, number6, number7, number8) { // from class: X.5Oh
                            public final C112375Oe A00;
                            public final C112395Og A01;
                            public final C112355Oc A02;
                            public final C112345Ob A03;
                            public final C112385Of A04;
                            public final C112365Od A05;
                            public final C112335Oa A06;
                            public final C180768er A07;
                            public final C5Xf A08;
                            public final C5SJ A09;
                            public final Number A0A;
                            public final Number A0B;
                            public final Number A0C;

                            public C112405Oh(C112375Oe c112375Oe2, C112395Og c112395Og2, C112355Oc c112355Oc2, C112345Ob c112345Ob2, C112385Of c112385Of2, C112365Od c112365Od2, C112335Oa c112335Oa2, C180768er c180768er2, C5Xf c5Xf2, C5SJ c5sj2, Number number62, Number number72, Number number82) {
                                this.A06 = c112335Oa2;
                                this.A03 = c112345Ob2;
                                this.A02 = c112355Oc2;
                                this.A05 = c112365Od2;
                                this.A00 = c112375Oe2;
                                this.A04 = c112385Of2;
                                this.A09 = c5sj2;
                                this.A08 = c5Xf2;
                                this.A01 = c112395Og2;
                                this.A07 = c180768er2;
                                this.A0C = number62;
                                this.A0B = number72;
                                this.A0A = number82;
                            }
                        });
                        MailboxOrca$ThreadViewDataObserverCallback mailboxOrca$ThreadViewDataObserverCallback2 = this.A01;
                        if (mailboxOrca$ThreadViewDataObserverCallback2 != null) {
                            mailboxOrca$ThreadViewDataObserverCallback2.callback(c112335Oa2, c112345Ob2, c112355Oc2, c112365Od2, c112375Oe2, c112385Of2, j3, j4, i7, i8, c5sj2, c5Xf2, c112395Og2, c180768er2, number62, number72, number82, str6);
                        }
                    }
                }, null, number, str, z, true, z, z, z, z, z, z, true, false, z, z, z, z, z, z, z, true, z, false, z, true, z, z, z, z, z);
                C1070751e c1070751e2 = c1070751e;
                c5os2.A01(nativeHolder);
                c1070751e2.setResult(c5os2);
            }
        });
        if (!zCtE) {
            c1070751e2.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA002);
        return c1070751e2;
    }

    public C1070751e A01(Number number, Number number2, String str, String str2, int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(2);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("loadThreadViewData", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C183478kI(c1070751e, this, number, number2, str, str2, iA00, i, i2, i3, j, z, z2, z3, z4, z5, z6, z7, z8));
        if (!zCtE) {
            c1070751e.A08();
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    public C1070751e A02(Number number, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadMessageSendErrorsForMessage");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59029Th1(number, c1070751eA07, this, str, iA02, 0), false), iA02);
        return c1070751eA07;
    }

    public void A03(MailboxCallback mailboxCallback, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("loadThreadRangesInfoV2", "direct_db_procedures");
        c1070751e.A00 = iA00;
        c1070751e.D4A(mailboxCallback);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C56318S0m(c1070751e, i, this, iA00, 0));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    @NeverInline
    public void A04(MailboxCallback mailboxCallback, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA01 = AbstractC62092re.A01(mailboxCallback, c1070751eA07, "loadOrcaMessageTextPayload");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59026Tgx(iA01, i, 0, j, c1070751eA07, this), false), iA01);
    }

    public void A05(MailboxCallback mailboxCallback, Object obj, Object obj2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "loadOrcaMessagesForNotification");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C56322S0q(iA00, 1, this, obj2, obj, c1070751eA07), false), iA00);
    }

    public void A06(MailboxCallback mailboxCallback, List list, List list2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runOrcaEnsureAdvancedCryptoContacts", "direct_db_procedures");
        c1070751e.A00 = iA00;
        c1070751e.D4A(mailboxCallback);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C56322S0q(iA00, 2, this, list, c1070751e, list2));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }
}
