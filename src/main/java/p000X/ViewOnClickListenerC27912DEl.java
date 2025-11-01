package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.business.agent.plugins.biim.hintcard.AiAgentComposerBlockHintCardImplementation;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogFragment;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.composer.topsheet.event.ClearTopSheetEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.DEl */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27912DEl implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1175$t;
    public final Object A00;

    public ViewOnClickListenerC27912DEl(Object obj, int i) {
        this.f1175$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        switch (this.f1175$t) {
            case 0:
                iA05 = C0DX.A05(1440877069);
                ((C4H5) this.A00).ARf(ClearTopSheetEvent.A00);
                i = -1937394066;
                break;
            case 1:
                iA05 = C0DX.A05(-2079186894);
                AiAgentComposerBlockHintCardImplementation aiAgentComposerBlockHintCardImplementation = (AiAgentComposerBlockHintCardImplementation) this.A00;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "bm_genai_agent_event");
                if (c62112rgA0A.isSampled()) {
                    ThreadSummary threadSummary = aiAgentComposerBlockHintCardImplementation.A02.A03;
                    String strValueOf = String.valueOf((threadSummary == null || (threadKey2 = threadSummary.A0i) == null) ? null : Long.valueOf(threadKey2.A02));
                    c62112rgA0A.A7f("event_type", "click");
                    c62112rgA0A.A7f("ui_component", "business_takeover");
                    c62112rgA0A.A7f("ui_surface", "threadview");
                    c62112rgA0A.A7f("consumer_id", strValueOf);
                    c62112rgA0A.Beo();
                }
                C24750yX.A0C(view.getContext());
                ThreadSummary threadSummary2 = aiAgentComposerBlockHintCardImplementation.A02.A03;
                if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null) {
                    String strValueOf2 = String.valueOf(threadKey.A05);
                    C2N6.A07(strValueOf2, "pageId");
                    String strA0g = C18O.A0g(threadKey);
                    C2N6.A07(strA0g, "threadId");
                    String strA15 = AbstractC93734aB.A15(threadKey);
                    C2N6.A07(strA15, "userId");
                    AiAgentTakeOverBottomSheetDialogModel aiAgentTakeOverBottomSheetDialogModel = new AiAgentTakeOverBottomSheetDialogModel();
                    C2N6.A07(strValueOf2, "pageId");
                    aiAgentTakeOverBottomSheetDialogModel.A00 = strValueOf2;
                    C2N6.A07(strA0g, "threadId");
                    aiAgentTakeOverBottomSheetDialogModel.A01 = strA0g;
                    C2N6.A07(strA15, "userId");
                    aiAgentTakeOverBottomSheetDialogModel.A02 = strA15;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("AiAgentTakeOverBottomSheetDialogModel", new OpaqueParcelable(aiAgentTakeOverBottomSheetDialogModel));
                    AiAgentTakeOverBottomSheetDialogFragment aiAgentTakeOverBottomSheetDialogFragment = new AiAgentTakeOverBottomSheetDialogFragment();
                    aiAgentTakeOverBottomSheetDialogFragment.setArguments(bundleA0G);
                    aiAgentTakeOverBottomSheetDialogFragment.A0x(aiAgentComposerBlockHintCardImplementation.A01, "AiAgentTakeOverBottomSheetDialogFragment");
                }
                i = 491959083;
                break;
            case 2:
                iA05 = C0DX.A05(1063998013);
                B0O b0o = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A0k, b0o);
                GS7.A02(b0o);
                AbstractC35411fv.A03(AbstractC22353AkE.A09((C2H4) this.A00), true);
                i = -207694511;
                break;
            default:
                iA05 = C0DX.A05(1431602754);
                C27638Cz5.A00((C27638Cz5) this.A00);
                i = 313010270;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
