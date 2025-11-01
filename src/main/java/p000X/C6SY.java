package p000X;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.threadview.ThreadViewMessagesRecyclerView;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.6SY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6SY implements InterfaceC163687kr {
    public final /* synthetic */ C6SR A00;

    public C6SY(C6SR c6sr) {
        this.A00 = c6sr;
    }

    @Override // p000X.InterfaceC163687kr
    public void CZw(final ThreadKey threadKey) {
        boolean zAc4;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135506Ww c135506Ww = c6sr.A1E;
        Object obj = c135506Ww;
        if (c135506Ww != null) {
            c135506Ww.A01();
            C6SX c6sx = c6sr.A3U;
            Object obj2 = c6sr.A0F;
            obj = obj2;
            if (obj2 != null) {
                if (c6sr.A1N == EnumC40731qI.A03) {
                    zAc4 = false;
                } else {
                    zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(threadKey.A17() ? 36321176917788011L : 36321176917722474L);
                }
                c6sx.A00(new Runnable() { // from class: X.8fU
                    public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$6$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C6SY c6sy = this;
                        ThreadKey threadKey2 = threadKey;
                        C6SR c6sr2 = c6sy.A00;
                        ImmutableSet immutableSet2 = C6SR.A4C;
                        C02M.A05("DelegateAnnouncer.onThreadVisible", -2075526932);
                        C134316Sf c134316Sf = c6sr2.A3S;
                        c134316Sf.Ca8(threadKey2);
                        C02M.A00(796369044);
                        C134476Sv c134476Sv = c6sr2.A0y;
                        C181138fg c181138fgA04 = C6SR.A04(c6sr2);
                        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c134476Sv.A0N;
                        ((AbstractC90354Jp) c181138fgA04).A00 = threadViewMessagesRecyclerView;
                        C0AH.A0B(threadViewMessagesRecyclerView, c181138fgA04);
                        if (c6sr2.A2A == C02P.A0X) {
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putString("thread_id", C6SR.A0C(c6sr2));
                            ThreadKey threadKey3 = c6sr2.A0g;
                            bundleA0G.putLong("page_id", ThreadKey.A0q(threadKey3) ? threadKey3.A05 : -1L);
                            Activity activityA1Q = c6sr2.A1Q();
                            if (activityA1Q != null && activityA1Q.getIntent() != null) {
                                bundleA0G.putParcelable("activity_intent_extras", activityA1Q.getIntent().getExtras());
                            }
                            c6sr2.A3B.get();
                        }
                        c6sr2.A06 = 0L;
                        C6SR.A0d(c6sr2);
                        if (!C6SR.A03(c6sr2).equals(C60Y.A09)) {
                            c134316Sf.CHH(C6SR.A02(c6sr2).A08(), null);
                        }
                    }
                }, zAc4);
                return;
            }
        }
        AnonymousClass066.A00(obj);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163687kr
    public void CZx(ThreadKey threadKey) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6SX c6sx = c6sr.A3U;
        Future future = c6sx.A00;
        if (future != null) {
            future.cancel(false);
        }
        c6sx.A00 = null;
        C6SX c6sx2 = c6sr.A3T;
        Future future2 = c6sx2.A00;
        if (future2 != null) {
            future2.cancel(false);
        }
        c6sx2.A00 = null;
        c6sr.A3S.CZm(threadKey);
        ((Handler) c6sr.A3I.get()).removeCallbacksAndMessages(null);
        C181138fg c181138fgA04 = C6SR.A04(c6sr);
        ScheduledFuture scheduledFuture = ((AbstractC90354Jp) c181138fgA04).A03;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ((AbstractC90354Jp) c181138fgA04).A01.clear();
        ((AbstractC90354Jp) c181138fgA04).A00 = null;
        C6SR.A04(c6sr).A01 = null;
        C6SR.A04(c6sr).A00 = -1L;
        C135506Ww c135506Ww = c6sr.A1E;
        if (c135506Ww != null) {
            c135506Ww.A00();
        } else {
            AnonymousClass066.A00(c135506Ww);
            throw C0RU.createAndThrow();
        }
    }
}
