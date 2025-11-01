package p000X;

import android.util.LongSparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchMessageParams;
import com.facebook.messaging.service.model.FetchMessageResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.GdY */
/* loaded from: classes7.dex */
public final class C34680GdY implements CallerContextable {
    public static final String __redex_internal_original_name = "MessagesSyncThreadsFetcher";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public InterfaceC12750aj A0L;

    public static void A00(CallerContext callerContext, C34680GdY c34680GdY, Set set, long j) throws Exception {
        if (set.isEmpty()) {
            return;
        }
        C34443GSd c34443GSd = (C34443GSd) c34680GdY.A0D.get();
        try {
            ImmutableList immutableListA04 = C34443GSd.A04(set);
            C64352vo c64352voA00 = C64352vo.A00(40);
            c64352voA00.A05(immutableListA04, "thread_msg_ids");
            C0M4 c0m4 = c34443GSd.A07;
            ((C34227GDm) c0m4.get()).A02(c64352voA00);
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            FbUserSession fbUserSession = c34443GSd.A00;
            c84793wtA00.A00 = C1CL.A02(fbUserSession);
            c84793wtA00.A01 = callerContext;
            ((C34227GDm) c0m4.get()).A01(c84793wtA00);
            try {
                ImmutableMap immutableMapA0A = c34443GSd.A0A((List) C2AA.A01(new H75(1), ECL.A09(c84793wtA00, fbUserSession)).get(), set);
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    FetchMessageResult fetchMessageResult = (FetchMessageResult) immutableMapA0A.get(((FetchMessageParams) it.next()).A01);
                    if (fetchMessageResult != null) {
                        H97 h97Ben = ((InterfaceC36387HQm) c34680GdY.A0F.get()).Ben(callerContext);
                        try {
                            Message message = fetchMessageResult.A00;
                            A01(message.A0V, c34680GdY);
                            NewMessageResult newMessageResultA0O = ECJ.A0H(c34680GdY.A08).A0O(ECG.A0b(EnumC94414bQ.A06, message, C18P.A0D(c34680GdY.A04)), C34041G1k.A02, j, true);
                            C34682Gda c34682GdaA0N = ECJ.A0N(c34680GdY.A0G);
                            if (newMessageResultA0O != null) {
                                c34682GdaA0N.A0E.A0B(newMessageResultA0O, j);
                                C34682Gda.A02(newMessageResultA0O, c34682GdaA0N, false);
                            }
                            h97Ben.close();
                        } catch (Throwable th) {
                            try {
                                h97Ben.close();
                                throw th;
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                throw th;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                C18N.A0I(C34443GSd.A03(c34443GSd).A00).softReport("failed_fetch_messages", e);
                throw e;
            }
        } catch (Exception e2) {
            C70453Lb.A00(C34443GSd.A03(c34443GSd), "failed_fetch_messages_communication", e2, AnonymousClass001.A0w());
            throw C34443GSd.A05(e2);
        }
    }

    public static void A01(ThreadKey threadKey, C34680GdY c34680GdY) {
        if (threadKey != null) {
            C32717Fa2 c32717Fa2 = (C32717Fa2) c34680GdY.A0K.get();
            long jA0w = threadKey.A0w();
            AnonymousClass066.A04(((InterfaceC36387HQm) c32717Fa2.A03.get()).BYu());
            LongSparseArray longSparseArray = c32717Fa2.A01;
            Number number = (Number) longSparseArray.get(jA0w);
            longSparseArray.put(jA0w, number == null ? 1L : Long.valueOf(number.longValue() + 1));
        }
    }

    public static void A02(C34680GdY c34680GdY, Set set, Set set2) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("fetch (sync); ");
        if (!set.isEmpty()) {
            sbA0k.append("threads ");
            sbA0k.append(set);
            sbA0k.append(";");
        }
        if (!set2.isEmpty()) {
            sbA0k.append("messages ");
            sbA0k.append(set2);
        }
        ((C1XE) c34680GdY.A09.get()).A04(C28Q.A08, sbA0k.toString());
    }
}
