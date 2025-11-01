package p000X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharedimage.sharedmediareactions.SharedMediaWithReactions;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes6.dex */
public final class DLT implements C7n9 {
    public final /* synthetic */ C27638Cz5 A00;

    public DLT(C27638Cz5 c27638Cz5) {
        this.A00 = c27638Cz5;
    }

    @Override // p000X.C7n9
    public void AVd() {
    }

    @Override // p000X.C7n9
    public void BsO(CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
    }

    @Override // p000X.C7n9
    public void Bwr() {
    }

    @Override // p000X.C7n9
    public void C8W() {
    }

    @Override // p000X.C7n9
    public void C8X() {
    }

    @Override // p000X.C7n9
    public boolean CAn(View view, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // p000X.C7n9
    public void CB0(int i) {
    }

    @Override // p000X.C7n9
    public void CB1() {
        Fragment fragmentA0a;
        C27638Cz5 c27638Cz5 = this.A00;
        C136646ar c136646ar = c27638Cz5.A09;
        if (c27638Cz5.A03.getVisibility() == 0 && c136646ar != null && !c136646ar.A1z() && ((fragmentA0a = c136646ar.getChildFragmentManager().A0a(AbstractC93724aA.A00(182))) == null || !fragmentA0a.isVisible())) {
            c27638Cz5.A01();
        }
        if (c27638Cz5.A0N) {
            c27638Cz5.A02();
        } else {
            c27638Cz5.A03();
        }
    }

    @Override // p000X.C7n9
    public void CB7() {
    }

    @Override // p000X.C7n9
    public void CBg(View view) {
    }

    @Override // p000X.C7n9
    public void CBi(View view, MotionEvent motionEvent) {
        if (view == null || motionEvent == null) {
            return;
        }
        ((C6T5) C18N.A0q(this.A00.A0M)).A05(view, motionEvent);
    }

    @Override // p000X.C7n9
    public void CEe(boolean z) {
    }

    @Override // p000X.C7n9
    public void CFl(ThreadKey threadKey) {
    }

    @Override // p000X.C7n9
    public void CIx() {
    }

    @Override // p000X.C7n9
    public void CTS(C5QV c5qv, Message message) throws NumberFormatException {
        String str;
        C27638Cz5 c27638Cz5 = this.A00;
        C136646ar c136646ar = c27638Cz5.A09;
        if (c136646ar != null) {
            c136646ar.A1b();
            c136646ar.A1a();
            c27638Cz5.A01();
        }
        C5QF c5qf = new C5QF(message);
        MediaMessageItem mediaMessageItem = c27638Cz5.A0F;
        if (mediaMessageItem != null) {
            Message messageAzZ = mediaMessageItem.AzZ();
            String strAyR = mediaMessageItem.AyR();
            if (messageAzZ != null) {
                c5qf.A0G = MessageRepliedTo.A00(messageAzZ, EnumC182988jL.A03);
                if (strAyR != null) {
                    c5qf.A1t = strAyR;
                }
            }
        }
        FbUserSession fbUserSession = c27638Cz5.A05;
        Context context = c27638Cz5.A01;
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 49653);
        if ((mediaMessageItem instanceof SharedMediaWithReactions) && c27638Cz5.A0J == C0RG.A0N) {
            SharedMediaWithReactions sharedMediaWithReactions = (SharedMediaWithReactions) mediaMessageItem;
            UserKey userKeyBDY = sharedMediaWithReactions.BDY();
            if (userKeyBDY == null || (str = userKeyBDY.f3830id) == null) {
                str = "";
            }
            C23948BRz c23948BRz = new C23948BRz(sharedMediaWithReactions.A03.A0F, message, c27638Cz5.A0E, str, sharedMediaWithReactions.A00, c27638Cz5.A00);
            C24750yX.A0H(fbUserSession, 0, context);
            CUF cuf = (CUF) C1C7.A02(null, fbUserSession, 83176);
            C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(cuf.A02);
            ThreadKey threadKey = (ThreadKey) c23948BRz.A03;
            long j = c23948BRz.A00;
            String str2 = c23948BRz.A04;
            long j2 = Long.parseLong(str2);
            C24750yX.A0G(threadKey, 0);
            C22470AmA.A03(EnumC26024CNy.MEDIA_VIEWER, EnumC26018CNs.MEDIA_VIEWER, threadKey, c22470AmAA0Y, "click", "button_send", AbstractC22360AkL.A0u(j2), null, j);
            if (threadKey.A15()) {
                AbstractC42681u7.A02(null, null, new C22471AmB(c23948BRz, context, cuf, null, 12), AbstractC93754aD.A10(), 3);
            } else {
                Message message2 = (Message) c23948BRz.A02;
                String str3 = c23948BRz.A05;
                C24750yX.A0G(message2, 0);
                C24750yX.A0G(str2, 1);
                C8WK c8wk = new C8WK();
                c8wk.A09 = str2;
                c8wk.A03 = C2A9.A0N;
                c8wk.A0B = str3;
                c8wk.A05 = EnumC182988jL.A03;
                MessageRepliedTo messageRepliedTo = new MessageRepliedTo(c8wk);
                C5QF c5qf2 = new C5QF(message2);
                c5qf2.A0G = messageRepliedTo;
                c5qf2.A1Q = 16;
                ImmutableMap.Builder builder = new ImmutableMap.Builder();
                builder.put("shared_album_contribution_id", str2);
                c5qf2.A0K(builder.build());
                Message messageA0g = AbstractC93734aB.A0g(c5qf2);
                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("shared_album_contribution_repository");
                C5QV c5qv2 = C5QV.A1I;
                Preconditions.checkNotNull(navigationTriggerA03, "mNavigationTrigger should not be null");
                ((C5QQ) AbstractC29061Hl.A06(cuf.A00, 49653)).A0N(c5qv2, null, messageA0g, null, navigationTriggerA03, "shared_album_contribution_repository", null, false);
            }
        } else {
            C24750yX.A0F(((C5QQ) C273418w.A0D(c273418wA00)).A0O(c5qv, AbstractC93734aB.A0g(c5qf), NavigationTrigger.A03("ephemeral_media_viewer"), "messenger_media_viewer"));
        }
        AbstractC22355AkG.A1V((C133746Pz) C273418w.A0D(c27638Cz5.A08), c27638Cz5.A0L);
    }

