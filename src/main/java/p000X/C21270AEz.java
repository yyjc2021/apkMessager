package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.adminmessage.AdDetailsAdminMessageCta;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.util.NotificationScope;
import java.util.BitSet;
import java.util.HashMap;

/* renamed from: X.AEz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21270AEz implements MailboxCallback {

    /* renamed from: $t */
    public final int f793$t;
    public final Object A00;
    public final String A01;

    public C21270AEz(String str, Object obj, int i) {
        this.f793$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C77e c77e;
        String str;
        String str2;
        switch (this.f793$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                boolean zA1Y = C18O.A1Y(mailboxNullable.value, true);
                c77e = (C77e) this.A00;
                if (!zA1Y) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c77e.A06)).ACl("seen_based_upgrade", 586024000);
                    interfaceC09250JqACl.CxF(new Throwable("admin message Upgrade to seen-based failed for Armadillo thread"));
                    interfaceC09250JqACl.report();
                    return;
                } else {
                    str = ((FbUserSessionImpl) c77e.A01).A00;
                    str2 = this.A01;
                    C77e.A01(c77e, str, str2);
                    break;
                }
            case 1:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                boolean zA1Y2 = C18O.A1Y(mailboxNullable2.value, true);
                c77e = (C77e) this.A00;
                if (!zA1Y2) {
                    InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) C273418w.A0D(c77e.A06)).ACl("seen_based_upgrade", 586024000);
                    interfaceC09250JqACl2.CxF(new Throwable("admin message Upgrade to seen-based failed for Armadillo thread"));
                    interfaceC09250JqACl2.report();
                    return;
                } else {
                    str = ((FbUserSessionImpl) c77e.A01).A00;
                    str2 = this.A01;
                    break;
                }
            case 2:
                Long nullableLong = ((ECS) obj).mResultSet.getNullableLong(0, 11);
                AdDetailsAdminMessageCta adDetailsAdminMessageCta = (AdDetailsAdminMessageCta) this.A00;
                FbUserSession fbUserSession = adDetailsAdminMessageCta.A01;
                String str3 = this.A01;
                String strValueOf = String.valueOf(nullableLong);
                C24750yX.A0G(fbUserSession, 0);
                C18P.A1I(str3, strValueOf);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_ctm_admin_text_click");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "biim_ctm_admin_text");
                    C9BH c9bh = new C9BH();
                    c9bh.A07("thread_id", str3);
                    c9bh.A07("ad_id", strValueOf);
                    C62112rg.A03(c9bh, c62112rgA0A, fbUserSession);
                }
                if (nullableLong != null) {
                    Context context = adDetailsAdminMessageCta.A00;
                    HXU.A00(context);
                    C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    new BitSet(0);
                    ThreadKey threadKey = adDetailsAdminMessageCta.A03;
                    mapA0w.put("consumer_id", AbstractC93734aB.A15(threadKey));
                    mapA0w.put("business_id", String.valueOf(threadKey.A05));
                    mapA0w.put("ad_id", nullableLong);
                    AbstractC204359mu.A00(context, c49946O5fA0M, mapA0w3, mapA0w2, mapA0w);
                    return;
                }
                return;
            case 3:
                String str4 = this.A01;
                ((SlimMailbox) obj).mAccountSession.getNotificationCenterCallbackManager().DGq((NotificationScope) this.A00, str4);
                return;
            default:
                if (AnonymousClass001.A1U(obj)) {
                    C144986pj.A00((C144986pj) this.A00, this.A01);
                    return;
                }
                return;
        }
        C77e.A00(c77e, str, str2);
    }
}
