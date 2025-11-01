package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.memberlistinviteaction.MemberListInviteActionImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.TDr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58411TDr {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public MemberListInviteActionImplementation A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public C1YE A08;
    public Capabilities A09;
    public Object A0A;

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a A[Catch: Exception -> 0x0095, all -> 0x009b, TryCatch #1 {Exception -> 0x0095, blocks: (B:5:0x0014, B:7:0x0018, B:9:0x001e, B:15:0x0036, B:20:0x004d, B:22:0x005a, B:24:0x0060, B:26:0x0066, B:27:0x0092, B:19:0x004a, B:10:0x0023, B:12:0x002b, B:13:0x0030), top: B:39:0x0014, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C58411TDr c58411TDr) {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (c58411TDr.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58411TDr.A08;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.memberlistinviteaction.MemberListInviteActionImplementation");
            try {
                try {
                    C4H2 c4h2 = c58411TDr.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC181958hK.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC181958hK.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c58411TDr.A01;
                        Capabilities capabilities = c58411TDr.A09;
                        ThreadSummary threadSummary = c58411TDr.A07;
                        C24750yX.A0G(capabilities, 1);
                        if (!capabilities.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS) || threadSummary == null) {
                            obj = C1Y5.A03;
                            c58411TDr.A0A = obj;
                        } else {
                            HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                            C24750yX.A0C(heterogeneousMapB06);
                            if (!AbstractC68783Db.A00(heterogeneousMapB06) && !AbstractC181978hM.A01(heterogeneousMapB06) && !AbstractC181978hM.A00(heterogeneousMapB06)) {
                                ThreadKey threadKey = c58411TDr.A06;
                                C0X0 c0x0 = c58411TDr.A02;
                                FbUserSession fbUserSession = c58411TDr.A03;
                                AbstractC93764aE.A0j(1, context, threadKey, c0x0);
                                C24750yX.A0G(fbUserSession, 5);
                                MemberListInviteActionImplementation memberListInviteActionImplementation = new MemberListInviteActionImplementation();
                                memberListInviteActionImplementation.A00 = context;
                                memberListInviteActionImplementation.A04 = threadKey;
                                memberListInviteActionImplementation.A01 = c0x0;
                                memberListInviteActionImplementation.A05 = threadSummary;
                                memberListInviteActionImplementation.A02 = fbUserSession;
                                memberListInviteActionImplementation.A03 = C273318u.A00(82871);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c58411TDr.A05 = memberListInviteActionImplementation;
                                obj = C1Y5.A02;
                            }
                            c58411TDr.A0A = obj;
                        }
                    }
                } catch (Exception e) {
                    c58411TDr.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58411TDr.A0A != C1Y5.A03;
    }
}
