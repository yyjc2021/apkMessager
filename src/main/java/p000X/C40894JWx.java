package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.api.negativefeedback.NegativeFeedbackActionMethod$Params;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.guidedaction.GuidedActionItem;

/* renamed from: X.JWx */
/* loaded from: classes8.dex */
public final class C40894JWx {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;

    public static void A00(FbUserSession fbUserSession, C39214IjK c39214IjK) {
        C39214IjK.A00(fbUserSession, c39214IjK, C0RG.A00);
        AbstractC165607oQ.A1D(c39214IjK.getContext(), 2132023439, 0);
    }

    public void A01(Context context, FbUserSession fbUserSession, GuidedActionItem guidedActionItem, C39214IjK c39214IjK) {
        JKH jkh = (JKH) AbstractC272018e.A07(context, 115380);
        String str = guidedActionItem.A08;
        Bundle bundleA0C = AbstractC22356AkH.A0C(fbUserSession, 0);
        NegativeFeedbackActionMethod$Params negativeFeedbackActionMethod$Params = new NegativeFeedbackActionMethod$Params();
        negativeFeedbackActionMethod$Params.A00 = str;
        bundleA0C.putParcelable("negativeFeedbackActionParams", new OpaqueParcelable(negativeFeedbackActionMethod$Params));
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0C, fbUserSession, CallerContext.A0B("NegativeFeedbackPostService"), (BlueServiceOperationFactory) C273418w.A0D(jkh.A00), C18M.A00(102), 2002932556), true);
        C24750yX.A0C(c1ezA00);
        AbstractC36439HSu.A0b(this.A04).A04(new C188778v3(new EZ1(0, fbUserSession, this, c39214IjK), 0), c1ezA00, EnumC39716Itl.A01);
    }
}
