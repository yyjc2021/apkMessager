package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.facebook.messaging.photos.view.VideoMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6UA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UA extends C79Z implements InterfaceC164577mQ {
    public C1SJ A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C83343tv A08;
    public InterfaceC187048r6 A09;
    public InterfaceC141096ir A0A;
    public InterfaceC164467mE A0B;
    public InterfaceC165037nE A0C;
    public InterfaceC163717ku A0D;
    public InterfaceC1519378y A0E;
    public QuickPerformanceLogger A0F;

    public static final MediaViewerTheme A00(InterfaceC187048r6 interfaceC187048r6, C6UA c6ua) {
        int iBHB;
        if (interfaceC187048r6 == null) {
            interfaceC187048r6 = (C866641o) C273418w.A0D(c6ua.A02);
        }
        int iA04 = ((C84583wT) C273418w.A0D(c6ua.A07)).A04(AbstractC93734aB.A0m(interfaceC187048r6), interfaceC187048r6.BIk());
        C273418w.A0G(c6ua.A07);
        int iA00 = C84583wT.A00(AbstractC93734aB.A0m(interfaceC187048r6), interfaceC187048r6.BIk());
        C273418w.A0G(c6ua.A07);
        ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        if (threadThemeInfoBIk == null || (iBHB = threadThemeInfoBIk.A00) == 0) {
            iBHB = migColorSchemeA0m.BHB();
        }
        return new MediaViewerTheme((Integer) AbstractC12100Xa.A0X(((C84583wT) C273418w.A0D(c6ua.A07)).A06(AbstractC93734aB.A0m(interfaceC187048r6), interfaceC187048r6.BIk())), iBHB, iA00, iA04);
    }

    private final ImmutableList A01() {
        VideoAttachmentData videoAttachmentDataA0C;
        MessagesCollection messagesCollectionAzv = this.A0E.Azv();
        if (messagesCollectionAzv == null) {
            return null;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList immutableList = messagesCollectionAzv.A01;
        int size = immutableList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return builderA0x.build();
            }
            Message messageA0i = AbstractC93734aB.A0i(immutableList, size);
            C24750yX.A0C(messageA0i);
            if (!C4IA.A03(messageA0i) && (!C2A7.A0Q(messageA0i) || (((C180888f7) C273418w.A0D(this.A03)).A00() && !C2A7.A0l(messageA0i)))) {
                ImmutableList immutableList2 = messageA0i.A18;
                if (immutableList2 == null || immutableList2.isEmpty() || !((MediaResource) C18N.A0p(immutableList2)).A16) {
                    C83343tv c83343tv = this.A08;
                    if (c83343tv.A0H(messageA0i) && (messageA0i.A0A == null || C2A7.A0E(messageA0i))) {
                        ImmutableList immutableListA0E = c83343tv.A0E(messageA0i);
                        C24750yX.A0C(immutableListA0E);
                        C4GG c4ggA0e = C18N.A0e(immutableListA0E);
                        while (c4ggA0e.hasNext()) {
                            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c4ggA0e.next();
                            C24750yX.A0F(imageAttachmentData);
                            builderA0x.add((Object) new DefaultPhotoMessageItem(imageAttachmentData, messageA0i));
                        }
                    } else if (c83343tv.A0J(messageA0i) && (videoAttachmentDataA0C = c83343tv.A0C(messageA0i)) != null) {
                        builderA0x.add((Object) new VideoMessageItem(videoAttachmentDataA0C, messageA0i));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(MediaMessageItem mediaMessageItem, int i, boolean z) {
        User user;
        boolean z2;
        ThreadKey threadKey;
        C0X0 childFragmentManager = this.A0D.getChildFragmentManager();
        if (childFragmentManager.A0B || this.A0E.BJ8() == null) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A0F;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(872953662);
        }
        InterfaceC1519378y interfaceC1519378y = this.A0E;
        ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y);
        boolean z3 = C2TH.A04(threadSummaryA00) || (threadSummaryA00 != null && ThreadKey.A0a(threadSummaryA00.A0i));
        InterfaceC1519378y interfaceC1519378y2 = this.A0E;
        C60U c60uAiQ = interfaceC1519378y2.AiQ();
        ThreadSummary threadSummary = c60uAiQ.A03;
        if ((threadSummary == null || (!threadSummary.A2L && ((threadKey = threadSummary.A0i) == null || !threadKey.A1D()))) && (!ThreadKey.A0q(interfaceC1519378y2.BIw()) || (user = (User) c60uAiQ.A06.A02("otherUser", null)) == null || (user.A02() == C2MA.NOT_BLOCKED && user.A0r.A00(1)))) {
            z2 = C2TH.A07(InterfaceC1519378y.A00(interfaceC1519378y));
        }
        C7ZS c7zs = MediaViewFragment.A1Z;
        Integer num = C0RG.A00;
        ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
        if (threadKeyBIw == null) {
            throw AnonymousClass001.A0O();
        }
        MediaViewFragment mediaViewFragmentA01 = c7zs.A01(A00(this.A09, this), threadKeyBIw, mediaMessageItem, num, null, i, z, z2, true, z3, false, false, false, false, false);
        mediaViewFragmentA01.A0Y = InterfaceC1519378y.A00(interfaceC1519378y);
        mediaViewFragmentA01.A0x(childFragmentManager, "media_view_fragment");
    }

    @Override // p000X.InterfaceC164577mQ
    public boolean BZB() {
        Fragment fragmentA0a = this.A0D.getChildFragmentManager().A0a("media_view_fragment");
        return fragmentA0a != null && fragmentA0a.isAdded();
    }

    @Override // p000X.InterfaceC164577mQ
    public void Cfh(Message message) {
        ImmutableList immutableListA0E = this.A08.A0E(message);
        C24750yX.A0C(immutableListA0E);
        if (BZB() || immutableListA0E.isEmpty()) {
            return;
        }
        Cfi((ImageAttachmentData) AbstractC93744aC.A0g(immutableListA0E, 0), message);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085 A[EDGE_INSN: B:40:0x0085->B:27:0x0085 BREAK  A[LOOP:0: B:9:0x0046->B:41:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0046 A[SYNTHETIC] */
    @Override // p000X.InterfaceC164577mQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cfi(ImageAttachmentData imageAttachmentData, Message message) {
        boolean z;
        MediaMessageItem defaultPhotoMessageItem;
        boolean z2;
        String str;
        ImageAttachmentData imageAttachmentData2;
        boolean zA1W = AbstractC93744aC.A1W(imageAttachmentData);
        C1SJ c1sj = this.A00;
        FbUserSession fbUserSession = this.A01;
        c1sj.A0C(fbUserSession, "tap_photo_message");
        ((C35221fa) C273418w.A0D(this.A05)).A07("click_point", "tap_photo_message");
        ImmutableList immutableListA01 = A01();
        ThreadKey threadKey = message.A0V;
        if (this.A0E.BJ8() == null || immutableListA01 == null || threadKey == null || message.A09 != null) {
            return;
        }
        C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(fbUserSession, 66938);
        c1738489v.A03(threadKey);
        c1738489v.A05(immutableListA01);
        C4GG c4ggA0e = C18N.A0e(immutableListA01);
        boolean z3 = false;
        while (true) {
            z = true;
            if (!c4ggA0e.hasNext()) {
                break;
            }
            defaultPhotoMessageItem = (MediaMessageItem) c4ggA0e.next();
            if (defaultPhotoMessageItem instanceof DefaultPhotoMessageItem) {
                DefaultPhotoMessageItem defaultPhotoMessageItem2 = (DefaultPhotoMessageItem) defaultPhotoMessageItem;
                Message message2 = defaultPhotoMessageItem2.A01;
                String str2 = message.A1q;
                if (str2 != null) {
                    if (message2 != null) {
                        z2 = true;
                        if (!str2.equals(message2.A1q)) {
                        }
                        if (message2 != message || z2) {
                            str = imageAttachmentData.A0C;
                            imageAttachmentData2 = defaultPhotoMessageItem2.A00;
                            String str3 = imageAttachmentData2.A0C;
                            if (str == null && str.equals(str3)) {
                                break;
                            }
                            z3 = true;
                            if (!imageAttachmentData2.equals(imageAttachmentData)) {
                                break;
                            }
                        }
                    } else {
                        continue;
                    }
                }
                z2 = false;
                if (message2 != message) {
                }
                str = imageAttachmentData.A0C;
                imageAttachmentData2 = defaultPhotoMessageItem2.A00;
                String str32 = imageAttachmentData2.A0C;
                if (str == null) {
                    z3 = true;
                    if (!imageAttachmentData2.equals(imageAttachmentData)) {
                    }
                }
                A02(defaultPhotoMessageItem, zA1W ? 1 : 0, z);
                this.A0C.Cgh();
            }
        }
        z3 = true;
        if (defaultPhotoMessageItem != null) {
            z = false;
        } else {
            C273418w.A06(this.A04).DBI("MediaViewerHandlerImpl", AbstractC10760Rg.A1D("Clicked media item not found in loaded media. Matching message found: ", z3));
            defaultPhotoMessageItem = new DefaultPhotoMessageItem(imageAttachmentData, message);
        }
        A02(defaultPhotoMessageItem, zA1W ? 1 : 0, z);
        this.A0C.Cgh();
    }

    @Override // p000X.InterfaceC164577mQ
    public void Cfj(Message message, int i) {
        if (BZB()) {
            return;
        }
        C83343tv c83343tv = this.A08;
        FbUserSession fbUserSession = this.A01;
        VideoAttachmentData videoAttachmentDataA0C = c83343tv.A0C(message);
        ImmutableList immutableListA01 = A01();
        if (videoAttachmentDataA0C != null) {
            ThreadKey threadKey = message.A0V;
            if (this.A0E.BJ8() == null || immutableListA01 == null || threadKey == null || message.A09 != null) {
                return;
            }
            C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(fbUserSession, 66938);
            c1738489v.A03(threadKey);
            c1738489v.A05(immutableListA01);
            A02(new VideoMessageItem(videoAttachmentDataA0C, message), i, false);
            this.A0C.Cgh();
        }
    }

    @Override // p000X.InterfaceC164577mQ
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        this.A09 = interfaceC187048r6;
    }
}
