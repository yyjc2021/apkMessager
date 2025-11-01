package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.manageinboxitemactions.deletechannelmanageitem.DeleteChannelManageItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.manageinboxitemactions.editchannelmanageitem.EditChannelManageItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TLO {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public CallerContext A04;
    public C4H2 A05;
    public InterfaceC875145m A06;
    public DeleteChannelManageItemImplementation A07;
    public EditChannelManageItemImplementation A08;
    public ThreadSummary A09;
    public C1YE A0A;
    public Object A0B;
    public Object A0C;

    /* JADX WARN: Removed duplicated region for block: B:68:0x0085 A[Catch: Exception -> 0x008a, all -> 0x0090, TRY_LEAVE, TryCatch #1 {Exception -> 0x008a, blocks: (B:46:0x0012, B:48:0x0016, B:50:0x001c, B:58:0x0036, B:60:0x0041, B:61:0x0045, B:67:0x0056, B:68:0x0085, B:51:0x0021, B:53:0x0027, B:55:0x002b, B:56:0x0030), top: B:80:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(TLO tlo) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (tlo.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tlo.A0A;
            c1ye.A02("messaging.communitymessaging.channelorganization.manageinboxitemactions.deletechannelmanageitem.DeleteChannelManageItemImplementation");
            try {
                try {
                    C4H2 c4h2 = tlo.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelorganization.manageinboxitemactions.CommunitymessagingChannelorganizationManageinboxitemactionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58298T8k.A00 != i || (bool = AbstractC58298T8k.A01) == null) ? AbstractC58298T8k.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = tlo.A01;
                        ThreadSummary threadSummary = tlo.A09;
                        C24750yX.A0G(threadSummary, 1);
                        ThreadKey threadKey = threadSummary.A0g;
                        Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
                        long j = threadSummary.A06;
                        if (C1289065j.A01(lA0j, j) || j > 0) {
                            C0X0 c0x0 = tlo.A02;
                            CallerContext callerContext = tlo.A04;
                            FbUserSession fbUserSession = tlo.A03;
                            AbstractC165637oT.A11(1, context, c0x0, callerContext);
                            C24750yX.A0G(fbUserSession, 5);
                            DeleteChannelManageItemImplementation deleteChannelManageItemImplementation = new DeleteChannelManageItemImplementation();
                            deleteChannelManageItemImplementation.A00 = context;
                            deleteChannelManageItemImplementation.A01 = c0x0;
                            deleteChannelManageItemImplementation.A05 = threadSummary;
                            deleteChannelManageItemImplementation.A03 = callerContext;
                            deleteChannelManageItemImplementation.A02 = fbUserSession;
                            deleteChannelManageItemImplementation.A04 = C273318u.A00(148030);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tlo.A07 = deleteChannelManageItemImplementation;
                            tlo.A0B = C1Y5.A02;
                        } else {
                            tlo.A0B = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    tlo.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tlo.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0071 A[Catch: Exception -> 0x0076, all -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0076, blocks: (B:44:0x0012, B:46:0x0016, B:48:0x001c, B:56:0x0036, B:58:0x0044, B:60:0x0051, B:62:0x006a, B:63:0x0071, B:49:0x0021, B:51:0x0027, B:53:0x002b, B:54:0x0030), top: B:75:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(TLO tlo) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (tlo.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tlo.A0A;
            c1ye.A02("messaging.communitymessaging.channelorganization.manageinboxitemactions.editchannelmanageitem.EditChannelManageItemImplementation");
            try {
                try {
                    C4H2 c4h2 = tlo.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelorganization.manageinboxitemactions.CommunitymessagingChannelorganizationManageinboxitemactionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58298T8k.A00 != i || (bool = AbstractC58298T8k.A01) == null) ? AbstractC58298T8k.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = tlo.A09;
                        C24750yX.A0G(threadSummary, 0);
                        if (threadSummary.A0i.A17()) {
                            C24750yX.A0C(threadSummary.A1K);
                            if (!AbstractC26448Cdf.A00(r0)) {
                                FbUserSession fbUserSession = tlo.A03;
                                InterfaceC875145m interfaceC875145m = tlo.A06;
                                Context context = tlo.A01;
                                AbstractC93764aE.A0k(1, fbUserSession, interfaceC875145m, context);
                                EditChannelManageItemImplementation editChannelManageItemImplementation = new EditChannelManageItemImplementation();
                                editChannelManageItemImplementation.A01 = fbUserSession;
                                editChannelManageItemImplementation.A03 = threadSummary;
                                editChannelManageItemImplementation.A02 = interfaceC875145m;
                                editChannelManageItemImplementation.A00 = context;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                tlo.A08 = editChannelManageItemImplementation;
                                tlo.A0C = C1Y5.A02;
                            } else {
                                tlo.A0C = C1Y5.A03;
                            }
                        }
                    }
                } catch (Exception e) {
                    tlo.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tlo.A0C != C1Y5.A03;
    }
}
