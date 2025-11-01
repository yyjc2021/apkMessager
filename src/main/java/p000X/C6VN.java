package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.ephemeralmedia.viewer.EphemeralMediaViewerFragment;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.facebook.messaging.photos.view.VideoMessageItem;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6VN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VN extends C79Z implements InterfaceC162587iy {
    public final FbUserSession A00;
    public final InterfaceC163717ku A03;
    public final InterfaceC1519378y A04;
    public final Context A05;
    public final InterfaceC165037nE A06;
    public final C273418w A02 = C273518x.A00(68283);
    public final C273418w A01 = C273518x.A00(32879);

    public C6VN(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC165037nE interfaceC165037nE, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        this.A00 = fbUserSession;
        this.A05 = context;
        this.A03 = interfaceC163717ku;
        this.A04 = interfaceC1519378y;
        this.A06 = interfaceC165037nE;
        interfaceC163697ks.Cm5(this);
    }

    private final MediaMessageItem A00(Message message) {
        VideoAttachmentData videoAttachmentDataA0C;
        MediaMessageItem videoMessageItem;
        C0M4 c0m4 = this.A01.A00;
        boolean zA0H = ((C83343tv) c0m4.get()).A0H(message);
        C83343tv c83343tv = (C83343tv) c0m4.get();
        if (zA0H) {
            ImmutableList immutableListA0E = c83343tv.A0E(message);
            C24750yX.A0C(immutableListA0E);
            Object objA0p = C18N.A0p(immutableListA0E);
            C24750yX.A0C(objA0p);
            videoMessageItem = new DefaultPhotoMessageItem((ImageAttachmentData) objA0p, message);
        } else {
            if (!c83343tv.A0J(message) || (videoAttachmentDataA0C = ((C83343tv) c0m4.get()).A0C(message)) == null) {
                return null;
            }
            videoMessageItem = new VideoMessageItem(videoAttachmentDataA0C, message);
        }
        return videoMessageItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0102  */
    @Override // p000X.InterfaceC162587iy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C3B(C181488gO c181488gO) {
        ThreadKey threadKey;
        ImmutableList immutableListM410of;
        MediaMessageItem mediaMessageItemA00;
        String str;
        C0X0 childFragmentManager = this.A03.getChildFragmentManager();
        if (C0A8.A01(childFragmentManager)) {
            Fragment fragmentA0a = childFragmentManager.A0a("ephemeral_media_viewer_fragment");
            if (fragmentA0a == null || !fragmentA0a.isAdded()) {
                ((C134986Uu) C273418w.A0D(this.A02)).A01("Click on ephemeral_media");
                Message message = c181488gO.A03;
                C24750yX.A0B(message);
                FbUserSession fbUserSession = this.A00;
                InterfaceC1519378y interfaceC1519378y = this.A04;
                MessagesCollection messagesCollectionAzv = interfaceC1519378y.Azv();
                C181278g2 c181278g2 = (C181278g2) AbstractC29061Hl.A06(fbUserSession, 66539);
                if (interfaceC1519378y.BJ8() == null || (threadKey = message.A0V) == null || messagesCollectionAzv == null || !C2A7.A0Q(message) || c181278g2.A00(message)) {
                    return;
                }
                if (!AbstractC209799ya.A01(message)) {
                    EphemeralMediaState ephemeralMediaStateA00 = AbstractC209799ya.A00(message);
                    C180898f8 c180898f8 = (C180898f8) AbstractC29061Hl.A06(fbUserSession, 66664);
                    if (EphemeralMediaState.SEEN == ephemeralMediaStateA00 && (str = message.A1f) != null && c180898f8.A03.contains(str)) {
                        MediaMessageItem mediaMessageItemA002 = A00(message);
                        if (mediaMessageItemA002 != null) {
                            immutableListM410of = ImmutableList.m411of((Object) mediaMessageItemA002);
                        }
                    } else {
                        EphemeralMediaState ephemeralMediaState = EphemeralMediaState.UNSEEN;
                        if (ephemeralMediaState == ephemeralMediaStateA00) {
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            ImmutableList immutableList = messagesCollectionAzv.A01;
                            int size = immutableList.size();
                            for (int i = 0; i < size; i++) {
                                Message messageA0i = AbstractC93734aB.A0i(immutableList, i);
                                C24750yX.A0C(messageA0i);
                                if (C2A7.A0Q(messageA0i)) {
                                    if (AbstractC209799ya.A00(messageA0i) == ephemeralMediaState && (mediaMessageItemA00 = A00(messageA0i)) != null) {
                                        builderA0x.add((Object) mediaMessageItemA00);
                                    }
                                    String str2 = messageA0i.A1f;
                                    if (str2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    if (str2.equals(message.A1f)) {
                                        break;
                                    }
                                }
                            }
                            immutableListM410of = builderA0x.build();
                        } else {
                            immutableListM410of = ImmutableList.m410of();
                        }
                    }
                }
                C24750yX.A0C(immutableListM410of);
                if (immutableListM410of.isEmpty()) {
                    return;
                }
                C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(fbUserSession, 66938);
                c1738489v.A03(threadKey);
                c1738489v.A05(immutableListM410of);
                ThreadSummary threadSummaryBJ8 = interfaceC1519378y.BJ8();
                if (threadSummaryBJ8 == null) {
                    throw AnonymousClass001.A0O();
                }
                CallerContext callerContext = EphemeralMediaViewerFragment.A09;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("message_key", message);
                bundleA0G.putParcelable("thread_summary_key", threadSummaryBJ8);
                EphemeralMediaViewerFragment ephemeralMediaViewerFragment = new EphemeralMediaViewerFragment();
                ephemeralMediaViewerFragment.setArguments(bundleA0G);
                ephemeralMediaViewerFragment.A0x(childFragmentManager, "ephemeral_media_viewer_fragment");
            }
        }
    }
}
