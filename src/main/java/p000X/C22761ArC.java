package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ArC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22761ArC implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01 = C273518x.A00(67757);
    public final C273418w A02;
    public final Context A03;

    @NeverInline
    public C22761ArC(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 82793);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        String str2;
        String str3;
        C24750yX.A0I(interfaceC872644c, str);
        if (!AbstractC22353AkE.A1b(str)) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        ThreadKey threadKey = onThreadOpened.A01;
        if (threadKey.A1I()) {
            C273418w.A0G(this.A01);
            if (C113005Rn.A00(this.A00)) {
                CXE cxe = (CXE) C273418w.A0D(this.A02);
                long j = threadKey.A04;
                synchronized (cxe) {
                    Cw1.A00(EnumC25939CKl.A02, (Cw1) C273418w.A0D(cxe.A02)).A00(j);
                    Long l = cxe.A04;
                    Integer num = (l == null || l.longValue() != j) ? null : cxe.A03;
                    cxe.A04 = null;
                    cxe.A03 = null;
                    A0O a0o = (A0O) C273418w.A0D(cxe.A01);
                    FbUserSession fbUserSession = cxe.A00;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        switch (iIntValue) {
                            case 1:
                                str2 = "subthread_row";
                                break;
                            case 2:
                                str2 = "parent_message_menu";
                                break;
                            case 3:
                                str2 = "creation_success_followup";
                                break;
                            case 4:
                                str2 = "subthread_reply_notif";
                                break;
                            default:
                                str2 = "subthread_xma";
                                break;
                        }
                        switch (iIntValue) {
                            case 1:
                                str3 = "thread_details";
                                break;
                            case 2:
                            case 3:
                            default:
                                str3 = "thread_view";
                                break;
                            case 4:
                                str3 = "subthread_reply_notif";
                                break;
                        }
                    } else {
                        str2 = XplatRemoteAsset.UNKNOWN;
                        str3 = XplatRemoteAsset.UNKNOWN;
                    }
                    C24750yX.A0G(fbUserSession, 0);
                    A0O.A00(a0o).A03(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(j), null, str2, "subthread_view", "thread_open", str3, null, C18O.A0x(C18M.A00(1447), ConstantsKt.CAMERA_ID_BACK)));
                }
            }
        }
    }
}
