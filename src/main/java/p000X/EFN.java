package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EFN implements HR2 {
    public final /* synthetic */ EFM A00;

    public EFN(EFM efm) {
        this.A00 = efm;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        EFM efm = this.A00;
        Name name = ((PlatformSearchData) platformSearchUserData).A01;
        String str = name.firstName;
        if (str == null) {
            str = "";
        }
        String str2 = name.lastName;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = name.displayName;
        if (str3 == null) {
            str3 = "";
        }
        return efm.A02.A00(AbstractC10760Rg.A12(str, " ", str2, " ", str3));
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        EFM efm = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = threadSummary.A1s;
        if (!AbstractC29281Ij.A09(str)) {
            sbA0k.append(str);
            sbA0k.append(" ");
        }
        String str2 = (String) AbstractC272018e.A09(efm.A00, 66270);
        ImmutableList immutableList = threadSummary.A1B;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                if (!AbstractC29281Ij.A0B(str2, C2NN.A00(threadParticipantA0j).f3830id)) {
                    String strA01 = C2NN.A01(threadParticipantA0j);
                    if (!AbstractC29281Ij.A09(strA01)) {
                        sbA0k.append(strA01);
                        sbA0k.append(" ");
                    }
                }
            }
        }
        return efm.A02.A00(sbA0k.toString());
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        EFM efm = this.A00;
        Name name = user.A0a;
        String str = name.firstName;
        if (str == null) {
            str = "";
        }
        String str2 = name.lastName;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = name.displayName;
        if (str3 == null) {
            str3 = "";
        }
        return efm.A02.A00(AbstractC10760Rg.A12(str, " ", str2, " ", str3));
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return null;
    }
}
