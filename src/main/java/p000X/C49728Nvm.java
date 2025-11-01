package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.payments.p2p.messenger.common.idv.IdvPhaseLifecycleData;
import com.facebook.payments.p2p.phases.PaymentPhaseWrapper;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nvm */
/* loaded from: classes9.dex */
public final class C49728Nvm implements OY8 {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public J8F A03;
    public C6UO A04;
    public String A05;
    public boolean A06;

    private MZ1 A00() {
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        ImmutableMap immutableMap2 = immutableMap;
        String str = (String) AbstractC272018e.A09(this.A02, 66270);
        C2N6.A07(str, "userId");
        String str2 = this.A05;
        C7BY c7by = this.A04.A00;
        String str3 = c7by != null ? c7by.A04 : null;
        J8F j8f = this.A03;
        if (j8f != null) {
            immutableMap2 = j8f.A01;
            C2N6.A07(immutableMap2, "userInput");
            immutableMap = j8f.A00;
            C2N6.A07(immutableMap, "inputFiles");
        }
        MZ1 mz1 = new MZ1();
        C2N6.A07(immutableMap, "inputFiles");
        mz1.A00 = immutableMap;
        mz1.A02 = "MOR_P2P_TRANSFER";
        mz1.A03 = "P2P";
        mz1.A04 = str2;
        mz1.A05 = str3;
        C2N6.A07(str, "userId");
        mz1.A06 = str;
        C2N6.A07(immutableMap2, "userInput");
        mz1.A01 = immutableMap2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mz1;
    }

    @Override // p000X.OY8
    public void Be3(Bundle bundle, Bundle bundle2) {
    }

    @Override // p000X.OY8
    public ListenableFuture CJm(ImmutableList immutableList) {
        InterfaceC76673fl interfaceC76673fl = this.A02;
        FbUserSession fbUserSessionA0F = ECI.A0F(interfaceC76673fl);
        SettableFuture settableFutureA00 = ((C49190Nix) C1C7.A03(interfaceC76673fl, fbUserSessionA0F, 132106)).A00(A00());
        return ECI.A0o(this.A01, new O48(2, fbUserSessionA0F, immutableList, this), settableFutureA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OY8
    public ListenableFuture Ci6(PaymentPhaseWrapper paymentPhaseWrapper) {
        if (paymentPhaseWrapper != null && paymentPhaseWrapper.A01 != null && !AbstractC44812L6r.A0t(paymentPhaseWrapper.A00).isEmpty()) {
            Preconditions.checkArgument("IDV".equals(paymentPhaseWrapper.A00.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentPhaseType", -310905986)));
            IdvPhaseLifecycleData idvPhaseLifecycleData = paymentPhaseWrapper.A01;
            Preconditions.checkNotNull(idvPhaseLifecycleData);
            this.A05 = idvPhaseLifecycleData.A00;
            this.A06 = idvPhaseLifecycleData.A01;
            return new C1FJ(paymentPhaseWrapper);
        }
        InterfaceC76673fl interfaceC76673fl = this.A02;
        FbUserSession fbUserSessionA0F = ECI.A0F(interfaceC76673fl);
        C6UO c6uo = this.A04;
        MZp mZpA04 = C45074LNr.A04("init");
        mZpA04.A01(MLA.A0E);
        c6uo.A06(mZpA04);
        boolean z = false;
        if (paymentPhaseWrapper != null) {
            ImmutableList immutableListA0t = AbstractC44812L6r.A0t(paymentPhaseWrapper.A00);
            if (!immutableListA0t.isEmpty() && "IDV".equals(((C58462jc) immutableListA0t.get(0)).A1M()) && ((TreeJNI) immutableListA0t.get(0)).getBooleanValue(-1691448151)) {
                z = true;
            }
        }
        this.A06 = z;
        SettableFuture settableFutureA00 = ((C49190Nix) C1C7.A03(interfaceC76673fl, fbUserSessionA0F, 132106)).A00(A00());
        return ECI.A0o(this.A01, new O46(this, fbUserSessionA0F, 2), settableFutureA00);
    }

    @Override // p000X.OY8
    public void Cth(Bundle bundle) {
    }
}
