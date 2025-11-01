package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.workmessaging.fragment.WorkMessagingFragmentWrapperActivity;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GuF */
/* loaded from: classes7.dex */
public final class C35552GuF implements InterfaceC22216Aht {
    public final C273418w A02 = AbstractC165607oQ.A0M();
    public final C273418w A01 = C273318u.A00(100646);
    public final C273418w A03 = C273318u.A00(148043);
    public final C273418w A00 = C273318u.A00(148142);

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsxA01 = GSX.A01();
        GSX.A04(gsxA01, FN2.A0n);
        gsxA01.A04 = parcelable;
        gsxA01.A03 = 2132025817;
        GSX.A03(EnumC34131dQ.A2H, AbstractC165617oR.A0D(this.A02), gsxA01);
        return GSX.A00(gsxA01, "select_and_copy");
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Select and Copy";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0n;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C18O.A1P(context, 0, message);
        C34360GJv.A00((C34360GJv) C273418w.A0D(this.A01), FN2.A0n);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        ImmutableList immutableList = C2A7.A06;
        String strA07 = C2A7.A07(fbUserSessionA08, message, false);
        if (strA07 != null) {
            C273418w.A0G(this.A00);
            Bundle bundle = new Bundle(1);
            bundle.putString("SELECT_AND_COPY_TEXT", strA07);
            C24750yX.A0G(C0RG.A0Y, 1);
            Intent intentA0E = C18N.A0E(context, WorkMessagingFragmentWrapperActivity.class);
            intentA0E.putExtra("WMFragmentWrapper_FragmentKey", 4);
            intentA0E.putExtra("WMFragmentWrapper_FragmentArgs", bundle);
            intentA0E.putExtra("WMFragmentWrapper_FragmentTag", (String) null);
            AbstractC22359AkK.A16(context, intentA0E);
        }
        return false;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, context, message);
        AbstractC165617oR.A19(this.A03, AbstractC93764aE.A08(context), 0);
        if (!C18N.A1X(C1CO.A08(), 36322946444185129L) || C2A7.A0u(message) || ((threadSummary != null && ThreadKey.A0k(threadSummary.A0i)) || !(!AbstractC29281Ij.A0A(C2A7.A07(r4, message, false))))) {
            return false;
        }
        return zA0Q;
    }
}
