package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.repository.local.PersistentDataSource$search$1;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class F3U extends AbstractC33891Fxg implements InterfaceC36393HQs, InterfaceC36275HMb {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C2B8 A05;
    public C30239EEm A06;
    public C35375Gqw A07;
    public C35376Gqx A08;
    public C35377Gqy A09;
    public C122825qL A0A;
    public C32826Fct A0B;
    public Long A0C;
    public List A0D;

    public static ImmutableList A00(G65 g65, ImmutableList immutableList) {
        C51b c51b;
        int i = g65.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            EEv eEv = (EEv) it.next();
            Object objA03 = eEv.A03(EEv.A07);
            if (i == AbstractC33070FjS.A00(C0RG.A0D)) {
                c51b = C51b.A0F;
            } else if (i != AbstractC33070FjS.A00(C0RG.A09) || objA03 == C51b.A07 || objA03 == C51b.A0Z) {
                arrayListA0t.add(eEv);
            } else {
                c51b = C51b.A0R;
            }
            if (objA03 == c51b) {
                arrayListA0t.add(eEv);
            }
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    private void A01(C31768EsK c31768EsK, List list) {
        c31768EsK.A00 = list.size();
        C30246EEu c30246EEu = (C30246EEu) ((EEv) C18N.A0p(list)).A03(EEv.A06);
        if (c30246EEu != null) {
            c30246EEu.A01 = c31768EsK;
        }
        ECF.A0d(this.A01).A01(c31768EsK, "search ended");
    }

    public static boolean A02(F3U f3u, String str) {
        C0M4 c0m4 = f3u.A03;
        c0m4.get();
        return C18N.A1X(AbstractC93734aB.A0o(f3u.A00, 0), 72341615931039031L) && str.length() >= C18N.A08(C1CO.A04(c0m4), 72623090908071176L);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c1  */
    @Override // p000X.InterfaceC36393HQs
    /* renamed from: A03 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EMV D02(G65 g65, String str) {
        ImmutableList immutableListM410of;
        Integer num;
        int iA00;
        C31768EsK c31768EsK;
        this.A0D = null;
        if (str != null && !str.isEmpty() && !AbstractC33005Fhg.A00(str) && g65 != null) {
            int iA002 = g65.A00;
            if (iA002 == -1) {
                iA002 = this.A05.A00();
                iA00 = this.A05.A00();
            } else {
                iA00 = iA002;
            }
            switch (iA00) {
                case 30:
                case 31:
                case 32:
                case 34:
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                default:
                    C0M4 c0m4 = this.A02;
                    c0m4.get();
                    int iA003 = ECG.A00();
                    GDB gdb = (GDB) c0m4.get();
                    ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0K;
                    gdb.A02(clientDataSourceIdentifier._loggingName, "fetchLocalResults", iA003);
                    if (this.A0C != null) {
                        C2B8 c2b8 = this.A05;
                        c31768EsK = new C31768EsK(clientDataSourceIdentifier, this.A0C.toString(), g65.A04, c2b8._loggingName.contains("omnipicker") ? c2b8._loggingName : AbstractC34258GFc.A00(iA002), AnonymousClass001.A0t(), str.length(), 0, false);
                        ECF.A0d(this.A01).A01(c31768EsK, "search started");
                    } else {
                        c31768EsK = null;
                    }
                    C32826Fct c32826Fct = this.A0B;
                    if (c32826Fct == null) {
                        C35377Gqy c35377Gqy = this.A09;
                        C2B8 c2b82 = this.A05;
                        C24750yX.A0G(c2b82, 0);
                        GKT gkt = c35377Gqy.A03;
                        if (gkt != null) {
                            gkt.A01(c31768EsK, c2b82, g65, str, iA003, false, false);
                            this.A03.get();
                            if (C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72341615931104568L)) {
                                GKT gkt2 = this.A08.A03;
                                if (gkt2 != null) {
                                    gkt2.A01(c31768EsK, c2b82, g65, str, iA003, true, false);
                                    if (A02(this, str)) {
                                    }
                                }
                            } else if (A02(this, str)) {
                                GKT gkt3 = this.A07.A03;
                                if (gkt3 != null) {
                                    gkt3.A01(c31768EsK, c2b82, g65, str, iA003, false, true);
                                }
                            }
                        }
                        C24750yX.A0O("localMsysSearchFetcherWrapper");
                        throw C0RU.createAndThrow();
                    }
                    C59825TyH c59825TyH = new C59825TyH(g65, this, str, 2);
                    C273418w.A0G(c32826Fct.A07);
                    AbstractC42681u7.A02(null, null, new PersistentDataSource$search$1(g65, c32826Fct, str, null, c59825TyH), AbstractC43061un.A02(AbstractC43031uk.A02(C18N.A1X(C1CO.A05(c32826Fct.A01), 72343054745019862L) ? C0RG.A0N : C0RG.A00)), 3);
                    C122825qL c122825qL = this.A0A;
                    if (c122825qL == null) {
                        return EMV.A05;
                    }
                    FbUserSession fbUserSession = this.A00;
                    List listA00 = c122825qL.A00(fbUserSession, str);
                    immutableListM410of = A00(g65, ImmutableList.copyOf((Collection) listA00));
                    C0M4 c0m42 = this.A03;
                    if (ECF.A0u(c0m42).A0D(fbUserSession)) {
                        if (c31768EsK != null && !immutableListM410of.isEmpty()) {
                            A01(c31768EsK, immutableListM410of);
                            C30233EEf c30233EEf = (C30233EEf) this.A04.get();
                            int size = immutableListM410of.size();
                            if (c30233EEf.A09 == str.hashCode()) {
                                C273418w.A0C(c30233EEf.A02).markerAnnotate(C30233EEf.A00(c30233EEf), c30233EEf.A09, "memory_fetch_count", size);
                            }
                        }
                        ECF.A0u(c0m42);
                        if (C18N.A1X(C1CO.A05(fbUserSession), 72343054744430033L)) {
                            this.A0D = immutableListM410of;
                        }
                    } else {
                        if (c31768EsK != null && !listA00.isEmpty()) {
                            A01(c31768EsK, listA00);
                            C30233EEf c30233EEf2 = (C30233EEf) this.A04.get();
                            int size2 = listA00.size();
                            if (c30233EEf2.A09 == str.hashCode()) {
                                C273418w.A0C(c30233EEf2.A02).markerAnnotate(C30233EEf.A00(c30233EEf2), c30233EEf2.A09, "memory_fetch_count", size2);
                            }
                        }
                        ECF.A0u(c0m42);
                        if (C18N.A1X(C1CO.A05(fbUserSession), 72343054744430033L)) {
                            this.A0D = listA00;
                        }
                        immutableListM410of = ImmutableList.copyOf((Collection) listA00);
                    }
                    num = C0RG.A00;
                    break;
                    break;
            }
        } else {
            immutableListM410of = ImmutableList.m410of();
            num = C0RG.A01;
        }
        return new EMV(immutableListM410of, num);
    }

    public void A04(G65 g65, ImmutableList immutableList, String str) {
        if (this.A07.A04 && A02(this, str)) {
            if (ECF.A0u(this.A03).A0D(this.A00)) {
                immutableList = A00(g65, immutableList);
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(this.A09.A04);
            builder.addAll(immutableList);
            this.A06.BzG(ECG.A0Z(builder.build()), this, g65, str);
        }
    }

    public void A05(G65 g65, ImmutableList immutableList, String str) {
        C30239EEm c30239EEm;
        EMV emvA0Z;
        ImmutableList immutableListA00 = A00(g65, immutableList);
        C0M4 c0m4 = this.A03;
        C41321rL c41321rLA0u = ECF.A0u(c0m4);
        FbUserSession fbUserSession = this.A00;
        boolean zA0D = c41321rLA0u.A0D(fbUserSession);
        if (this.A09.A05 || this.A0B != null) {
            ECF.A0u(c0m4);
            if (C18N.A1X(C1CO.A05(fbUserSession), 72343054744430033L)) {
                LinkedList linkedListA11 = C18N.A11();
                List list = this.A0D;
                if (list != null && !list.isEmpty()) {
                    linkedListA11.addAll(this.A0D);
                }
                if (zA0D) {
                    immutableList = immutableListA00;
                }
                linkedListA11.addAll(immutableList);
                ImmutableList immutableListBkr = F3L.A01.Bkr(ImmutableList.copyOf((Collection) linkedListA11));
                c30239EEm = this.A06;
                emvA0Z = ECG.A0Z(immutableListBkr);
            } else {
                c30239EEm = this.A06;
                if (zA0D) {
                    immutableList = immutableListA00;
                }
                emvA0Z = ECG.A0Z(immutableList);
            }
            c30239EEm.BzG(emvA0Z, this, g65, str);
        }
    }

    public void A06(G65 g65, ImmutableList immutableList, String str) {
        if (this.A08.A04) {
            C0M4 c0m4 = this.A03;
            c0m4.get();
            FbUserSession fbUserSession = this.A00;
            if (C18N.A1X(C1CO.A05(fbUserSession), 72341615931104568L)) {
                if (ECF.A0u(c0m4).A0D(fbUserSession)) {
                    immutableList = A00(g65, immutableList);
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(this.A09.A04);
                builder.addAll(immutableList);
                this.A06.BzG(ECG.A0Z(builder.build()), this, g65, str);
            }
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A06.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return ClientDataSourceIdentifier.A0K;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A06.A01(hnx);
    }

    @Override // p000X.InterfaceC36275HMb
    public void D4X(String str) {
        if (str != null) {
            this.A0C = C18O.A0c(str);
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "LocalMsysCacheConcurrentDataSource";
    }
}
