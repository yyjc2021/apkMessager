package p000X;

import android.R;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gw6 implements S2B {

    /* renamed from: $t */
    public final int f1939$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public Gw6(int i, Object obj, Object obj2, Object obj3) {
        this.f1939$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.S2B
    public void onClick(View view) {
        Object objA0D;
        C31774Et9 c31774Et9;
        C185128nE c185128nE;
        C209149wt c209149wt;
        FOS fos;
        switch (this.f1939$t) {
            case 0:
                ((C33703Fu8) this.A01).A00.A1e((MessengerAccountInfo) this.A00);
                objA0D = C273418w.A0D(((C34414GQf) this.A02).A05);
                ((C27506CwL) objA0D).A00();
                break;
            case 1:
                F4O.A0E(((C33703Fu8) this.A01).A00, (MessengerAccountInfo) this.A00);
                objA0D = C273418w.A0D(((C34414GQf) this.A02).A05);
                ((C27506CwL) objA0D).A00();
                break;
            case 2:
                C34406GPw c34406GPw = (C34406GPw) this.A00;
                Context context = (Context) this.A01;
                long j = ((SavedReplyItem) this.A02).A00;
                c34406GPw.A06.get();
                MigColorScheme migColorScheme = c34406GPw.A0D;
                C24750yX.A0I(context, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                c23061AwO.A04();
                c23061AwO.A0M(2132034620);
                c23061AwO.A05(2132025970);
                c23061AwO.A0D(new GTP(c34406GPw, j, 0), 2132021600);
                c23061AwO.A07(GUS.A00(c34406GPw, 65));
                c23061AwO.A03();
                objA0D = c34406GPw.A08.get();
                ((C27506CwL) objA0D).A00();
                break;
            case 3:
                ((C27506CwL) this.A01).A00();
                C4H5 c4h5 = ((C31969EwZ) this.A02).A04;
                Integer num = C0RG.A0C;
                SavedReplyItem savedReplyItem = (SavedReplyItem) this.A00;
                c4h5.ARf(new ChangeSavedRepliesModeEvent(new C46118Lqn(Long.valueOf(savedReplyItem.A00), savedReplyItem.A0C, savedReplyItem.A0B, savedReplyItem.A06, savedReplyItem.A07), num));
                break;
            case 4:
                ((HR4) this.A01).BPg();
                c31774Et9 = (C31774Et9) this.A00;
                if (c31774Et9 != null && c31774Et9.A0C) {
                    c185128nE = (C185128nE) C273418w.A0D(((LobbyRootView) this.A02).A0N);
                    c209149wt = new C209149wt();
                    fos = FOS.A01;
                    c209149wt.A00 = fos;
                    c209149wt.A00(EnumC32517FNt.EMPTY_LOBBY);
                    c209149wt.A02 = FOQ.A01;
                    c209149wt.A05 = c31774Et9.BBC();
                    c185128nE.A03(new C209619xx(c209149wt));
                    break;
                }
                break;
            case 5:
                ((HR4) this.A01).Bdd();
                c31774Et9 = (C31774Et9) this.A00;
                if (c31774Et9 != null && c31774Et9.A0C) {
                    c185128nE = (C185128nE) C273418w.A0D(((LobbyRootView) this.A02).A0N);
                    c209149wt = new C209149wt();
                    fos = FOS.A06;
                    c209149wt.A00 = fos;
                    c209149wt.A00(EnumC32517FNt.EMPTY_LOBBY);
                    c209149wt.A02 = FOQ.A01;
                    c209149wt.A05 = c31774Et9.BBC();
                    c185128nE.A03(new C209619xx(c209149wt));
                    break;
                }
                break;
            case 6:
                GBA gba = (GBA) this.A02;
                ((G8R) C273418w.A0D(gba.A01)).A00(gba.A00, (AbstractC34804Gfb) this.A01, GBA.A00((FbUserSession) this.A00) ? C0RG.A0C : C0RG.A00);
                break;
            case 7:
                C24750yX.A0G(view, 0);
                C35465Gsm c35465Gsm = (C35465Gsm) this.A00;
                InterfaceC89594Fw interfaceC89594Fw = C31979Ewj.A09;
                ImmutableList.Builder builder = ImmutableList.builder();
                SendButtonStates sendButtonStatesA00 = c35465Gsm.B0k().A0I;
                HPQ hpq = (HPQ) ((GIZ) c35465Gsm.B0k().A0P.get(0)).A01.get(0);
                if ((hpq instanceof InterfaceC36425HSf) && (hpq instanceof GsP)) {
                    builder.add((Object) ((GsP) hpq).A02);
                }
                C4GG c4ggA0e = C18N.A0e(builder.build());
                while (c4ggA0e.hasNext()) {
                    sendButtonStatesA00 = SendButtonStates.A00(ECF.A0m(c4ggA0e), sendButtonStatesA00, SendState.SENT);
                }
                C4GG c4ggA0e2 = C18N.A0e(builder.build());
                while (c4ggA0e2.hasNext()) {
                    ThreadKey threadKey = (ThreadKey) c4ggA0e2.next();
                    C24750yX.A0F(threadKey);
                    c35465Gsm.Cu0(view, null, threadKey, null, null, SendState.SEND, null, "external_share", false);
                }
                c35465Gsm.AGJ();
                break;
            case 8:
                ((HR3) this.A00).CgC((ThreadKey) this.A01, (User) this.A02);
                break;
            default:
                C33975FzD c33975FzD = (C33975FzD) AbstractC272018e.A05(99796);
                Context context2 = (Context) this.A01;
                MigColorScheme migColorScheme2 = (MigColorScheme) this.A00;
                C273418w.A0G(c33975FzD.A00);
                C23061AwO c23061AwO2 = new C23061AwO(context2, migColorScheme2);
                AbstractC22354AkF.A12(context2, c23061AwO2, 2132025919);
                AbstractC22354AkF.A11(context2, c23061AwO2, 2132025918);
                c23061AwO2.A0G(GUM.A00, context2.getString(R.string.ok));
                c23061AwO2.A03();
                break;
        }
    }
}
