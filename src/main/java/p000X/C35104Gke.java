package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.business.notificationmessages.notificationmessagetopics.fragment.NotificationMessageTopicsDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Gke, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35104Gke implements InterfaceC21950Ad9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C6UH A03;
    public final /* synthetic */ NotificationMessageManageParam A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ ThreadSummary A06;
    public final /* synthetic */ Boolean A07;
    public final /* synthetic */ Function0 A08;

    public C35104Gke(Context context, C0X0 c0x0, FbUserSession fbUserSession, C6UH c6uh, NotificationMessageManageParam notificationMessageManageParam, ThreadKey threadKey, ThreadSummary threadSummary, Boolean bool, Function0 function0) {
        this.A07 = bool;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A08 = function0;
        this.A05 = threadKey;
        this.A03 = c6uh;
        this.A04 = notificationMessageManageParam;
        this.A01 = c0x0;
        this.A06 = threadSummary;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0174  */
    @Override // p000X.InterfaceC21950Ad9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        FbUserSession fbUserSession;
        C24750yX.A0G(menuDialogItem, 0);
        int i = menuDialogItem.A02;
        Integer num = C0RG.A00;
        if (i == FiL.A00(num)) {
            if (C24750yX.areEqual(this.A07, true)) {
                FbUserSession fbUserSession2 = this.A02;
                Context context = this.A00;
                LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession2);
                Function0 function0 = this.A08;
                if (function0 != null) {
                    function0.invoke();
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                mapA0w.put("page_id", C18O.A0g(this.A05));
                bitSetA1D.set(0);
                mapA0w.put("user_id", ((FbUserSessionImpl) fbUserSession2).A00);
                bitSetA1D.set(1);
                if (bitSetA1D.nextClearBit(0) < 2) {
                    throw AnonymousClass001.A0P("Missing Required Props");
                }
                AbstractC165637oT.A0s(null, "com.bloks.www.marketing.messages.optout", mapA0w, mapA0w2).A00(context, lAoA00);
            } else {
                fbUserSession = this.A02;
                if (C18N.A1X(C1CO.A03(), 72343978162268444L)) {
                    ((C27515CwX) AbstractC29061Hl.A06(fbUserSession, 82464)).A01(fbUserSession, AbstractC93734aB.A15(this.A05), "BYOS");
                } else {
                    C273418w.A0G(this.A03.A04);
                    String str = this.A04.A01;
                    String str2 = str != null ? str : "";
                    String strA15 = AbstractC93734aB.A15(this.A05);
                    C24750yX.A0G(num, 0);
                    GEV.A00(fbUserSession, str2, strA15, num != C0RG.A01 ? "RESUME_MESSAGES" : "STOP_MESSAGES");
                }
            }
        } else if (i == FiL.A00(C0RG.A0N)) {
            ((C4HN) C273418w.A0D(this.A03.A03)).AM0(this.A05, FL9.A05, EnumC32452FKu.A03).A0x(this.A01, AbstractC93724aA.A00(1436));
        } else if (i == FiL.A00(C0RG.A0Y)) {
            ThreadKey threadKey = this.A05;
            C0X0 c0x0 = this.A01;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("arg_thread_key", threadKey);
            NotificationMessageTopicsDialogFragment notificationMessageTopicsDialogFragment = new NotificationMessageTopicsDialogFragment();
            notificationMessageTopicsDialogFragment.setArguments(bundleA0G);
            notificationMessageTopicsDialogFragment.A0x(c0x0, "NotificationMessageTopicsDialogFragment");
        } else if (i == FiL.A00(C0RG.A0C)) {
            ECH.A0J(this.A03.A00).DA0(this.A01, this.A02, EnumC113335Tj.A0n, this.A06, EnumC113315Th.A04);
        } else {
            num = C0RG.A01;
            if (i == FiL.A00(num)) {
                if (C24750yX.areEqual(this.A07, true)) {
                    Function0 function02 = this.A08;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    C273418w.A0G(this.A03.A02);
                    GF0.A00(this.A00, this.A02, AbstractC93734aB.A15(this.A05));
                } else {
                    C273418w.A0G(this.A03.A04);
                    fbUserSession = this.A02;
                    String str3 = this.A04.A01;
                    if (str3 != null) {
                    }
                    String strA152 = AbstractC93734aB.A15(this.A05);
                    C24750yX.A0G(num, 0);
                    GEV.A00(fbUserSession, str2, strA152, num != C0RG.A01 ? "RESUME_MESSAGES" : "STOP_MESSAGES");
                }
            }
        }
        String str4 = this.A04.A01;
        if (str4 != null) {
            C6UH c6uh = this.A03;
            ThreadKey threadKey2 = this.A05;
            G7c g7c = (G7c) C273418w.A0D(c6uh.A01);
            long j = threadKey2.A02;
            g7c.A00(C0RG.A0C, FiK.A00(i), C18O.A0c(str4), String.valueOf(j), j);
        }
        return true;
    }
}
