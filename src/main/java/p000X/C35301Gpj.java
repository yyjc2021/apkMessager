package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Future;

/* renamed from: X.Gpj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35301Gpj implements HPM {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C31768EsK A02;
    public final /* synthetic */ G65 A03;
    public final /* synthetic */ C35325Gq7 A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ Future A06;

    public C35301Gpj(FbUserSession fbUserSession, C31768EsK c31768EsK, G65 g65, C35325Gq7 c35325Gq7, String str, Future future, int i) {
        this.A04 = c35325Gq7;
        this.A06 = future;
        this.A02 = c31768EsK;
        this.A05 = str;
        this.A00 = i;
        this.A03 = g65;
        this.A01 = fbUserSession;
    }

    @Override // p000X.HPM
    public void C4G() {
        C35325Gq7 c35325Gq7 = this.A04;
        C30233EEf c30233EEf = (C30233EEf) c35325Gq7.A06.get();
        String str = this.A05;
        Integer num = C0RG.A01;
        c30233EEf.A08(str, num);
        if (c35325Gq7.A0F.equals(str) && c35325Gq7.A00 == this.A00) {
            c35325Gq7.A0D.BzG(new EMV(ImmutableList.copyOf((Collection) c35325Gq7.A0I), num), c35325Gq7, this.A03, str);
        }
    }

    @Override // p000X.HPM
    public void C5n(List list, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A06.cancel(true);
        C31768EsK c31768EsK = this.A02;
        if (c31768EsK != null) {
            c31768EsK.A00 = list.size();
        }
        C35325Gq7 c35325Gq7 = this.A04;
        G9E g9e = c35325Gq7.A09;
        if (g9e != null && !z4) {
            if (z2) {
                g9e.A00(c31768EsK, "issue server query end primary");
            }
            if (z3) {
                g9e.A00(c31768EsK, "issue server query end secondary");
            }
            if (z) {
                g9e.A00(c31768EsK, "issue server query end meta ai type ahead");
            }
        }
        String str = c35325Gq7.A0F;
        String str2 = this.A05;
        if (str.equals(str2)) {
            C30233EEf c30233EEf = (C30233EEf) c35325Gq7.A06.get();
            if (c30233EEf.A09 == str2.hashCode()) {
                C273418w.A0C(c30233EEf.A02).markerAnnotate(C30233EEf.A00(c30233EEf), c30233EEf.A09, "remote_fetch_cached", z4);
            }
        }
        int size = 0;
        if (z2) {
            while (true) {
                if (size >= list.size()) {
                    size = list.size();
                    break;
                }
                EEv eEv = (EEv) list.get(size);
                size++;
                if (Boolean.TRUE.equals(eEv.A03(C35340GqM.A00))) {
                    break;
                }
            }
        }
        ((C30233EEf) c35325Gq7.A06.get()).A05(size, str2, z2, z3, list.size(), z);
        if (c35325Gq7.A0F.equals(str2) && c35325Gq7.A00 == this.A00) {
            G65 g65 = this.A03;
            if (g65 != null) {
                g65.A0C = z2;
                g65.A0D = z3;
                G8Y g8y = g65.A01;
                if (g8y != null && g8y.A00(str2)) {
                    return;
                }
            }
            c35325Gq7.A05.get();
            if (!C18N.A1X(C1CO.A05(this.A01), 72342084082082004L) || (!(z3 || z) || z2)) {
                if (z4 && list.isEmpty()) {
                    return;
                }
                c35325Gq7.A0I = list;
                c35325Gq7.A0D.BzG(new EMV(ImmutableList.copyOf((Collection) list), z3 ? C0RG.A0C : C0RG.A0j), c35325Gq7, g65, str2);
            }
        }
    }
}
