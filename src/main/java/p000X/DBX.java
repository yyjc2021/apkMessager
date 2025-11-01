package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.internalprefs.presence.StatusInjectDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DBX implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1155$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DBX(int i, Object obj, Object obj2, Object obj3) {
        this.f1155$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        String str;
        switch (this.f1155$t) {
            case 0:
                ((C22724AqU) this.A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_intro_card_unpin_for_everyone_confirm", null, null, null));
                C2JG c2jg = (C2JG) this.A01;
                Boolean boolA0K = AnonymousClass001.A0K();
                c2jg.A03(boolA0K);
                C24669BjW c24669BjW = (C24669BjW) this.A02;
                c24669BjW.A05.invoke(c24669BjW.A02.A02, boolA0K);
                return;
            case 1:
                String strA0p = AbstractC22356AkH.A0p((EditText) this.A01);
                C27382Cty c27382Cty = (C27382Cty) this.A02;
                String str2 = AbstractC22357AkI.A0U(c27382Cty.A0J).A02;
                if (str2 != null) {
                    TUy.A05((TUy) C273418w.A0D(c27382Cty.A0K), strA0p, str2).A04(new C58820TdE(this.A00, 2));
                    return;
                }
                AbstractC165607oQ.A1G((Context) this.A00, "empty vd set or no hsm, refreshing vd set now", 1);
                ((C21y) C273418w.A0D(c27382Cty.A0G)).A05("debug_menu");
                AbstractC22357AkI.A0U(c27382Cty.A0J).A02();
                return;
            case 2:
                Editable text = ((EditText) this.A01).getText();
                C24750yX.A0C(text);
                CharSequence charSequenceA0A = AbstractC18130li.A0A(text);
                if (charSequenceA0A.length() > 0) {
                    C27382Cty c27382Cty2 = (C27382Cty) this.A02;
                    CWF cwf = (CWF) C273418w.A0D(c27382Cty2.A0C);
                    Context context = (Context) this.A00;
                    C1E6.A0E(new C28533DcN(context, c27382Cty2, 7), cwf.A00(context, charSequenceA0A.toString()), AbstractC93734aB.A1F(16408));
                    return;
                }
                return;
            case 3:
                AbstractC22352AkD.A1V(this.A02, ((EnumC118325hV[]) this.A01)[((AtomicInteger) this.A00).get()]);
                return;
            case 4:
                C24750yX.A0G(dialogInterface, 0);
                ((EA0) this.A00).BsJ((View) this.A02, AbstractC93744aC.A0n((ThreadKey) this.A01), 40);
                dialogInterface.dismiss();
                return;
            case 5:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A02;
                AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "delete_popup_delete_click");
                C27497Cw9 c27497Cw9 = (C27497Cw9) this.A00;
                if (deletionFlowFragment.A02 != null) {
                    ImmutableSet immutableSet = (ImmutableSet) this.A01;
                    c27497Cw9.A01(immutableSet, new E55(3, immutableSet, deletionFlowFragment));
                    return;
                } else {
                    str = "fbUserSession";
                    break;
                }
            case 6:
                StatusInjectDialogFragment statusInjectDialogFragment = (StatusInjectDialogFragment) this.A02;
                User user = statusInjectDialogFragment.A00;
                str = "user";
                if (user != null) {
                    String str3 = user.A17;
                    if (statusInjectDialogFragment.A03 != null && statusInjectDialogFragment.A01 != null) {
                        boolean zA1T = AnonymousClass001.A1T(statusInjectDialogFragment.A02);
                        FbUserSession fbUserSession = (FbUserSession) this.A00;
                        if (zA1T == C35791gc.A04(fbUserSession)) {
                            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 65710);
                            User user2 = statusInjectDialogFragment.A00;
                            if (user2 != null) {
                                long jA0B = AbstractC22358AkJ.A0B(user2);
                                DTV dtv = DTV.A00;
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, dtv);
                                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C28276DSw(25, jA0B, mailboxFeature, mailboxFutureImplA06), false);
                                C24750yX.A0F(str3);
                                String str4 = statusInjectDialogFragment.A03;
                                if (str4 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                long jA00 = C0CV.A00(str3, str4);
                                long j = Long.parseLong(str3);
                                String str5 = statusInjectDialogFragment.A03;
                                String str6 = statusInjectDialogFragment.A02;
                                long jA002 = C273418w.A00(statusInjectDialogFragment.A05);
                                Long l = statusInjectDialogFragment.A01;
                                C24750yX.A0F(l);
                                long jLongValue = jA002 + l.longValue();
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59070Thj(mailboxFutureImplA04, mailboxFeature, str6, str5, 1, jA00, j, jLongValue), false);
                            }
                        }
                    }
                    StatusInjectDialogFragment.A06(statusInjectDialogFragment);
                    statusInjectDialogFragment.A0z();
                    return;
                }
                break;
            case 7:
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C27750D2l) this.A01).A00), "messenger_business_promode_enablement_flow_turn_off_dialog_turn_off");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
                    AbstractC22363AkO.A1B(new C23276B0i(), c62112rgA0A, "settings");
                }
                C6W c6w = (C6W) this.A02;
                Context context2 = (Context) this.A00;
                AnonymousClass251 anonymousClass251 = c6w.A01;
                if (anonymousClass251 != null) {
                    anonymousClass251.A01(context2, false);
                    c6w.A02 = false;
                    c6w.A1d();
                    return;
                }
                str = "proModeStateManager";
                break;
            case 8:
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22550AnU(this.A02, ((BRZ) this.A01).A00, null, 36), (C4D0) this.A00, 2);
                return;
            case 9:
                C27612Cya c27612Cya = (C27612Cya) this.A02;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                Function0 function0 = (Function0) this.A01;
                C26182CWq c26182CWq = (C26182CWq) AbstractC29061Hl.A06(anonymousClass473, 83175);
                SharedAlbumArgs sharedAlbumArgs = c27612Cya.A08;
                ThreadKey threadKey = sharedAlbumArgs.A01;
                long j2 = sharedAlbumArgs.A00;
                C24750yX.A0G(threadKey, 1);
                C273418w.A0E(c26182CWq.A00).execute(new RunnableC28823DhM(threadKey, c26182CWq, j2));
                function0.invoke();
                C22470AmA.A05(EnumC26024CNy.ALBUM_DELETE_DIALOG, threadKey, AbstractC22357AkI.A0Y(c27612Cya.A05), "button_delete", "click", null, j2);
                return;
            case 10:
                AbstractC42681u7.A02(null, null, new C22471AmB(this.A01, this.A00, this.A02, null, 14), AbstractC93754aD.A10(), 3);
                dialogInterface.dismiss();
                return;
            case 11:
                C26119CSq c26119CSq = (C26119CSq) AbstractC165617oR.A0o(this.A00);
                ThreadManagerSeeAllFragment threadManagerSeeAllFragment = (ThreadManagerSeeAllFragment) this.A02;
                threadManagerSeeAllFragment.requireContext();
                ImmutableCollection immutableCollection = (ImmutableCollection) this.A01;
                C29975E3q c29975E3qA01 = C29975E3q.A01(threadManagerSeeAllFragment, 41);
                C877146l c877146l = (C877146l) AbstractC29061Hl.A06(c26119CSq.A00, 65701);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                while (c4ggA0e.hasNext()) {
                    ThreadKey threadKey2 = (ThreadKey) c4ggA0e.next();
                    C112785Qg c112785Qg = (C112785Qg) C273418w.A0D(c26119CSq.A01);
                    C24750yX.A0F(threadKey2);
                    C18N.A1N(c112785Qg.A01(threadKey2), linkedHashMapA10, ThreadKey.A00(threadKey2.A06));
                }
                c877146l.A0K(linkedHashMapA10).addResultCallback(new C22388Ako((Function1) c29975E3qA01, 131));
                C34491e2 c34491e2 = threadManagerSeeAllFragment.A03;
                if (c34491e2 != null) {
                    c34491e2.A1Z();
                    return;
                }
                return;
            default:
                AbstractC42681u7.A02(null, null, new C22471AmB(this.A01, this.A00, this.A02, null, 42), AbstractC93754aD.A10(), 3);
                dialogInterface.dismiss();
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
