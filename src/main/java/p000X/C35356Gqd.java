package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.Gqd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35356Gqd implements HQE {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public H7M A05;
    public ImmutableSet A06;
    public String A07;

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return ClientDataSourceIdentifier.A0r;
    }

    @Override // p000X.HQE
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) {
        ImmutableList immutableListBuild;
        String str = (String) obj;
        if (AbstractC29281Ij.A09(str)) {
            return ImmutableList.m410of();
        }
        String strTrim = str.trim();
        ImmutableSet immutableSet = this.A06;
        if (immutableSet.isEmpty()) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = ((GT2) this.A04.get()).A07(this.A01, immutableSet, strTrim, -1).iterator();
            while (it.hasNext()) {
                C30246EEu c30246EEuApply = this.A05.apply((C34181GBe) it.next());
                if (c30246EEuApply != null) {
                    builder.add((Object) c30246EEuApply);
                }
            }
            immutableListBuild = builder.build();
        }
        C35403GrT c35403GrT = (C35403GrT) AbstractC272018e.A07(this.A00, 98622);
        C35404GrU c35404GrU = (C35404GrU) AbstractC272018e.A07(this.A00, 98623);
        if (C18N.A1X(C1CO.A08(), 36319338671717592L)) {
            C24750yX.A0G(c35404GrU, 1);
            immutableListBuild = (immutableListBuild == null || immutableListBuild.isEmpty()) ? ImmutableList.m410of() : EEX.A00(immutableListBuild, new C190528y9(c35404GrU, 39), 17);
            C24750yX.A0F(immutableListBuild);
        }
        ImmutableList immutableListA00 = AbstractC33283Fmx.A00(c35403GrT, immutableListBuild);
        if (((C180958fI) this.A03.get()).A02()) {
            C32915Fei c32915Fei = (C32915Fei) this.A02.get();
            C24750yX.A0G(immutableListA00, 1);
            if (!AbstractC18130li.A0Q(str)) {
                C35918H7i c35918H7i = (C35918H7i) C273418w.A0D(c32915Fei.A01);
                String strA0r = AbstractC93744aC.A0r(str);
                C24750yX.A0G(strA0r, 0);
                c35918H7i.A03 = strA0r;
                return C18N.A0d(AbstractC1072852c.A00((C35918H7i) C273418w.A0D(c32915Fei.A01), immutableListA00));
            }
        }
        return immutableListA00;
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return this.A07;
    }
}
