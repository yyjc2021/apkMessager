package p000X;

import android.content.res.Resources;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchStart;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Grk */
/* loaded from: classes7.dex */
public final class C35420Grk implements InterfaceC36305HNg {

    /* renamed from: $t */
    public final int f1909$t;
    public final Object A00;

    public C35420Grk(Object obj, int i) {
        this.f1909$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00f8  */
    @Override // p000X.InterfaceC36305HNg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Cbq() throws Resources.NotFoundException {
        boolean z;
        C5TV c5tv;
        switch (this.f1909$t) {
            case 0:
                EW3 ew3 = (EW3) this.A00;
                C34554GbR c34554GbR = ew3.A03;
                String str = "viewModelController";
                if (c34554GbR != null) {
                    String str2 = c34554GbR.A0C;
                    if (str2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str3 = ew3.A0D;
                    if (str3 != null) {
                        c34554GbR.A01(str2, str3);
                        return;
                    }
                    str = "sessionId";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                F2j f2j = (F2j) this.A00;
                f2j.A06.A06(F2j.A03(f2j));
                F2j.A0B(f2j, f2j.A0C, true);
                return;
            case 2:
                F2m f2m = (F2m) this.A00;
                F2m.A0O(f2m, F2m.A06(f2m));
                f2m.A1Y().A03(ImmutableList.copyOf((Collection) f2m.A1A), F2m.A06(f2m));
                return;
            case 3:
                C30607EVz c30607EVz = ((C34959GiC) this.A00).A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                c30607EVz.A0B.get();
                c30607EVz.A0K.A02();
                C30607EVz.A0E(c30607EVz);
                return;
            case 4:
                C30230EEb c30230EEb = (C30230EEb) this.A00;
                if (c30230EEb.A0A != null) {
                    if (C18N.A1X(C41321rL.A01(ECH.A0R(c30230EEb.A0Q)), 36324149036471560L) && (c5tv = c30230EEb.A08) != null) {
                        c5tv.A0J(FLC.A06, C18N.A0l(c30230EEb.A0H.length()));
                    }
                    C33881FxW c33881FxW = c30230EEb.A0A;
                    if (c33881FxW != null) {
                        C30229EEa c30229EEa = c33881FxW.A00;
                        String str4 = c30229EEa.A0f;
                        if (str4 != null) {
                            if (c30229EEa.A1X() != AbstractC33070FjS.A00(C0RG.A04) || c30229EEa.A05 == null) {
                                z = false;
                                C30229EEa.A0Q(c30229EEa, str4, true, false, z);
                            } else {
                                C30229EEa.A02(c30229EEa);
                                if (c30229EEa.A05 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                z = true;
                                if (!C18N.A1X(C1CO.A03(), 72342084081688783L)) {
                                }
                                C30229EEa.A0Q(c30229EEa, str4, true, false, z);
                            }
                        }
                        c30229EEa.A0k = true;
                        C30229EEa.A0K(c30229EEa);
                    }
                }
                C30230EEb.A01(null, c30230EEb, null, false);
                return;
            default:
                EWD ewd = (EWD) this.A00;
                LithoView lithoView = ewd.A01;
                if (lithoView != null) {
                    lithoView.A12(null);
                }
                InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                String str5 = ewd.A05;
                ThreadSummary threadSummary = ewd.A03;
                interfaceC875945wA00.Cjl(new SearchInConversationQuerySearchStart(ewd.A02, threadSummary != null ? threadSummary.A1Y : null, str5));
                EWD.A01(ewd);
                return;
        }
    }
}
