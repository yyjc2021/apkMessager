package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class EFR implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C31768EsK A07;
    public C2B8 A08;
    public C30239EEm A09;
    public Long A0A;

    public static final void A00(EFR efr, ImmutableList immutableList) {
        if (!immutableList.isEmpty() && efr.A07 != null) {
            ((C30246EEu) C18N.A0p(immutableList)).A01 = efr.A07;
        }
        C31768EsK c31768EsK = efr.A07;
        if (c31768EsK != null) {
            c31768EsK.A00 = immutableList.size();
            ((C48212Al) C273418w.A0D(efr.A03)).A01(efr.A07, "search ended");
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A09.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A09.A01(hnx);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d3 A[PHI: r3
      0x00d3: PHI (r3v6 java.lang.String) = (r3v0 java.lang.String), (r3v7 java.lang.String) binds: [B:11:0x0018, B:9:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC36393HQs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        int iA08;
        ImmutableList immutableListM410of;
        Integer num;
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf == null) {
            immutableListM410of = ImmutableList.m410of();
            num = C0RG.A01;
        } else if (g65 == null || (str = g65.A04) == null) {
            String str = "";
            int iA00 = g65 == null ? this.A08.A00() : g65.A00;
            Long l = this.A0A;
            if (l != null) {
                this.A07 = C31768EsK.A00(ClientDataSourceIdentifier.A0L, String.valueOf(l), str, AbstractC34258GFc.A00(iA00));
                ((C48212Al) C273418w.A0D(this.A03)).A01(this.A07, "search started");
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            C273418w.A0J(this.A02, new EGA(24, g65, this, c34222GDf), C1E6.A08(settableFutureA0f, AbstractC93754aD.A0z(this.A02), TimeUnit.MILLISECONDS, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A04);
            C41321rL c41321rLA0R = ECH.A0R(this.A06);
            if (AbstractC93754aD.A1Y(c41321rLA0R.A04)) {
                iA08 = 0;
            } else {
                C41321rL.A00(c41321rLA0R);
                C1BN.A0A();
                iA08 = C18N.A08(C1CO.A08(), 36602527344957720L);
            }
            ECr eCr = new ECr(settableFutureA0f, 87);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new EEI(iA08, 12, mailboxFeatureA0Z, mailboxFutureImplA06), false);
            G4C g4cA00 = ((C32961Fg5) C273418w.A0D(this.A05)).A00(c34222GDf, "AiBotPromptsDataSource");
            if (g4cA00 != null) {
                ImmutableList immutableList = g4cA00.A01;
                if (C0DB.A00(immutableList)) {
                    A00(this, immutableList);
                    EMV emv = EMV.A03;
                    return new EMV(ImmutableList.m411of((Object) g4cA00), C0RG.A0C, immutableList.size());
                }
            }
            immutableListM410of = ImmutableList.m410of();
            num = C0RG.A0j;
        }
        return new EMV(immutableListM410of, num);
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "AiBotPromptsDataSource";
    }
}
