package p000X;

import android.content.Context;
import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.manageinboxitemactions.deletechannelmanageitem.DeleteChannelManageItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.manageinboxitemactions.editchannelmanageitem.EditChannelManageItemImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.deleteitem.ThreadedRepliesTitleBarDeleteThreadMenuItemImpl;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.reporttoadmins.ReportToAdminsMenuImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.reporttofacebook.ReportToFacebookMenuImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class TYB implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f3345$t;
    public final Object A00;

    public TYB(Object obj, int i) {
        this.f3345$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016a  */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // p000X.InterfaceC44202Ksk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean z;
        long j;
        long j2;
        boolean zA0F;
        boolean z2;
        C1YE c1ye = this.f3345$t;
        try {
            if (c1ye == 0) {
                SeC seC = (SeC) this.A00;
                int itemId = menuItem.getItemId();
                TLO tlo = seC.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                c1ye = tlo.A0A;
                c1ye.A05(ECE.A00(582), "onClick");
                z = true;
                try {
                    try {
                        if (itemId != 1) {
                            if (itemId == 2 && TLO.A00(tlo)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.channelorganization.manageinboxitemactions.deletechannelmanageitem.DeleteChannelManageItemImplementation", "onClick");
                                DeleteChannelManageItemImplementation deleteChannelManageItemImplementation = tlo.A07;
                                CallerContext callerContextA03 = CallerContext.A03(deleteChannelManageItemImplementation.A03, "DeleteChannelManageItemImplementation");
                                C273418w.A0G(deleteChannelManageItemImplementation.A04);
                                new GBT(deleteChannelManageItemImplementation.A00, deleteChannelManageItemImplementation.A01, deleteChannelManageItemImplementation.A02, callerContextA03).A00(deleteChannelManageItemImplementation.A05, null, null);
                            }
                            return z;
                        }
                        if (TLO.A01(tlo)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelorganization.manageinboxitemactions.editchannelmanageitem.EditChannelManageItemImplementation", "onClick");
                            EditChannelManageItemImplementation editChannelManageItemImplementation = tlo.A08;
                            int i = C23337B4h.A0i;
                            InterfaceC875145m interfaceC875145m = editChannelManageItemImplementation.A02;
                            Context context = editChannelManageItemImplementation.A00;
                            ThreadSummary threadSummary = editChannelManageItemImplementation.A03;
                            ThreadKey threadKey = threadSummary.A0g;
                            AbstractC22407Al7.A02(context, interfaceC875145m, threadSummary.A0i, threadKey != null ? AbstractC165617oR.A0j(threadKey) : null, "manage_chat", "manage_inbox_chat_popup");
                            if (zA0F) {
                                z2 = c1ye;
                            }
                        }
                        return z;
                        return z;
                    } finally {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            C57236SjN c57236SjN = (C57236SjN) this.A00;
            int itemId2 = menuItem.getItemId();
            TRt tRt = c57236SjN.A00.A00;
            AtomicInteger atomicIntegerA152 = C18N.A15();
            c1ye = tRt.A09;
            String strA00 = AbstractC165597oP.A00(612);
            String strA002 = AnonymousClass000.A00(321);
            c1ye.A05(strA00, strA002);
            try {
                try {
                    if (itemId2 == 1) {
                        if (TRt.A00(tRt)) {
                            atomicIntegerA152.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadedreplies.titlebaroptionsmenu.deleteitem.ThreadedRepliesTitleBarDeleteThreadMenuItemImpl", strA002);
                            ThreadedRepliesTitleBarDeleteThreadMenuItemImpl threadedRepliesTitleBarDeleteThreadMenuItemImpl = tRt.A05;
                            CallerContext callerContextA0D = CallerContext.A0D(ECE.A00(394), "delete subthread menu item");
                            AbstractC272018e.A05(148030);
                            new GBT(threadedRepliesTitleBarDeleteThreadMenuItemImpl.A00, threadedRepliesTitleBarDeleteThreadMenuItemImpl.A01, threadedRepliesTitleBarDeleteThreadMenuItemImpl.A02, callerContextA0D).A00(threadedRepliesTitleBarDeleteThreadMenuItemImpl.A03, new GnV(threadedRepliesTitleBarDeleteThreadMenuItemImpl, 1), null);
                            z = true;
                            j2 = c1ye.A00;
                            c1ye = c1ye;
                            if (Systrace.A0F(j2)) {
                                z2 = c1ye;
                            }
                        }
                        c1ye.A00();
                        return false;
                    }
                    if (itemId2 == 2) {
                        if (TRt.A01(tRt)) {
                            atomicIntegerA152.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadedreplies.titlebaroptionsmenu.reporttoadmins.ReportToAdminsMenuImplementation", strA002);
                            ReportToAdminsMenuImplementation reportToAdminsMenuImplementation = tRt.A06;
                            C32958Fg0 c32958Fg0 = (C32958Fg0) C273318u.A05(reportToAdminsMenuImplementation.A00, 100072);
                            FbUserSession fbUserSession = reportToAdminsMenuImplementation.A02;
                            C0X0 c0x0 = reportToAdminsMenuImplementation.A01;
                            ThreadSummary threadSummary2 = reportToAdminsMenuImplementation.A03;
                            ThreadKey threadKey2 = threadSummary2.A0i;
                            C24750yX.A0C(threadKey2);
                            c32958Fg0.A01(c0x0, fbUserSession, threadKey2, threadSummary2, EnumC113315Th.A0A);
                            z = true;
                            j2 = c1ye.A00;
                            z2 = c1ye;
                            c1ye = c1ye;
                            if (Systrace.A0F(j2)) {
                            }
                        }
                        c1ye.A00();
                        return false;
                    }
                    if (itemId2 == 3 && TRt.A02(tRt)) {
                        atomicIntegerA152.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.threadedreplies.titlebaroptionsmenu.reporttofacebook.ReportToFacebookMenuImplementation", strA002);
                        ReportToFacebookMenuImplementation reportToFacebookMenuImplementation = tRt.A07;
                        C32958Fg0 c32958Fg02 = (C32958Fg0) C273318u.A05(reportToFacebookMenuImplementation.A00, 100072);
                        FbUserSession fbUserSession2 = reportToFacebookMenuImplementation.A02;
                        C0X0 c0x02 = reportToFacebookMenuImplementation.A01;
                        ThreadSummary threadSummary3 = reportToFacebookMenuImplementation.A03;
                        ThreadKey threadKey3 = threadSummary3.A0i;
                        C24750yX.A0C(threadKey3);
                        c32958Fg02.A01(c0x02, fbUserSession2, threadKey3, threadSummary3, EnumC113315Th.A0M);
                        z = true;
                        j2 = c1ye.A00;
                        c1ye = c1ye;
                        if (Systrace.A0F(j2)) {
                            z2 = c1ye;
                        }
                    }
                    c1ye.A00();
                    return false;
                    return z;
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
            C0CT.A00(j2, 820237276);
            c1ye = z2;
            return z;
        } finally {
            c1ye.A00();
        }
    }
}
