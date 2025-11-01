package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;

/* renamed from: X.7uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168487uJ implements EA0 {
    public final ImmutableList A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ C168477uI A04;
    public final /* synthetic */ HeterogeneousMap A05;
    public final /* synthetic */ ImmutableList A06;

    public C168487uJ(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C168477uI c168477uI, HeterogeneousMap heterogeneousMap, ImmutableList immutableList) {
        this.A06 = immutableList;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A04 = c168477uI;
        this.A05 = heterogeneousMap;
        this.A01 = c0x0;
        this.A00 = C6S7.A00(immutableList);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
    @Override // p000X.EA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BsJ(View view, String str, int i) throws JSONException, NumberFormatException {
        boolean z;
        C9GJ c9gj;
        C24750yX.A0G(view, 1);
        C125125um c125125um = (C125125um) AbstractC272018e.A05(66084);
        A20 a20 = (A20) AbstractC272018e.A05(100203);
        C208489vQ c208489vQ = (C208489vQ) AbstractC272018e.A05(67294);
        Context context = view.getContext();
        if (!AbstractC31971Xk.A00(context)) {
            z = AbstractC40721qH.A00(context);
        }
        ThreadKey threadKey = this.A03;
        FbUserSession fbUserSession = this.A02;
        String strA01 = a20.A01(fbUserSession, threadKey, z, false);
        C168477uI c168477uI = this.A04;
        ImmutableList immutableList = this.A06;
        C5TV c5tv = (C5TV) AbstractC29061Hl.A06(fbUserSession, 49281);
        if (c5tv.A0P()) {
            if (((C41321rL) C272118f.A01(66086)).A0G(fbUserSession)) {
                c5tv.A04();
            }
        }
        ((C145146q2) AbstractC29061Hl.A06(fbUserSession, 67411)).A04(threadKey, null, null, immutableList, i);
        c208489vQ.A00("Thread", C0RG.A1O, strA01);
        if (i != 5) {
            throw AnonymousClass001.A0q("VoipCallTitlebarButtonListener can only handle voip (audio) call actions");
        }
        if (!threadKey.A1P() || !C18N.A1X(C1CO.A05(fbUserSession), 72343518600767484L)) {
            C168477uI.A00(view, fbUserSession, threadKey, c125125um, this.A00, strA01);
            return;
        }
        HeterogeneousMap heterogeneousMap = this.A05;
        AnonymousClass289 anonymousClass289 = C145786rG.A02;
        C145786rG c145786rG = (C145786rG) heterogeneousMap.A00(anonymousClass289);
        String strA0m = (c145786rG == null || (c9gj = c145786rG.A00) == null) ? null : c9gj.A0m();
        C145786rG c145786rG2 = (C145786rG) heterogeneousMap.A00(anonymousClass289);
        boolean zA00 = AbstractC202699jR.A00(fbUserSession, c145786rG2 != null ? c145786rG2.A01 : null);
        AbstractC78323kT.A00(EnumC78313kS.A18, null, null, null, C18O.A0x("marketplace_role", zA00 ? "seller" : "buyer"));
        C34231GDt c34231GDt = (C34231GDt) AbstractC272018e.A05(99688);
        c34231GDt.A01(fbUserSession, strA0m, new C29128Dnb(this, fbUserSession, c125125um, threadKey, view, c168477uI, strA01, 1), new C22413AlD(1, threadKey, fbUserSession, c34231GDt, immutableList, this.A01, zA00), zA00);
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
    }
}
