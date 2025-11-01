package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HEi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36092HEi implements Runnable {
    public static final String __redex_internal_original_name = "MsysMessageSearchMessageListFragment$updateRootView$1";
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ GE7 A01;
    public final /* synthetic */ EWE A02;
    public final /* synthetic */ String A03;

    public RunnableC36092HEi(ThreadSummary threadSummary, GE7 ge7, EWE ewe, String str) {
        this.A03 = str;
        this.A00 = threadSummary;
        this.A01 = ge7;
        this.A02 = ewe;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0172 A[PHI: r5
      0x0172: PHI (r5v2 java.lang.Long) = (r5v1 java.lang.Long), (r5v6 java.lang.Long) binds: [B:41:0x0160, B:48:0x0170] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ThreadSummary threadSummary;
        GE7 ge7;
        ThreadKey threadKeyA0A;
        String str = this.A03;
        if (str == null || (threadSummary = this.A00) == null || (ge7 = this.A01) == null) {
            return;
        }
        EWE ewe = this.A02;
        if (ewe.getContext() != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(ewe.A0M);
            C44101wk c44101wk = ewe.A01;
            if (c44101wk != null) {
                C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                C44101wk c44101wk2 = ewe.A01;
                if (c44101wk2 != null) {
                    C2Sd c2SdA05 = C2SV.A05(c44101wk2);
                    AbstractC22353AkE.A1G(c2SdA05, (MigColorScheme) AbstractC165617oR.A0l(ewe, 66203));
                    c2SdA05.A29(str);
                    if (ewe.A01 != null) {
                        C32113EzD c32113EzD = new C32113EzD();
                        FbUserSession fbUserSession = ewe.A0G;
                        c32113EzD.A00 = fbUserSession;
                        c32113EzD.A09 = str;
                        c32113EzD.A07 = builder.build();
                        c32113EzD.A03 = threadSummary;
                        ThreadSummary threadSummaryA0q = ewe.A03;
                        if (threadSummaryA0q == null) {
                            threadSummaryA0q = null;
                        } else {
                            AbstractC34230GDr abstractC34230GDr = ewe.A04;
                            String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                            Long l = ewe.A08;
                            if (l != null) {
                                ThreadKey threadKey = threadSummaryA0q.A0i;
                                if (threadKey.A1L() || threadKey.A1A()) {
                                    threadKeyA0A = ThreadKey.A0A(l.longValue());
                                } else if (threadKey.A13()) {
                                    threadKeyA0A = ThreadKey.A0K(l.longValue(), Long.parseLong(str2));
                                } else {
                                    boolean zA14 = threadKey.A14();
                                    long jLongValue = l.longValue();
                                    threadKeyA0A = zA14 ? ThreadKey.A03(jLongValue) : ThreadKey.A0N(jLongValue, Long.parseLong(str2));
                                }
                                C2MQ c2mq = new C2MQ();
                                c2mq.A0i = threadKeyA0A;
                                c2mq.A1s = threadSummaryA0q.A1s;
                                c2mq.A0c = EnumC28011By.A0M;
                                c2mq.A0D(threadSummaryA0q.A1B);
                                c2mq.A0S = threadSummaryA0q.A0S;
                                threadSummaryA0q = ECF.A0q(c2mq);
                            } else if (abstractC34230GDr != null) {
                                if (abstractC34230GDr instanceof C32162F3a) {
                                    C32163F3b c32163F3b = ((C32162F3a) abstractC34230GDr).A06;
                                    if (c32163F3b != null) {
                                        l = c32163F3b.A05;
                                        if (l != null) {
                                        }
                                    }
                                } else {
                                    F3Z f3z = (F3Z) abstractC34230GDr;
                                    if (f3z instanceof C32163F3b) {
                                        l = ((C32163F3b) f3z).A05;
                                        if (l != null) {
                                        }
                                    }
                                }
                            }
                        }
                        c32113EzD.A02 = threadSummaryA0q;
                        c32113EzD.A0A = ewe.A0C;
                        c32113EzD.A0B = ewe.A0D;
                        c32113EzD.A04 = ge7;
                        c32113EzD.A01 = new C34955Gi8(ewe);
                        c32113EzD.A06 = (MigColorScheme) AbstractC165617oR.A0l(ewe, 66203);
                        c32113EzD.A08 = ewe.A07;
                        c32113EzD.A05 = ewe.A0L;
                        c2SdA05.A2W(c32113EzD);
                        c2SdA05.A2a(true);
                        C44101wk c44101wk3 = ewe.A01;
                        if (c44101wk3 != null) {
                            C26u c26uA012 = C26D.A01(c44101wk3, null, 0);
                            c26uA012.A2V();
                            C29T c29t = C29T.A0C;
                            C29V c29v = C29V.A09;
                            MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(ewe, 66203);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            C44101wk c44101wk4 = ewe.A01;
                            if (c44101wk4 != null) {
                                Resources resourcesA09 = AbstractC165607oQ.A09(c44101wk4);
                                String string = resourcesA09 != null ? resourcesA09.getString(2132020782) : null;
                                C29Y c29y = C29X.A02;
                                C28u c28u = C28u.CENTER;
                                Integer num = C0RG.A00;
                                c26uA012.A2P(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(null, num, c28u, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, string, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
                                c2SdA05.A01.A0B = c26uA012.A2N();
                                C44101wk c44101wk5 = ewe.A01;
                                if (c44101wk5 != null) {
                                    BZP bzpA05 = C25452Bwq.A05(c44101wk5);
                                    bzpA05.A2Q(fbUserSession);
                                    bzpA05.A2R((MigColorScheme) AbstractC165617oR.A0l(ewe, 66203));
                                    c2SdA05.A2U(bzpA05.A2N());
                                    c2SdA05.A0Y(1.0f);
                                    c26uA01.A2P(c2SdA05.A2N());
                                    Integer num2 = ewe.A06;
                                    if (num2 != null) {
                                        C44101wk c44101wk6 = ewe.A01;
                                        if (c44101wk6 != null) {
                                            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk6, null);
                                            C44101wk c44101wk7 = ewe.A01;
                                            if (c44101wk7 != null) {
                                                AbstractC165617oR.A19(ewe.A0J, fbUserSession, 0);
                                                anonymousClass273A01.A2P(ge7.A01(c44101wk7, C18P.A0b(C1CO.A03(), 72341615930645811L), num2, num));
                                                c26uA01.A2O(anonymousClass273A01);
                                            }
                                        }
                                    }
                                    LithoView lithoView = ewe.A00;
                                    if (lithoView != null) {
                                        lithoView.A10(c26uA01.A00);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O("sectionContext");
            throw C0RU.createAndThrow();
        }
    }
}
