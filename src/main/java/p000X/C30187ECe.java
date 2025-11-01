package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.messaging.communitymessaging.polls.plugins.polldeletion.polldetailsaction.PollDetailsActionImplementation;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.threadview.DownloadAttachmentDialogFragment;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.ECe */
/* loaded from: classes7.dex */
public final class C30187ECe implements InterfaceC22006Ae3 {

    /* renamed from: $t */
    public final int f1606$t;
    public final Object A00;

    public C30187ECe(C6ZJ c6zj, int i) {
        this.f1606$t = i;
        this.A00 = c6zj;
    }

    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    @Override // p000X.InterfaceC22006Ae3
    public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj) {
        ThreadKey threadKey;
        switch (this.f1606$t) {
            case 0:
                Message message = (Message) obj;
                C24750yX.A0I(message, c209359xQ);
                C135466Wr c135466Wr = ((C6ZJ) this.A00).A00;
                if (c135466Wr == null || (threadKey = message.A0V) == null) {
                    return false;
                }
                c135466Wr.A01(EDJ.A02(c209359xQ.A00.getParcelable(AbstractC93724aA.A00(502)), null, EnumC32436FKd.A03, EnumC32538FOo.A05, threadKey, null, null, -1, C01914.messenger_omni_m_bar_events, 2132018693, false, false, false));
                return true;
            case 1:
                C24750yX.A0G(c209359xQ, 1);
                C6ZJ c6zj = (C6ZJ) this.A00;
                ThreadSummary threadSummary = c6zj.A01;
                if (threadSummary == null || threadSummary.A0i == null) {
                    return false;
                }
                Intent intent = (Intent) c209359xQ.A00.getParcelable("extra_delegated_intent");
                ECm eCm = new ECm();
                eCm.A00 = intent;
                ThreadViewMessagesInitParams threadViewMessagesInitParamsA00 = eCm.A00();
                C1289265n c1289265n = (C1289265n) c6zj.A06.get();
                ThreadSummary threadSummary2 = c6zj.A01;
                C24750yX.A0F(threadSummary2);
                Intent intentA00 = C1289265n.A00(AbstractC22352AkD.A0b(threadSummary2), null, null, null, c1289265n, "XMA", false);
                intentA00.putExtra("thread_view_messages_init_params", threadViewMessagesInitParamsA00);
                intentA00.setFlags(67108864);
                AbstractC10200Or.A09(c6zj.A03, intentA00);
                return true;
            case 2:
                Message message2 = (Message) obj;
                boolean zA0V = C24750yX.A0V(message2, c209359xQ);
                Parcelable parcelable = c209359xQ.A00.getParcelable(AbstractC165597oP.A00(532));
                ThreadKey threadKey2 = message2.A0V;
                if (threadKey2 == null) {
                    throw AnonymousClass001.A0O();
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("threadkey_data", threadKey2);
                bundleA0G.putParcelable("attachment_data", parcelable);
                DownloadAttachmentDialogFragment downloadAttachmentDialogFragment = new DownloadAttachmentDialogFragment();
                downloadAttachmentDialogFragment.setArguments(bundleA0G);
                downloadAttachmentDialogFragment.A0x(((C6ZJ) this.A00).A04.getChildFragmentManager(), AbstractC93724aA.A00(1110));
                return zA0V;
            case 3:
                Message message3 = (Message) obj;
                C24750yX.A0I(message3, c209359xQ);
                String string = c209359xQ.A00.getString("extra_montage_message", null);
                C24750yX.A0C(string);
                ThreadKey threadKey3 = message3.A0V;
                if (threadKey3 == null) {
                    return false;
                }
                C6ZJ c6zj2 = (C6ZJ) this.A00;
                C34365GKb c34365GKbA02 = ((C145666r4) C273418w.A0D(c6zj2.A0B)).A02(c6zj2.A05, EnumC143056mU.A0R);
                c34365GKbA02.A0E = string;
                c34365GKbA02.A05 = threadKey3;
                C34365GKb.A01(c6zj2.A03, c6zj2.A04.getChildFragmentManager(), c34365GKbA02, null);
                return true;
            default:
                C24750yX.A0G(c209359xQ, 1);
                C6ZJ c6zj3 = (C6ZJ) this.A00;
                ThreadSummary threadSummary3 = c6zj3.A01;
                if (threadSummary3 == null || threadSummary3.A0i == null) {
                    return false;
                }
                C33735Fuk c33735Fuk = (C33735Fuk) AbstractC272018e.A05(100957);
                Context context = c6zj3.A03;
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(c6zj3.A04);
                ThreadSummary threadSummary4 = c6zj3.A01;
                C24750yX.A0F(threadSummary4);
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary4);
                if (view == null) {
                    throw AnonymousClass001.A0O();
                }
                String string2 = c209359xQ.A00.getString(AbstractC165597oP.A00(533), null);
                C24750yX.A0C(string2);
                C33666FtU c33666FtU = (C33666FtU) C1Y5.A00("com_facebook_messaging_polling_plugins_interfaces_pollplanningactions_PollDetailsPlanningActionsInterfaceSpec", "All", new Object[]{context, threadKeyA0b, view, string2, c6zj3.A05});
                FT3 ft3 = new FT3();
                ft3.A00 = c33666FtU;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c33735Fuk.A00 = ft3;
                C0Kf c0Kf = C2TA.A01;
                C34098G5d c34098G5d = c33666FtU.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c34098G5d.A07;
                c1ye.A05("messaging.polling.pollplanningactions.PollDetailsPlanningActionsInterfaceSpec", "createDialogItem");
                try {
                    int i = c34098G5d.A00;
                    int i2 = i;
                    if (i == -1) {
                        ?? A1N = AnonymousClass001.A1N(C34098G5d.A00(c34098G5d) ? 1 : 0);
                        c34098G5d.A00 = A1N;
                        i2 = A1N;
                    }
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                    if (C34098G5d.A00(c34098G5d)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.polls.polldeletion.polldetailsaction.PollDetailsActionImplementation", "createDialogItem");
                        try {
                            try {
                                PollDetailsActionImplementation pollDetailsActionImplementation = c34098G5d.A05;
                                GSX gsxA02 = GSX.A02(1);
                                gsxA02.A03 = 2132030598;
                                gsxA02.A01 = AbstractC165617oR.A0D(pollDetailsActionImplementation.A02).A01();
                                gsxA02.A00 = C01872._name_removed__res_0x7f1802b7;
                                ECI.A1E(c0Kf, new MenuDialogItem(gsxA02), arrayListA0u);
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                    c1ye.A00();
                    if (arrayListA0u.isEmpty()) {
                        return false;
                    }
                    C1518378o c1518378o = new C1518378o();
                    c1518378o.A00 = 2132030568;
                    c1518378o.A03 = arrayListA0u;
                    MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                    menuDialogFragmentA06.A02 = new C35099GkZ(c33735Fuk, 0);
                    menuDialogFragmentA06.A0x(c0x0A0C, "PollDetailsPlanningActionsHandler");
                    return true;
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
        }
    }
}
