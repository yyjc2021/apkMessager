package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.common.NavigateToThreadView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GLF {
    public final /* synthetic */ EWB A00;

    public GLF(EWB ewb) {
        this.A00 = ewb;
    }

    public static void A00(EWB ewb) {
        FbUserSession fbUserSession = ewb.A09;
        if (((C5TV) AbstractC29061Hl.A06(fbUserSession, 49281)).A0G.A03) {
            C5TV c5tv = (C5TV) AbstractC29061Hl.A06(fbUserSession, 49281);
            c5tv.A06 = false;
            ((EFF) c5tv.A0F.get()).A01();
        }
    }

    public void A01(ThreadSummary threadSummary, ImmutableList immutableList, Long l, String str, String str2, boolean z) {
        EWB ewb = this.A00;
        Context context = ewb.getContext();
        if (!ewb.isAdded() || context == null || str == null || threadSummary == null || str2 == null || immutableList == null) {
            return;
        }
        C27487Cvw c27487Cvw = (C27487Cvw) C273418w.A0D(ewb.A0D);
        AbstractC93744aC.A0O(c27487Cvw.A01).flowEndSuccess(c27487Cvw.A00);
        G5q g5q = ewb.A05;
        if (g5q != null) {
            g5q.A07 = str;
            g5q.A01 = threadSummary;
            g5q.A06 = str2;
            g5q.A04 = l;
            g5q.A02 = immutableList;
            g5q.A0B = z;
        }
        if (ewb.A07 != C0RG.A0N) {
            GC0 gc0 = ewb.A06;
            if (gc0 != null) {
                gc0.A01();
            }
            C273418w.A0G(ewb.A0E);
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            C24750yX.A0G(C0RG.A0C, 2);
            C144996pk.A00(new NavigateToThreadView(str2.hashCode()));
            C62082rd c62082rd = ewb.A02;
            FbUserSession fbUserSession = ewb.A09;
            if (fbUserSession != null) {
                GC0 gc0A00 = GC0.A00(context, fbUserSession, c62082rd, threadKeyA0b, immutableList, l, threadSummary.A1V, str, str2, "message_search");
                ewb.A06 = gc0A00;
                gc0A00.A02();
                G5q g5q2 = ewb.A05;
                if (g5q2 != null) {
                    g5q2.A08 = true;
                }
                if (EWB.A05(ewb, ewb.A07)) {
                    ewb.dismiss();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A02(ThreadSummary threadSummary, String str, int i) {
        String str2;
        EWB ewb = this.A00;
        if (!ewb.isAdded() || str == null || threadSummary == null) {
            return;
        }
        G5q g5q = ewb.A05;
        if (g5q != null) {
            g5q.A07 = str;
            g5q.A01 = threadSummary;
            g5q.A00 = i;
        }
        ThreadKey threadKey = threadSummary.A0i;
        AbstractC22360AkL.A1B(ewb.A0F, threadKey);
        C62082rd ewe = threadKey.A15() ? new EWE() : new EWD();
        ewb.A00 = ewe;
        if (ewe instanceof HQF) {
            C24750yX.A0K(ewe, "null cannot be cast to non-null type com.facebook.messaging.search.messages.interfaces.MessageSearchMessageListInterface");
            ((HQF) ewe).D3m(threadSummary, str);
            LifecycleOwner lifecycleOwner = ewb.A00;
            C24750yX.A0K(lifecycleOwner, "null cannot be cast to non-null type com.facebook.messaging.search.messages.interfaces.MessageSearchMessageListInterface");
            HQF hqf = (HQF) lifecycleOwner;
            G5q g5q2 = ewb.A05;
            if (g5q2 == null || (str2 = g5q2.A05) == null) {
                str2 = "";
            }
            hqf.Cyl(str2);
        }
        Integer num = ewb.A07;
        Integer num2 = C0RG.A0C;
        if (num != num2) {
            ewb.A07 = num2;
            EWB.A04(ewb, num2);
            Fragment fragment = ewb.A00;
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(ewb);
            c0a7A0L.A0F(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f01006e, R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f01006e);
            if (fragment != null) {
                c0a7A0L.A0S(fragment, "message_search_thread_message_list_fragment", R.id._name_removed__res_0x7f0b0e2c);
                c0a7A0L.A0X("message_search_thread_message_list_fragment");
                c0a7A0L.A06();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03() {
        Integer num;
        G5q g5q;
        G5q g5q2;
        String str;
        ThreadSummary threadSummary;
        String str2;
        ThreadSummary threadSummary2;
        EWB ewb = this.A00;
        int iIntValue = ewb.A07.intValue();
        if (iIntValue != 3) {
            if (iIntValue == 2) {
                if (ewb.A03 != null) {
                    GE7 ge7A02 = EWB.A02(ewb);
                    G5q g5q3 = ewb.A05;
                    if (g5q3 != null) {
                        str2 = g5q3.A07;
                        threadSummary2 = g5q3.A01;
                    } else {
                        str2 = null;
                        threadSummary2 = null;
                    }
                    ge7A02.A04(threadSummary2, str2);
                }
                A00(ewb);
                G5q g5q4 = ewb.A05;
                if (g5q4 == null || !g5q4.A0A) {
                    ewb.getChildFragmentManager().A1O("message_search_thread_list_fragment", 0);
                    G5q g5q5 = ewb.A05;
                    if (g5q5 == null || g5q5.A07 == null) {
                        if (ewb.A01 != null) {
                            GE7 ge7A022 = EWB.A02(ewb);
                            G5q g5q6 = ewb.A05;
                            ge7A022.A05(null, g5q6 != null ? g5q6.A07 : null);
                        }
                    }
                    num = C0RG.A01;
                    ewb.A07 = num;
                    EWB.A04(ewb, num);
                    return true;
                }
                EWB.A03(ewb, C0RG.A00);
                return false;
            }
            if (iIntValue == 1 && ewb.A01 != null) {
                GE7 ge7A023 = EWB.A02(ewb);
                G5q g5q7 = ewb.A05;
                ge7A023.A05(null, g5q7 != null ? g5q7.A07 : null);
            }
            ewb.getChildFragmentManager().A1O("message_search_thread_list_fragment", 0);
            EWB.A03(ewb, C0RG.A00);
            return false;
        }
        G5q g5q8 = ewb.A05;
        if (g5q8 != null) {
            if (!g5q8.A09) {
                g5q8.A02 = null;
                if (g5q8.A0B) {
                    ewb.getChildFragmentManager().A1O("message_search_thread_list_fragment", 0);
                    G5q g5q9 = ewb.A05;
                    if (g5q9 == null || g5q9.A07 == null) {
                    }
                    num = C0RG.A01;
                    ewb.A07 = num;
                    EWB.A04(ewb, num);
                    return true;
                }
                if (ewb.A03 != null) {
                    GE7 ge7A024 = EWB.A02(ewb);
                    G5q g5q10 = ewb.A05;
                    if (g5q10 != null) {
                        str = g5q10.A07;
                        threadSummary = g5q10.A01;
                    } else {
                        str = null;
                        threadSummary = null;
                    }
                    ge7A024.A04(threadSummary, str);
                }
                A00(ewb);
                g5q = ewb.A05;
                if (g5q != null || !g5q.A0A) {
                    ewb.getChildFragmentManager().A1O("message_search_thread_list_fragment", 0);
                    g5q2 = ewb.A05;
                    if (g5q2 != null || g5q2.A07 == null) {
                        if (ewb.A01 != null) {
                            GE7 ge7A025 = EWB.A02(ewb);
                            G5q g5q11 = ewb.A05;
                            ge7A025.A05(null, g5q11 != null ? g5q11.A07 : null);
                        }
                        ewb.getChildFragmentManager().A1O("message_search_thread_list_fragment", 0);
                    }
                    num = C0RG.A01;
                    ewb.A07 = num;
                    EWB.A04(ewb, num);
                    return true;
                }
            }
            EWB.A03(ewb, C0RG.A00);
            return false;
        }
        ewb.getChildFragmentManager().A1O("message_search_thread_message_list_fragment", 0);
        G5q g5q12 = ewb.A05;
        if (g5q12 != null && g5q12.A01 != null) {
            num = C0RG.A0C;
            ewb.A07 = num;
            EWB.A04(ewb, num);
            return true;
        }
        if (ewb.A03 != null) {
        }
        A00(ewb);
        g5q = ewb.A05;
        if (g5q != null) {
        }
        ewb.getChildFragmentManager().A1O("message_search_thread_list_fragment", 0);
        g5q2 = ewb.A05;
        if (g5q2 != null) {
        }
        if (ewb.A01 != null) {
        }
        ewb.getChildFragmentManager().A1O("message_search_thread_list_fragment", 0);
        EWB.A03(ewb, C0RG.A00);
        return false;
    }
}
