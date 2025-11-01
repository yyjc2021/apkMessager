package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import p000X.C18O;
import p000X.C43591vq;
import p000X.C43651vw;

/* renamed from: X.6Vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135106Vg implements CallerContextable {
    public static final String __redex_internal_original_name = "MessageSuggestionBarController";
    public int A00;
    public View.OnTouchListener A01;
    public ViewGroup A02;
    public LinearLayoutManager A03;
    public RecyclerView A04;
    public ThreadKey A05;
    public C135776Ye A06;
    public MigColorScheme A07;
    public C43961wV A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public int A0C;
    public final Context A0D;
    public final FbUserSession A0E;
    public final C273418w A0H;
    public final C273418w A0F = C273318u.A00(115143);
    public final C273418w A0G = C273318u.A00(148190);
    public final C135116Vh A0I = new C135116Vh();
    public final ArrayList A0J = new ArrayList();
    public final Set A0K = new HashSet();

    public C135106Vg(FbUserSession fbUserSession, Context context) {
        this.A0D = context;
        this.A0E = fbUserSession;
        this.A0H = C273318u.A01(context, 99300);
    }

    public static final void A00(C135106Vg c135106Vg) {
        ViewGroup viewGroup = c135106Vg.A02;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        ViewGroup viewGroup2 = c135106Vg.A02;
        if (viewGroup2 == null) {
            throw AnonymousClass001.A0O();
        }
        if (viewGroup2.getVisibility() != 8) {
            c135106Vg.A03(false);
            ViewGroup viewGroup3 = c135106Vg.A02;
            C24750yX.A0F(viewGroup3);
            viewGroup3.setVisibility(8);
        }
        c135106Vg.A0I.A0J(AnonymousClass001.A0t());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(final C135106Vg c135106Vg) {
        ImmutableList immutableListCopyOf;
        List<MessageSuggestedReply> listA0t;
        List list;
        if (c135106Vg.A06 == null) {
            return;
        }
        ArrayList arrayList = c135106Vg.A0J;
        if (arrayList.isEmpty()) {
            A00(c135106Vg);
            return;
        }
        C135776Ye c135776Ye = c135106Vg.A06;
        if (c135776Ye == null) {
            throw AnonymousClass001.A0O();
        }
        if (!c135776Ye.A00.A07) {
            return;
        }
        try {
            C43961wV c43961wV = c135106Vg.A08;
            if (c43961wV == null) {
                throw AnonymousClass001.A0O();
            }
            if (!c43961wV.A05()) {
                ViewGroup viewGroup = (ViewGroup) c43961wV.A01();
                c135106Vg.A02 = viewGroup;
                C24750yX.A0F(viewGroup);
                viewGroup.setVisibility(8);
                C135776Ye c135776Ye2 = c135106Vg.A06;
                if (c135776Ye2 != null) {
                    C135096Vf c135096Vf = c135776Ye2.A00;
                    c135096Vf.A00 = 0;
                    c135096Vf.A0D.DHf();
                    C135096Vf.A00(c135096Vf.A09, c135096Vf, null);
                }
                c135106Vg.A04 = (RecyclerView) AbstractC07540Bh.A02(c135106Vg.A02, R.id._name_removed__res_0x7f0b0e1a);
                ViewGroup viewGroup2 = c135106Vg.A02;
                C24750yX.A0F(viewGroup2);
                c135106Vg.A00 = viewGroup2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190043);
                C40862JVo c40862JVo = new C40862JVo(c135106Vg);
                C135116Vh c135116Vh = c135106Vg.A0I;
                c135116Vh.A01 = c40862JVo;
                final Context context = c135106Vg.A0D;
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.facebook.pages.app.clicktomessengerads.messagesuggestion.controller.MessageSuggestionBarController$inflateMessageSuggestionBarViewIfNecessary$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
                    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
                        C18O.A1K(c43591vq, 0, c43651vw);
                        super.A1c(c43591vq, c43651vw);
                        RecyclerView recyclerView = c135106Vg.A04;
                        if (recyclerView != null) {
                            recyclerView.A0w(0);
                        }
                    }
                };
                c135106Vg.A03 = linearLayoutManager;
                linearLayoutManager.A1y(0);
                RecyclerView recyclerView = c135106Vg.A04;
                C24750yX.A0F(recyclerView);
                recyclerView.A1G(c135106Vg.A03);
                RecyclerView recyclerView2 = c135106Vg.A04;
                C24750yX.A0F(recyclerView2);
                recyclerView2.A19(c135116Vh);
            }
            if (c135106Vg.A0B || c135106Vg.A0A) {
                return;
            }
            J5X j5x = (J5X) AbstractC93744aC.A0c(c135106Vg.A0D, 1, 114955);
            Lock lock = j5x.A04;
            lock.lock();
            try {
                C22G c22g = (C22G) C273418w.A0D(j5x.A02);
                C23J c23j = j5x.A01;
                c22g.A01(c23j, C18N.A17(((C03R) c23j.getValue()).first, false));
                lock.unlock();
                C135116Vh c135116Vh2 = c135106Vg.A0I;
                List list2 = c135116Vh2.A02;
                if (list2 == null || (immutableListCopyOf = ImmutableList.copyOf((Collection) list2)) == null || immutableListCopyOf.isEmpty()) {
                    ViewGroup viewGroup3 = c135106Vg.A02;
                    if (viewGroup3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (viewGroup3.getVisibility() != 0) {
                        c135106Vg.A03(true);
                        ViewGroup viewGroup4 = c135106Vg.A02;
                        C24750yX.A0F(viewGroup4);
                        viewGroup4.setVisibility(0);
                        c135106Vg.A03(true);
                        RecyclerView recyclerView3 = c135106Vg.A04;
                        if (recyclerView3 != null) {
                            View.OnTouchListener viewOnTouchListenerC42248K0f = c135106Vg.A01;
                            if (viewOnTouchListenerC42248K0f == null) {
                                viewOnTouchListenerC42248K0f = new ViewOnTouchListenerC42248K0f(c135106Vg);
                                c135106Vg.A01 = viewOnTouchListenerC42248K0f;
                            }
                            recyclerView3.setOnTouchListener(viewOnTouchListenerC42248K0f);
                        }
                        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayList);
                        c135116Vh2.A0J(arrayListA0v);
                        if (c135106Vg.A05 != null) {
                            C157737aX c157737aX = (C157737aX) C273418w.A0D(c135106Vg.A0F);
                            Object obj = arrayListA0v.get(0);
                            C24750yX.A0F(obj);
                            String strA00 = ((MessageSuggestedReply) obj).A00();
                            C24750yX.A0C(strA00);
                            ThreadKey threadKey = c135106Vg.A05;
                            C24750yX.A0F(threadKey);
                            long j = threadKey.A05;
                            ThreadKey threadKey2 = c135106Vg.A05;
                            C24750yX.A0F(threadKey2);
                            long j2 = threadKey2.A02;
                            Object obj2 = arrayListA0v.get(0);
                            C24750yX.A0F(obj2);
                            String str = ((MessageSuggestedReply) obj2).A02;
                            if (!"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA00)) {
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c157737aX.A00), "business_suggested_reply_impression");
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A5q(EnumC40038IzE.valueOf(strA00), AbstractC22351AkC.A00(87));
                                    AbstractC93744aC.A1A(c62112rgA0A, j);
                                    c62112rgA0A.A6X("consumer_id", Long.valueOf(j2));
                                    c62112rgA0A.A7f("trigger_id", str);
                                    c62112rgA0A.A7f("model_id", "ranking");
                                    c62112rgA0A.Beo();
                                }
                            }
                        }
                        C135776Ye c135776Ye3 = c135106Vg.A06;
                        if (c135776Ye3 != null) {
                            C135096Vf c135096Vf2 = c135776Ye3.A00;
                            C135096Vf.A00(c135096Vf2.A09, c135096Vf2, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                c135106Vg.A03(true);
                RecyclerView recyclerView4 = c135106Vg.A04;
                if (recyclerView4 != null) {
                    View.OnTouchListener viewOnTouchListenerC42248K0f2 = c135106Vg.A01;
                    if (viewOnTouchListenerC42248K0f2 == null) {
                        viewOnTouchListenerC42248K0f2 = new ViewOnTouchListenerC42248K0f(c135106Vg);
                        c135106Vg.A01 = viewOnTouchListenerC42248K0f2;
                    }
                    recyclerView4.setOnTouchListener(viewOnTouchListenerC42248K0f2);
                }
                List list3 = c135116Vh2.A02;
                if (list3 == null || (listA0t = ImmutableList.copyOf((Collection) list3)) == null) {
                    listA0t = AnonymousClass001.A0t();
                }
                int size = arrayList.size() - 1;
                if (size < 0) {
                    return;
                }
                while (true) {
                    int i = size - 1;
                    MessageSuggestedReply messageSuggestedReply = (MessageSuggestedReply) arrayList.get(size);
                    if ((listA0t instanceof Collection) && listA0t.isEmpty()) {
                        C24750yX.A0F(messageSuggestedReply);
                        list = c135116Vh2.A02;
                        if (list != null) {
                        }
                    } else {
                        for (MessageSuggestedReply messageSuggestedReply2 : listA0t) {
                            String str2 = messageSuggestedReply2.A01;
                            C24750yX.A0F(messageSuggestedReply);
                            if (C24750yX.areEqual(str2, messageSuggestedReply.A01) && C24750yX.areEqual(messageSuggestedReply2.A00(), messageSuggestedReply.A00())) {
                                break;
                            }
                        }
                        C24750yX.A0F(messageSuggestedReply);
                        list = c135116Vh2.A02;
                        if (list != null) {
                            list.add(0, messageSuggestedReply);
                            ((C4K7) c135116Vh2).A01.A02(0, 1);
                        }
                    }
                    if (i < 0) {
                        return;
                    } else {
                        size = i;
                    }
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        } catch (IllegalStateException e) {
            C18960nH.A0H(__redex_internal_original_name, "Unable to inflate M Suggestions view.", e);
        }
    }

    public static final void A02(C135106Vg c135106Vg, List list) throws NumberFormatException {
        String str;
        GraphQlQueryParamSet graphQlQueryParamSetA0E;
        String str2;
        Class cls;
        long j;
        String str3;
        int i;
        boolean z;
        int i2;
        String str4;
        c135106Vg.A0J.clear();
        A01(c135106Vg);
        ThreadKey threadKey = c135106Vg.A05;
        if (threadKey != null) {
            String strValueOf = String.valueOf(threadKey.A05);
            String strA15 = AbstractC93734aB.A15(threadKey);
            C53394QFj c53394QFj = (C53394QFj) C273418w.A0D(c135106Vg.A0G);
            Context context = c135106Vg.A0D;
            FbUserSession fbUserSession = c135106Vg.A0E;
            String str5 = c135106Vg.A09;
            JQN jqn = new JQN(c135106Vg, list);
            C273418w.A0G(c53394QFj.A00);
            Long.parseLong(strValueOf);
            if (AbstractC112195Nk.A00(fbUserSession).Ac4(54324687688368187L)) {
                str = null;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strValueOf, "page_id");
                if (str5 == null) {
                    str5 = "";
                }
                graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str5, "comm_item_id");
                str2 = "input";
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                cls = C153997Hm.class;
                j = 1900111222;
                str3 = "fbandroid";
                i = 1873799852;
                z = false;
                i2 = 96;
                str4 = "BizInboxSuggestedReplyDismissMutation";
            } else {
                str = null;
                C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strValueOf, "page_id");
                graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q2, strA15, "consumer_user_id");
                str2 = "input";
                GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0E, "input");
                cls = C154007Hn.class;
                j = 3155427330L;
                str3 = "fbandroid";
                i = -1080982046;
                z = false;
                i2 = 384;
                str4 = "PMABusinessSuggestedReplyDismissMutation";
            }
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(cls, str4, str, str2, str3, i, i2, j, j, z, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA02, 391254665174029L);
            C1E6.A0D(new KJG(jqn, 5), c1obA02.A05(c99824lLA02, C1081055s.A01));
            C27791Ba.A02(context, 114955);
        }
    }

    private final void A03(boolean z) {
        int i = this.A00;
        int i2 = 0;
        if (!z) {
            i2 = i;
            i = 0;
        }
        if (i != this.A0C) {
            this.A0C = i;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i);
            AbstractC93744aC.A13(valueAnimatorOfInt, this, 4);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.setStartDelay(z ? 0 : 200);
            C0ID.A00(valueAnimatorOfInt);
        }
    }

    @NeverInline
    public final void A04() {
        this.A0J.clear();
        A01(this);
        this.A05 = null;
        this.A09 = null;
        this.A0K.clear();
    }
}
