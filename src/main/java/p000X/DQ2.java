package p000X;

import android.content.Context;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class DQ2 implements C45J {

    /* renamed from: $t */
    public final int f1268$t;
    public final Object A00;

    public DQ2(Object obj, int i) {
        this.f1268$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C45J
    public final void Buc() {
        String str;
        switch (this.f1268$t) {
            case 0:
                C07 c07 = (C07) ((C25194Brz) this.A00).A05;
                C22367AkT c22367AkT = c07.A08;
                if (c22367AkT != null) {
                    Context context = c07.A00;
                    InterfaceC875145m interfaceC875145m = c07.A03;
                    AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
                    c22367AkT.A0J(context, aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, interfaceC875145m);
                }
                DAQ.A01("search_result_clicked", 283782991);
                return;
            case 1:
                B6A b6a = (B6A) this.A00;
                b6a.A0F = true;
                B6A.A04(b6a);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b6a.A04);
                B6A.A02(b6a);
                if (b6a.A02 == null) {
                    str = "fbUserSession";
                } else {
                    b6a.requireContext();
                    CZR czr = b6a.A06;
                    str = "groupMembersViewData";
                    if (czr != null) {
                        ThreadKey threadKeyA01 = czr.A01();
                        CZR czr2 = b6a.A06;
                        if (czr2 != null) {
                            ThreadSummary threadSummaryA02 = czr2.A02();
                            int iA0A = AbstractC165627oS.A0A(interfaceC875145mA00, threadKeyA01, 2);
                            AbstractC272018e.A05(81953);
                            if (threadSummaryA02.A0g == null) {
                                throw AnonymousClass001.A0O();
                            }
                            String strA0y = AbstractC22353AkE.A0y(threadSummaryA02);
                            Integer num = C0RG.A0C;
                            C18O.A1N(strA0y, iA0A, num);
                            AbstractC33027Fif.A00(interfaceC875145mA00, null, threadKeyA01, threadSummaryA02, num, strA0y, "sessionId", AnonymousClass001.A0t(), AnonymousClass001.A0t(), false);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                return;
        }
    }
}
