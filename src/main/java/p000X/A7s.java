package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.activity.SafetyDetectionSettingsActivity;
import com.facebook.messaging.wellbeing.unknowncontact.scams.marketplace.plugins.hintcard.ScamMarketplaceHintCardImplementation;
import com.facebook.msys.mci.PrivacyContext;

/* loaded from: classes5.dex */
public final class A7s implements View.OnClickListener {

    /* renamed from: $t */
    public final int f730$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public A7s(int i, Object obj, Object obj2, Object obj3) {
        this.f730$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        ThreadKey threadKey;
        switch (this.f730$t) {
            case 0:
                iA05 = C0DX.A05(650108821);
                ((C9WV) AbstractC29061Hl.A06((AnonymousClass473) this.A01, 67740)).A00(EnumC177648We.A04, (ThreadKey) this.A02);
                View.OnClickListener onClickListener = (View.OnClickListener) this.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                i = -1049665204;
                break;
            case 1:
                iA05 = C0DX.A05(-1563938733);
                ((C34417GQj) AbstractC29061Hl.A06((AnonymousClass473) this.A01, 99643)).A05(FOB.SCAM_DETECTION_ON_SHEET, (ThreadKey) this.A02);
                AbstractC272018e.A05(148068);
                Context context = (Context) this.A00;
                C18O.A0M().A0B(context, new Intent(context, (Class<?>) SafetyDetectionSettingsActivity.class));
                i = -152918260;
                break;
            case 2:
                iA05 = C0DX.A05(-1887247501);
                ScamMarketplaceHintCardImplementation scamMarketplaceHintCardImplementation = (ScamMarketplaceHintCardImplementation) this.A02;
                C273418w.A0G(scamMarketplaceHintCardImplementation.A03);
                ThreadSummary threadSummary = scamMarketplaceHintCardImplementation.A04;
                Long lA12 = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : AbstractC165607oQ.A12(threadKey);
                C51012Nm c51012Nm = (C51012Nm) this.A00;
                C21j c21j = c51012Nm.A04;
                C24750yX.A0G(c21j, 1);
                PrivacyContext privacyContextA0g = AbstractC165637oT.A0g();
                String string = c21j == C21j.A0E ? "messenger_thread_view" : c21j.toString();
                if (string == null) {
                    string = "";
                }
                AbstractC210449zv.A00(privacyContextA0g, string, AbstractC93724aA.A00(1308), AbstractC93754aD.A0A(lA12));
                C182778iv c182778iv = (C182778iv) this.A01;
                long[] jArr = {c51012Nm.A01};
                synchronized (c182778iv) {
                    C0K4 c0k4 = c182778iv.A01;
                    C06F c06fAQD = ((InterfaceC056402f) c0k4.getValue()).AQD();
                    long j = jArr[0];
                    InterfaceC056402f interfaceC056402f = (InterfaceC056402f) c0k4.getValue();
                    String strValueOf = String.valueOf(j);
                    c06fAQD.A09(AbstractC10760Rg.A0k("safety_interventions_prefs_", Uri.encode(strValueOf), "_dismiss_counter"), interfaceC056402f.getLong(AbstractC10760Rg.A0k("safety_interventions_prefs_", Uri.encode(strValueOf), "_dismiss_counter"), 0L) + 1);
                    c06fAQD.A0D();
                }
                C135196Vp c135196Vp = scamMarketplaceHintCardImplementation.A05;
                if (c135196Vp != null) {
                    c135196Vp.A00();
                }
                i = 1607667790;
                break;
            default:
                return;
        }
        C0DX.A0B(i, iA05);
    }
}
