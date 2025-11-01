package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gpd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35296Gpd implements HQC {
    public final /* synthetic */ EY5 A00;

    public C35296Gpd(EY5 ey5) {
        this.A00 = ey5;
    }

    @Override // p000X.HQC
    public String Ad4(Object obj) {
        if (obj instanceof User) {
            return ((User) obj).A17;
        }
        if (obj instanceof ThreadSummary) {
            return C18O.A0g(((ThreadSummary) obj).A0i);
        }
        if (obj instanceof PlatformSearchUserData) {
            return ((PlatformSearchUserData) obj).A05;
        }
        throw AbstractC10760Rg.A04("This is not a supported result type: ", obj.getClass().getCanonicalName());
    }

    @Override // p000X.HQC
    public ImmutableList B2N(Object obj) {
        EY5 ey5;
        Name name;
        if (obj instanceof User) {
            ey5 = this.A00;
            name = ((User) obj).A0a;
        } else {
            if (obj instanceof ThreadSummary) {
                EY5 ey52 = this.A00;
                ThreadSummary threadSummary = (ThreadSummary) obj;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String str = threadSummary.A1s;
                if (!AbstractC29281Ij.A09(str)) {
                    sbA0k.append(str);
                    sbA0k.append(" ");
                }
                Object objA0f = AbstractC93744aC.A0f(ey52.A00, 66270);
                ImmutableList immutableList = threadSummary.A1B;
                if (immutableList != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        ThreadParticipant threadParticipantA0O = ECH.A0O(c4ggA0e);
                        if (!C24750yX.areEqual(objA0f, C2NN.A00(threadParticipantA0O).f3830id)) {
                            String strA01 = C2NN.A01(threadParticipantA0O);
                            if (!AbstractC29281Ij.A09(strA01)) {
                                sbA0k.append(strA01);
                                sbA0k.append(" ");
                            }
                        }
                    }
                }
                return ((C208909wL) C273418w.A0D(ey52.A02)).A00(sbA0k.toString());
            }
            if (!(obj instanceof PlatformSearchData)) {
                throw AbstractC10760Rg.A04("This is not a supported result type: ", obj.getClass().getCanonicalName());
            }
            ey5 = this.A00;
            name = ((PlatformSearchData) obj).A01;
        }
        String str2 = name.firstName;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = name.lastName;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = name.displayName;
        return ((C208909wL) C273418w.A0D(ey5.A02)).A00(AbstractC10760Rg.A0o(str2, str3, str4 != null ? str4 : "", ' ', ' '));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    @Override // p000X.HQC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BNz(Object obj) {
        C34794GfR c34794GfR;
        if (obj instanceof User) {
            Integer num = ((User) obj).A10;
            if (num == null) {
                c34794GfR = EY5.A07;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    c34794GfR = EY5.A05;
                } else if (iIntValue == 2) {
                    c34794GfR = EY5.A09;
                }
            }
        } else {
            c34794GfR = obj instanceof ThreadSummary ? EY5.A06 : obj instanceof PlatformSearchUserData ? EY5.A08 : null;
        }
        return ((FFw) this.A00).A00.AJL(c34794GfR, obj);
    }
}
