package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* renamed from: X.Gq6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35324Gq6 implements InterfaceC36393HQs {
    public C31768EsK A00;
    public G65 A01;
    public C34222GDf A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C30239EEm A09 = new C30239EEm();
    public final C273418w A05 = C273518x.A00(16431);

    public C35324Gq6(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A07 = C273318u.A01(context, 99197);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 99156);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 99157);
    }

    public static final void A00(int i, String str) {
        PrivacyContext privacyContext;
        Long lValueOf;
        String str2;
        if (i == 0 || str == null) {
            return;
        }
        C271918d c271918dA00 = C271918d.A00(98605);
        if (str.equals("universal_search_null_state")) {
            privacyContext = ((G8B) c271918dA00.get()).A00;
            lValueOf = Long.valueOf(i);
            str2 = "universal_search_suggestion_impression";
        } else {
            if (!str.equals("omnipicker_nullstate_suggestions")) {
                return;
            }
            privacyContext = ((G8B) c271918dA00.get()).A00;
            lValueOf = Long.valueOf(i);
            str2 = "omnipicker_search_suggestion_impression";
        }
        GHA.A00(privacyContext, lValueOf, str2);
    }

    public static final void A01(C35324Gq6 c35324Gq6, ImmutableList immutableList) {
        if (!immutableList.isEmpty() && c35324Gq6.A00 != null) {
            ((C30246EEu) C18N.A0p(immutableList)).A01 = c35324Gq6.A00;
        }
        C31768EsK c31768EsK = c35324Gq6.A00;
        if (c31768EsK != null) {
            c31768EsK.A00 = immutableList.size();
            ((C48212Al) C273418w.A0D(c35324Gq6.A07)).A01(c35324Gq6.A00, "search ended");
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

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf != null) {
            FN5 fn5 = c34222GDf.A02;
            EnumEntries enumEntries = FN5.A01;
            if (!AbstractC30235EEh.A01(fn5)) {
                return EMV.A04;
            }
        }
        FbUserSession fbUserSession = this.A04;
        Context context = this.A03;
        C5TV c5tv = (C5TV) AbstractC29061Hl.A04(context, fbUserSession, 49281);
        this.A02 = c34222GDf;
        this.A01 = g65;
        Long l = c5tv.A0G.A02;
        if (l != null && g65 != null) {
            String strValueOf = String.valueOf(l);
            String str = g65.A04;
            C24750yX.A0C(str);
            this.A00 = C31768EsK.A00(ClientDataSourceIdentifier.A0U, strValueOf, str, AbstractC34258GFc.A00(g65.A00));
            ((C48212Al) C273418w.A0D(this.A07)).A01(this.A00, "search started");
        }
        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A04(context, fbUserSession, 16585);
        SettableFuture settableFutureA0f = C18N.A0f();
        C34O c34o = new C34O(c4gj);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c34o.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, EDK.A01(c34o, mailboxFutureImplA04, 62), false);
        MailboxObservable mailboxObservableAddResultCallback = mailboxFutureImplA04.addResultCallback(new ECr(settableFutureA0f, 88));
        C24750yX.A0C(mailboxObservableAddResultCallback);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C0M4 c0m4 = this.A05.A00;
        ECI.A1L(c0m4, ED8.A00(this, mailboxObservableAddResultCallback, 56), C1E6.A08(settableFutureA0f, (ScheduledExecutorService) c0m4.get(), timeUnit, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
        G4C g4cA00 = ((C32961Fg5) C273418w.A0D(this.A06)).A00(this.A02, "MSplitConversationStartersDataSource");
        if (g4cA00 != null) {
            ImmutableList immutableList = g4cA00.A01;
            if (C0DB.A00(immutableList)) {
                A01(this, immutableList);
                int size = immutableList.size();
                G65 g652 = this.A01;
                A00(size, g652 != null ? g652.A07 : null);
                EMV emv = EMV.A03;
                return new EMV(ImmutableList.m411of((Object) g4cA00), C0RG.A0C, immutableList.size());
            }
        }
        return new EMV(ImmutableList.m410of(), C0RG.A0j);
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "MSplitConversationStartersDataSource";
    }
}