    @Override // p000X.C7n9
    public void CVw(Emoji emoji) {
    }

    @Override // p000X.C7n9
    public void Cfr(C6HV c6hv, MontageComposerFragmentParams.Builder builder) {
        C27638Cz5 c27638Cz5 = this.A00;
        C26922Cll c26922Cll = c27638Cz5.A0B;
        if (c26922Cll != null) {
            MediaMessageItem mediaMessageItem = c27638Cz5.A0F;
            Message messageAzZ = mediaMessageItem != null ? mediaMessageItem.AzZ() : null;
            if (builder != null && messageAzZ != null) {
                builder.A03 = messageAzZ;
            }
            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_media_viewer");
            if (builder == null) {
                builder = new MontageComposerFragmentParams.Builder();
            }
            MediaViewFragment mediaViewFragment = c26922Cll.A00;
            ThreadKey threadKey = mediaViewFragment.A0X;
            if (threadKey == null) {
                AbstractC22352AkD.A13();
                throw C0RU.createAndThrow();
            }
            builder.A05 = threadKey;
            builder.A02(mediaViewFragment.A0i);
            if (c6hv == null) {
                c6hv = C6HV.A0v;
            }
            builder.A0E = c6hv;
            builder.A0A = C6HZ.A02;
            builder.A0b = true;
            builder.A0D = C6HY.A03;
            MediaMessageItem mediaMessageItem2 = mediaViewFragment.A0e;
            builder.A04 = mediaMessageItem2 != null ? mediaMessageItem2.AzZ() : null;
            AbstractC157367Zs.A01(AbstractC22355AkG.A0C(mediaViewFragment), builder.A00(), navigationTriggerA03, 0);
        }
    }

    @Override // p000X.C7n9
    public void DGV() {
    }
}
