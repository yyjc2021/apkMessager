package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.msys.mca.MailboxFeature;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* renamed from: X.Gqc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35355Gqc implements HQE {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HQE
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) {
        String str = (String) obj;
        String strTrim = str != null ? str.trim() : "";
        this.A02.get();
        ImmutableList.Builder builder = ImmutableList.builder();
        Context context = this.A00;
        AbstractC272018e.A07(context, 164204);
        GJ3 gj3 = new GJ3(this.A01, context);
        FXL fxl = gj3.A06;
        C273418w.A0G(fxl.A02);
        Context context2 = fxl.A00;
        FbUserSession fbUserSession = fxl.A01;
        C24750yX.A0H(context2, 1, fbUserSession);
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(context2, fbUserSession, 82291);
        C24750yX.A0F(strTrim);
        String strA00 = C5Q9.A00(strTrim);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadSearchResultsV2Query");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C35648Gwx(mailboxFeature, c1070751eA07, strA00, iA02, 3), false), iA02);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C273418w.A0D(gj3.A02);
        int iA00 = ECG.A00();
        try {
            ((GDB) C273418w.A0D(gj3.A02)).A02("MsysSearchThreadFetcher", "forGroupThreadNameOrParticipantNameSearchV2", iA00);
            ECS ecsA0e = AbstractC22352AkD.A0e(c1070751eA07.get());
            if (ecsA0e != null) {
                int iA04 = C18N.A04(ecsA0e);
                for (int i = 0; i < iA04; i++) {
                    if (((C2M8) C273418w.A0D(gj3.A04)).A00(ecsA0e.mResultSet.getInteger(i, 8)) == C2M9.A0D) {
                        String strA16 = AbstractC93734aB.A16(ecsA0e, i, 0);
                        String strA162 = AbstractC93734aB.A16(ecsA0e, i, 1);
                        if (strA16 == null) {
                            throw AnonymousClass001.A0P("SearchMsysThreadTranscription ResultId in search results is null");
                        }
                        C2MQ c2mq = new C2MQ();
                        c2mq.A02(ECH.A0M(strA16));
                        c2mq.A0c = EnumC28011By.A0M;
                        c2mq.A1s = strA162;
                        c2mq.A00 = (float) ecsA0e.mResultSet.getDouble(i, 20);
                        if (AbstractC93734aB.A16(ecsA0e, i, 3) != null) {
                            String strA163 = AbstractC93734aB.A16(ecsA0e, i, 3);
                            if (strA163 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ImmutableList immutableListA01 = AbstractC118585iB.A01(strA163);
                            if (!immutableListA01.isEmpty()) {
                                c2mq.A0S = (Uri) immutableListA01.get(0);
                            }
                        }
                        if (ecsA0e.mResultSet.getString(i, 13) != null) {
                            String strA164 = AbstractC93734aB.A16(ecsA0e, i, 13);
                            String strA0z = AbstractC22357AkI.A0z(ecsA0e, i);
                            if (strA164 == null) {
                                throw AnonymousClass001.A0P("SearchMsysThreadTranscription ParticipantIds in search results is null");
                            }
                            if (strA0z == null) {
                                throw AnonymousClass001.A0P("SearchMsysThreadTranscription ParticipantsNames in search results is null");
                            }
                            c2mq.A0D(GQF.A01(strA164, strA0z));
                        }
                        c2mq.A0N = ecsA0e.mResultSet.getLong(i, 9);
                        arrayListA0t.add(ECF.A0q(c2mq));
                    }
                }
            }
            ((GDB) C273418w.A0D(gj3.A02)).A01(iA00);
            Iterator<E> it = C18N.A0d(arrayListA0t).iterator();
            int i2 = 0;
            while (it.hasNext()) {
                ThreadSummary threadSummaryA0M = C18N.A0M(it);
                builder.add((Object) C30246EEu.A00(null, threadSummaryA0M, ClientDataSourceIdentifier.A0k, C1070551c.A01(threadSummaryA0M)));
                i2++;
                if (3 <= i2) {
                    break;
                }
            }
            ImmutableList immutableListBuild = builder.build();
            immutableListBuild.size();
            return immutableListBuild;
        } catch (InterruptedException e) {
            ((GDB) C273418w.A0D(gj3.A02)).A00(iA00);
            throw new RuntimeException("Error during calling MailboxSearch.loadSearchResults", e);
        } catch (ExecutionException e2) {
            ((GDB) C273418w.A0D(gj3.A02)).A00(iA00);
            throw new RuntimeException("Error during calling MailboxSearch.loadSearchResults", e2);
        }
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "DbGroupSearchItemDataSource";
    }
}
