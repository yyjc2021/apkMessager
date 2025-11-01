package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.threads.RelatedPageThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KJG implements C4LW {

    /* renamed from: $t */
    public final int f2440$t;
    public final Object A00;

    @NeverInline
    public KJG(Object obj, int i) {
        this.f2440$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        switch (this.f2440$t) {
            case 0:
                str = "MarketplaceBannerObserver";
                str2 = "item onFailure: ";
                break;
            case 1:
                str = "MarketplaceBannerObserver";
                str2 = "msg onFailure: ";
                break;
            case 2:
            default:
                return;
            case 3:
                C24750yX.A0G(th, 0);
                C18N.A0I(((C138226de) this.A00).A00).softReport("EphemeralMediaActionMutationHelper", "Failed to execute ephemeral media action by GraphQL request. ", th);
                return;
        }
        C18960nH.A0I(str, str2, th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C135236Vt c135236Vt;
        LithoView lithoView;
        MessageSuggestedReply messageSuggestedReply;
        String str;
        switch (this.f2440$t) {
            case 0:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                if (interfaceC50532OXf != null) {
                    c135236Vt = ((C7SZ) this.A00).A05;
                    C58462jc c58462jc = (C58462jc) interfaceC50532OXf.BAr();
                    if (c135236Vt.A06 != null) {
                        if (c58462jc != null) {
                            c135236Vt.A04 = c58462jc;
                            ((C6WK) c135236Vt.A0I.get()).A01(c135236Vt.A04);
                        }
                        if (c135236Vt.A01 != null) {
                            lithoView = c135236Vt.A06;
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                InterfaceC50532OXf interfaceC50532OXf2 = (InterfaceC50532OXf) obj;
                if (interfaceC50532OXf2 == null) {
                    return;
                }
                c135236Vt = ((C7SZ) this.A00).A05;
                C58462jc c58462jc2 = (C58462jc) interfaceC50532OXf2.BAr();
                if (c58462jc2 != null) {
                    c135236Vt.A05 = c58462jc2;
                    ((C6WK) c135236Vt.A0I.get()).A02(c135236Vt.A05);
                    C6W2 c6w2 = c135236Vt.A0V;
                    C58462jc c58462jc3 = c135236Vt.A05;
                    c6w2.D1K(c58462jc3);
                    C58462jc c58462jcA0K = C18N.A0K(c58462jc3, 869797367, -538753547);
                    if (c58462jcA0K != null) {
                        String strA0m = c58462jcA0K.A0m();
                        ((C7LA) c6w2).A04 = strA0m;
                        ((C7LA) c135236Vt.A0W).A04 = strA0m;
                        ((C7LA) c135236Vt.A0X).A04 = strA0m;
                        c135236Vt.A0g.A02 = strA0m;
                        c135236Vt.A0f.A02 = strA0m;
                    }
                }
                lithoView = c135236Vt.A06;
                if (lithoView == null || c135236Vt.A01 == null) {
                    return;
                }
                break;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                if (threadSummary == null || (messageSuggestedReply = threadSummary.A0b) == null) {
                    return;
                }
                C135106Vg c135106Vg = (C135106Vg) this.A00;
                RelatedPageThreadData relatedPageThreadData = threadSummary.A0s;
                c135106Vg.A09 = relatedPageThreadData != null ? relatedPageThreadData.A04 : null;
                if (!c135106Vg.A0K.contains(messageSuggestedReply) && (str = messageSuggestedReply.A01) != null && str.length() != 0) {
                    c135106Vg.A0J.add(messageSuggestedReply);
                }
                C135106Vg.A01(c135106Vg);
                return;
            case 5:
                JQN jqn = (JQN) this.A00;
                Iterator it = jqn.A01.iterator();
                while (it.hasNext()) {
                    jqn.A00.A0K.remove(it.next());
                }
                return;
        }
        c135236Vt.A06.A10(C135236Vt.A01(c135236Vt.A01, AbstractC22352AkD.A0L(lithoView.getContext()), c135236Vt));
    }
}
