package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.enums.EnumEntries;

/* loaded from: classes7.dex */
public final class EFS implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C31768EsK A05;
    public C2B8 A06;
    public Long A07;

    public static final ImmutableList A00(EFS efs, int i) {
        String str = "Failure to fetch ai bots throws exception ";
        SettableFuture settableFutureA0f = C18N.A0f();
        ((F83) C273418w.A0D(efs.A03)).A00(EDK.A01(settableFutureA0f, efs, 55), i);
        try {
            return (ImmutableList) settableFutureA0f.get(2L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException e) {
            e = e;
            C18960nH.A0H("AiBotSectionDataSource", str, e);
            return ImmutableList.m410of();
        } catch (TimeoutException e2) {
            e = e2;
            str = "Null state AI bots fetch timed-out";
            C18960nH.A0H("AiBotSectionDataSource", str, e);
            return ImmutableList.m410of();
        }
    }

    private final void A01(ImmutableList immutableList) {
        if (!immutableList.isEmpty() && this.A05 != null) {
            ((C30246EEu) C18N.A0p(immutableList)).A01 = this.A05;
        }
        C31768EsK c31768EsK = this.A05;
        if (c31768EsK != null) {
            c31768EsK.A00 = immutableList.size();
            ((C48212Al) C273418w.A0D(this.A02)).A01(this.A05, "search ended");
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073 A[PHI: r3
      0x0073: PHI (r3v9 java.lang.String) = (r3v1 java.lang.String), (r3v10 java.lang.String) binds: [B:10:0x0016, B:8:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC36393HQs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        String str;
        int iA00;
        EMV emvA0Z;
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf != null) {
            FN5 fn5 = c34222GDf.A02;
            EnumEntries enumEntries = FN5.A01;
            if (AbstractC30235EEh.A01(fn5)) {
                if (g65 == null || (str = g65.A04) == null) {
                    str = "";
                    iA00 = g65 == null ? this.A06.A00() : g65.A00;
                }
                Long l = this.A07;
                if (l != null) {
                    this.A05 = C31768EsK.A00(ClientDataSourceIdentifier.A0M, String.valueOf(l), str, AbstractC34258GFc.A00(iA00));
                    ((C48212Al) C273418w.A0D(this.A02)).A01(this.A05, "search started");
                }
                G4C g4cA00 = ((C32961Fg5) AbstractC29061Hl.A04(this.A00, this.A01, 99156)).A00(c34222GDf, "AiBotSectionDataSource");
                if (g4cA00 != null) {
                    ImmutableList immutableList = g4cA00.A01;
                    if (C0DB.A00(immutableList)) {
                        A01(immutableList);
                        EMV emv = EMV.A03;
                        return new EMV(ImmutableList.m411of((Object) g4cA00), C0RG.A01, immutableList.size());
                    }
                }
                Integer num = c34222GDf.A04;
                ImmutableList immutableListA00 = A00(this, num != null ? num.intValue() : -1);
                if (immutableListA00 != null) {
                    G4C g4c = new G4C(EL0.A0W, immutableListA00, null, "AI", false);
                    A01(immutableListA00);
                    emvA0Z = ECG.A0Z(ImmutableList.m411of((Object) g4c));
                } else {
                    emvA0Z = EMV.A03;
                }
                C24750yX.A0F(emvA0Z);
                return emvA0Z;
            }
        }
        return ECI.A0U();
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "AiBotSectionDataSource";
    }
}
