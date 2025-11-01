package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.polls.plugins.polldeletion.polldetailsaction.PollDetailsActionImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.G5d, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34098G5d {
    public int A00;
    public Context A01;
    public View A02;
    public FbUserSession A03;
    public C4H2 A04;
    public PollDetailsActionImplementation A05;
    public ThreadKey A06;
    public C1YE A07;
    public String A08;
    public Object A09;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097 A[Catch: Exception -> 0x00a3, all -> 0x00a9, TryCatch #2 {Exception -> 0x00a3, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x005a, B:27:0x006c, B:29:0x0092, B:31:0x0099, B:30:0x0097, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:35:0x009f, B:36:0x00a2), top: B:50:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C34098G5d c34098G5d) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34098G5d.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34098G5d.A07;
            c1ye.A02("messaging.communitymessaging.polls.polldeletion.polldetailsaction.PollDetailsActionImplementation");
            try {
                try {
                    C4H2 c4h2 = c34098G5d.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.polls.plugins.polldeletion.CommunitymessagingPollsPolldeletionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRE.A00;
                        if (i2 != i || (bool = FRE.A01) == null) {
                            if (FRE.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.polls.polldeletion.CommunitymessagingPollsPolldeletionKillSwitch");
                                try {
                                    try {
                                        FRE.A01 = true;
                                        FRE.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = FRE.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        String str = c34098G5d.A08;
                        FbUserSession fbUserSession = c34098G5d.A03;
                        C24750yX.A0G(fbUserSession, 1);
                        if (str == null || !C18N.A1X(ECG.A0d(82426), 36320214845309018L)) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = c34098G5d.A01;
                            ThreadKey threadKey = c34098G5d.A06;
                            C18O.A1L(context, 1, threadKey);
                            PollDetailsActionImplementation pollDetailsActionImplementation = new PollDetailsActionImplementation();
                            pollDetailsActionImplementation.A00 = context;
                            pollDetailsActionImplementation.A05 = str;
                            pollDetailsActionImplementation.A04 = threadKey;
                            pollDetailsActionImplementation.A01 = fbUserSession;
                            pollDetailsActionImplementation.A02 = AbstractC165607oQ.A0M();
                            pollDetailsActionImplementation.A03 = C273318u.A00(163932);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c34098G5d.A05 = pollDetailsActionImplementation;
                            obj = C1Y5.A02;
                        }
                        c34098G5d.A09 = obj;
                    }
                } catch (Exception e2) {
                    c34098G5d.A09 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34098G5d.A09 != C1Y5.A03;
    }
}
