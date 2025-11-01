package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6UH */
/* loaded from: classes4.dex */
public final class C6UH {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C6UH() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A03 = C273318u.A01(contextA00, 66318);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A00 = C273318u.A01(contextA002, 65696);
        this.A04 = C273318u.A00(99518);
        this.A01 = C273318u.A00(100484);
        this.A02 = C273318u.A00(100483);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, NotificationMessageManageParam notificationMessageManageParam, ThreadKey threadKey, ThreadSummary threadSummary, Boolean bool, Function0 function0) throws NumberFormatException {
        GSX gsx;
        int i;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(notificationMessageManageParam, 1, threadKey);
        C18P.A1K(c0x0, context);
        C1518378o c1518378o = new C1518378o();
        c1518378o.A04 = true;
        c1518378o.A02 = "";
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Integer num = notificationMessageManageParam.A00;
        Integer num2 = C0RG.A01;
        if (num != num2) {
            if (num == C0RG.A00) {
                gsx = new GSX();
                gsx.A02 = FiL.A00(num2);
                i = 2132029324;
            }
            MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
            menuDialogFragmentA06.A02 = new C35104Gke(context, c0x0, fbUserSession, this, notificationMessageManageParam, threadKey, threadSummary, bool, function0);
            menuDialogFragmentA06.A0x(c0x0, "notification_messages_manage_menu_dialog");
            str = notificationMessageManageParam.A01;
            if (str == null) {
                G7c g7c = (G7c) C273418w.A0D(this.A01);
                long j = threadKey.A02;
                String strValueOf = String.valueOf(j);
                long j2 = Long.parseLong(str);
                C24750yX.A0G(C0RG.A0C, 3);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(g7c.A00), "business_notification_message_controller_impression");
                if (c62112rgA0A.isSampled()) {
                    C152747Cl c152747Cl = new C152747Cl();
                    c152747Cl.A06("id", Long.valueOf(j));
                    c62112rgA0A.A7h(c152747Cl, "page");
                    C152757Cm c152757Cm = new C152757Cm();
                    c152757Cm.A07("id", strValueOf);
                    c62112rgA0A.A7h(c152757Cm, "thread");
                    c62112rgA0A.A6X("token_ent_fbid", Long.valueOf(j2));
                    c62112rgA0A.A0I("entry_point");
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            return;
        }
        gsx = new GSX();
        gsx.A02 = FiL.A00(C0RG.A00);
        i = 2132029323;
        C1518378o.A00(gsx, c1518378o, i);
        if (C18N.A1X(interfaceC90164IoA08, 36318299289564886L)) {
            GSX gsx2 = new GSX();
            gsx2.A02 = FiL.A00(C0RG.A0Y);
            C1518378o.A00(gsx2, c1518378o, 2132029319);
        }
        GSX gsx3 = new GSX();
        gsx3.A02 = FiL.A00(C0RG.A0N);
        C1518378o.A00(gsx3, c1518378o, 2132029322);
        GSX gsx4 = new GSX();
        gsx4.A02 = FiL.A00(C0RG.A0C);
        C1518378o.A00(gsx4, c1518378o, 2132029321);
        MenuDialogFragment menuDialogFragmentA062 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
        menuDialogFragmentA062.A02 = new C35104Gke(context, c0x0, fbUserSession, this, notificationMessageManageParam, threadKey, threadSummary, bool, function0);
        menuDialogFragmentA062.A0x(c0x0, "notification_messages_manage_menu_dialog");
        str = notificationMessageManageParam.A01;
        if (str == null) {
        }
    }
}
