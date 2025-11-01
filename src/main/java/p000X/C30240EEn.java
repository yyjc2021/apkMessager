package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntries;

/* renamed from: X.EEn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30240EEn implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C31768EsK A03;
    public G65 A04;
    public C30239EEm A05;
    public GJ5 A06;
    public C33325Fnf A07;
    public C34222GDf A08;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A05.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        GJ5 gj5;
        InterfaceC76223ei interfaceC76223ei;
        C24750yX.A0G(hnx, 0);
        C30239EEm c30239EEm = this.A05;
        c30239EEm.A01(hnx);
        C24750yX.A0B(c30239EEm.A00);
        if ((!r0.isEmpty()) || (interfaceC76223ei = (gj5 = this.A06).A00) == null) {
            return;
        }
        ((C23K) gj5.A06.getValue()).A01(interfaceC76223ei);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf != null) {
            FN5 fn5 = c34222GDf.A02;
            EnumEntries enumEntries = FN5.A01;
            if (!AbstractC30235EEh.A01(fn5) && fn5 != FN5.A04) {
                return EMV.A04;
            }
        }
        C5TV c5tv = (C5TV) AbstractC29061Hl.A04(this.A00, this.A01, 49281);
        this.A08 = c34222GDf;
        this.A04 = g65;
        Long l = c5tv.A0G.A02;
        if (l != null && g65 != null) {
            String strValueOf = String.valueOf(l);
            String str = g65.A04;
            C24750yX.A0C(str);
            this.A03 = C31768EsK.A00(ClientDataSourceIdentifier.A0V, strValueOf, str, AbstractC34258GFc.A00(g65.A00));
            ((C48212Al) C273418w.A0D(this.A02)).A01(this.A03, "search started");
        }
        GJ5 gj5 = this.A06;
        if (gj5.A00 == null) {
            C30260EFn c30260EFn = new C30260EFn(gj5, 13);
            gj5.A00 = c30260EFn;
            ((C23K) gj5.A06.getValue()).A00(c30260EFn);
        }
        ImmutableList immutableListA00 = GJ5.A00(gj5);
        if (!immutableListA00.isEmpty() && this.A03 != null) {
            ((C30246EEu) C18N.A0p(immutableListA00)).A01 = this.A03;
        }
        C31768EsK c31768EsK = this.A03;
        if (c31768EsK != null) {
            c31768EsK.A00 = immutableListA00.size();
            ((C48212Al) C273418w.A0D(this.A02)).A01(this.A03, "search ended");
        }
        return ECI.A0V(new G4C(EL0.A0f, immutableListA00, null, "People you may know", false));
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "PeopleYouMayKnowSectionDataSource";
    }
}
