package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.LinkedHashMap;

/* renamed from: X.GTb */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34448GTb implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1760$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public DialogInterfaceOnClickListenerC34448GTb(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1760$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f1760$t) {
            case 0:
                C24750yX.A0G(dialogInterface, 0);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C110175Ei c110175Ei = (C110175Ei) AbstractC29061Hl.A06(fbUserSession, 131082);
                F4O f4o = (F4O) this.A02;
                CallerContext callerContext = F4O.A14;
                C34368GKe c34368GKe = f4o.A0A;
                if (c34368GKe == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c34368GKe.A01("mswitchaccounts_removal");
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                C34425GQr c34425GQr = f4o.A0B;
                if (c34425GQr != null) {
                    linkedHashMapA10.putAll(c34425GQr.A03());
                    c34425GQr.A09((MessengerAccountInfo) this.A01, f4o.A0t);
                }
                NFx nFx = (NFx) C273418w.A0D(f4o.A0T);
                String str = this.A03;
                C24750yX.A0G(fbUserSession, 0);
                NFx.A00(fbUserSession, nFx, C0RG.A0Y, str, linkedHashMapA10);
                MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) this.A01;
                boolean z = messengerAccountInfo.A0B;
                C48362N0c c48362N0c = (C48362N0c) C273418w.A0D(f4o.A0n);
                C18P.A14(c48362N0c.A02.A00, C18O.A0K(C1YC.A0i, str), z);
                ((InterfaceC36412HRm) C273418w.A0D(f4o.A0d)).Co6(str);
                f4o.A0r.A04(str);
                c110175Ei.A00(str);
                if (f4o.A0P.A01(str) != null) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("account_id", messengerAccountInfo.A0A);
                    BlueServiceOperationFactory blueServiceOperationFactory = f4o.A04;
                    if (blueServiceOperationFactory == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, F4O.A14, blueServiceOperationFactory, C18M.A00(181), 2029506067);
                    c1erA00.A0A = true;
                    C1ER.A00(c1erA00, true);
                }
                ((C32874Fdm) C273418w.A0D(f4o.A0j)).A00();
                break;
            case 1:
                GS6.A03((GS6) this.A02, (ThreadSummary) this.A01, "cancel_button", "cancel_leave_chat", "leave_chat_options", this.A03);
                if (dialogInterface == null) {
                    return;
                }
                break;
            case 2:
                M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) this.A00;
                C93814aK c93814aK = m4MessageReactionsReactorsFragment.A05;
                if (c93814aK != null) {
                    c93814aK.A05(-1);
                }
                dialogInterface.dismiss();
                M4MessageReactionsReactorsFragment.A0D(m4MessageReactionsReactorsFragment, (Capabilities) this.A01, (Integer) this.A02, this.A03);
                return;
            case 3:
                C27612Cya c27612Cya = (C27612Cya) this.A02;
                if (!C24750yX.areEqual(AbstractC93744aC.A0r(c27612Cya.A00), this.A03)) {
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    if (AbstractC18130li.A0Q(c27612Cya.A00)) {
                        C0M4 c0m4 = c27612Cya.A07.A00;
                        String strA0z = ((User) c0m4.get()).A0a.firstName;
                        if (strA0z == null) {
                            strA0z = AbstractC22353AkE.A0z((User) c0m4.get());
                        }
                        c27612Cya.A00 = AbstractC165627oS.A14(c27612Cya.A01, strA0z, 2132021113);
                    }
                    C26182CWq c26182CWq = (C26182CWq) AbstractC29061Hl.A06(anonymousClass473, 83175);
                    SharedAlbumArgs sharedAlbumArgs = c27612Cya.A08;
                    ThreadKey threadKey = sharedAlbumArgs.A01;
                    long j = sharedAlbumArgs.A00;
                    String strA0r = AbstractC93744aC.A0r(c27612Cya.A00);
                    C22540AnK c22540AnK = new C22540AnK(c27612Cya, 43);
                    AbstractC93754aD.A1K(threadKey, strA0r);
                    C273418w.A0E(c26182CWq.A00).execute(new RunnableC28886DiN(threadKey, c26182CWq, strA0r, c22540AnK, j));
                    C22470AmA.A05(EnumC26024CNy.ALBUM_RENAME_DIALOG, threadKey, (C22470AmA) C273418w.A0D(c27612Cya.A05), "button_save", "click", null, j);
                }
                AbstractC1072652a.A01((View) this.A00);
                return;
            case 4:
                C69913Ie c69913Ie = (C69913Ie) this.A02;
                ((GSD) C273418w.A0D(c69913Ie.A04)).A05((Context) this.A00, "https://work.meta.com/help/1344195546505842");
                C47857MpS c47857MpS = (C47857MpS) C273418w.A0D(c69913Ie.A05);
                ((C48326MzL) C273418w.A0D(c47857MpS.A00)).A00(AnonymousClass397.POST_LOGIN_CHECKPOINT, "LEARN_MORE", this.A03);
                return;
            default:
                return;
        }
        dialogInterface.dismiss();
    }
}
