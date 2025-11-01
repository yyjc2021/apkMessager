package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.photos.view.VideoMessageItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.viewonce.nux.ViewOncePermanentNuxFragment;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.UserKey;
import com.facebook.video.engine.api.VideoDataSource;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DOC implements InterfaceC44613KzX {
    public final /* synthetic */ MediaViewFragment A00;

    public DOC(MediaViewFragment mediaViewFragment) {
        this.A00 = mediaViewFragment;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BPs(String str) {
        MediaViewFragment mediaViewFragment = this.A00;
        MediaViewFragment.A0N(mediaViewFragment, C0RG.A0u);
        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(mediaViewFragment.A1N);
        ThreadKey threadKey = mediaViewFragment.A0X;
        String str2 = "threadKey";
        if (threadKey != null) {
            C22470AmA.A00(EnumC26024CNy.valueOf(str), EnumC26018CNs.MEDIA_VIEWER, threadKey, c22470AmAA0Y, "click", 0, 0L);
            C40995JaQ c40995JaQ = mediaViewFragment.A0I;
            if (c40995JaQ == null) {
                str2 = "mediaViewPagerController";
            } else {
                MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
                mediaViewFragment.A0c = mediaMessageItemA03;
                if (mediaMessageItemA03 == null) {
                    return true;
                }
                C27647CzI c27647CzI = (C27647CzI) C273418w.A0D(mediaViewFragment.A1K);
                Context contextRequireContext = mediaViewFragment.requireContext();
                ThreadKey threadKey2 = mediaViewFragment.A0X;
                if (threadKey2 != null) {
                    c27647CzI.A01(contextRequireContext, mediaMessageItemA03, AbstractC22355AkG.A0C(mediaViewFragment), threadKey2, "MEDIA_VIEWER", C29691Dwk.A01(mediaViewFragment, mediaMessageItemA03, 14), C29333Dqw.A00);
                    return true;
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BPu() {
        MediaViewFragment mediaViewFragment = this.A00;
        MediaViewFragment.A0N(mediaViewFragment, C0RG.A0Y);
        MediaViewFragment.A0O(mediaViewFragment, "Add to story");
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQJ() {
        NavigationTrigger navigationTriggerA00;
        AbstractC26206CYn abstractC26206CYn;
        ThreadKey threadKey;
        Context context;
        Function0 function0A00;
        MediaViewFragment mediaViewFragment = this.A00;
        Integer num = C0RG.A00;
        MediaViewFragment.A0N(mediaViewFragment, num);
        MediaViewFragment.A0M(mediaViewFragment, num);
        String strA00 = "fbUserSession";
        if (mediaViewFragment.A0A != null) {
            if (C18N.A1X(C1CO.A03(), 72340744051889989L)) {
                Integer num2 = mediaViewFragment.A0j;
                if (num2 == null) {
                    strA00 = AbstractC93724aA.A00(91);
                } else {
                    navigationTriggerA00 = NavigationTrigger.A00(C51R.A60, num2 == C0RG.A01 ? "messenger_thread_shared_media_gallery" : "messenger_media_viewer");
                }
            } else {
                navigationTriggerA00 = null;
            }
            MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
            if (mediaMessageItem == null) {
                return false;
            }
            D3S d3s = mediaViewFragment.A0G;
            if (d3s == null) {
                strA00 = "mediaViewerForwardHandler";
            } else {
                FbUserSession fbUserSession = mediaViewFragment.A0A;
                if (fbUserSession != null) {
                    ThreadKey threadKey2 = mediaMessageItem.Ayd().A0K;
                    if (threadKey2 == null) {
                        threadKey2 = d3s.A06;
                    }
                    if (threadKey2.A15() || ((C41201r9) d3s.A01.get()).A07(threadKey2) || threadKey2.A16()) {
                        C5VS c5vs = new C5VS();
                        c5vs.A08(mediaMessageItem.Ayd());
                        Message messageAzZ = mediaMessageItem.AzZ();
                        if (messageAzZ == null || messageAzZ.A1q == null) {
                            c5vs.A0z = C51X.A00(d3s.A04);
                        }
                        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                        A6P a6p = (A6P) C273418w.A0D(d3s.A05);
                        ThreadKey threadKey3 = d3s.A06;
                        C5QF c5qf = new C5QF(a6p.A0H(fbUserSession, threadKey3, mediaResourceA0p, "", mediaResourceA0p.A10));
                        c5qf.A05(C2A9.A0N);
                        c5qf.A1v = null;
                        String strAzM = mediaMessageItem.AzM();
                        if (strAzM != null) {
                            c5qf.A0D(strAzM);
                        }
                        if (messageAzZ != null) {
                            c5qf.A05 = messageAzZ.A05;
                            ParticipantInfo participantInfo = messageAzZ.A0L;
                            if (participantInfo != null) {
                                c5qf.A0L = participantInfo;
                            }
                        }
                        C03G c03gA0x = AbstractC22352AkD.A0x();
                        Message messageA0g = AbstractC93734aB.A0g(c5qf);
                        c03gA0x.element = messageA0g;
                        ParticipantInfo participantInfo2 = messageA0g.A0L;
                        if (participantInfo2 != null) {
                            C273418w.A0G(d3s.A03);
                            ImmutableList immutableList = C2A7.A06;
                            if (C24750yX.areEqual(((UserKey) AbstractC272018e.A05(66272)).f3830id, participantInfo2.A0G.f3830id)) {
                                C5QF c5qf2 = new C5QF((Message) c03gA0x.element);
                                c5qf2.A2B = true;
                                c03gA0x.element = AbstractC93734aB.A0g(c5qf2);
                            }
                        }
                        abstractC26206CYn = (AbstractC26206CYn) C1C7.A02(null, fbUserSession, 81933);
                        threadKey = mediaMessageItem.Ayd().A0K;
                        if (threadKey == null) {
                            threadKey = threadKey3;
                        }
                        if (!abstractC26206CYn.A01(threadKey, mediaMessageItem)) {
                            boolean zA02 = abstractC26206CYn.A02(threadKey, mediaMessageItem);
                            Message message = (Message) c03gA0x.element;
                            GDE gde = (GDE) C273418w.A0D(d3s.A02);
                            Context context2 = d3s.A00;
                            if (navigationTriggerA00 == null) {
                                navigationTriggerA00 = NavigationTrigger.A00(C51R.A60, AbstractC93724aA.A00(92));
                            }
                            gde.A02(context2, message, navigationTriggerA00, zA02);
                            return true;
                        }
                        context = d3s.A00;
                        function0A00 = C22496Ama.A00(c03gA0x, d3s, navigationTriggerA00, 42);
                    } else {
                        Message messageAzZ2 = mediaMessageItem.AzZ();
                        abstractC26206CYn = (AbstractC26206CYn) C1C7.A02(null, fbUserSession, 81933);
                        threadKey = mediaMessageItem.Ayd().A0K;
                        if (threadKey == null) {
                            threadKey = d3s.A06;
                        }
                        if (!abstractC26206CYn.A01(threadKey, mediaMessageItem)) {
                            D3S.A00(d3s, messageAzZ2, mediaMessageItem, navigationTriggerA00, abstractC26206CYn.A02(threadKey, mediaMessageItem));
                            return true;
                        }
                        context = d3s.A00;
                        function0A00 = new C22534AnD(11, fbUserSession, messageAzZ2, mediaMessageItem, d3s, navigationTriggerA00);
                    }
                    abstractC26206CYn.A00(context, threadKey, function0A00);
                    return true;
                }
            }
        }
        C24750yX.A0O(strA00);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQL() {
        MediaViewFragment mediaViewFragment = this.A00;
        MediaViewFragment.A0N(mediaViewFragment, C0RG.A0j);
        MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
        if (mediaMessageItem == null) {
            return false;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("media_item", mediaMessageItem);
        C37757Hwx c37757Hwx = new C37757Hwx();
        c37757Hwx.setArguments(bundleA0G);
        mediaViewFragment.A0N = c37757Hwx;
        c37757Hwx.A01 = new JML(mediaViewFragment);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(mediaViewFragment);
        c0a7A0L.A0S(c37757Hwx, AbstractC93724aA.A00(782), R.id._name_removed__res_0x7f0b0dab);
        c0a7A0L.A06();
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQZ() {
        MediaViewFragment mediaViewFragment = this.A00;
        Integer num = C0RG.A00;
        MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
        if (mediaMessageItem != null) {
            C41853JqY c41853JqY = mediaViewFragment.A0K;
            if (c41853JqY == null) {
                C24750yX.A0O("mediaViewerLogger");
                throw C0RU.createAndThrow();
            }
            Long lValueOf = Long.valueOf(mediaMessageItem.Ayd().A08);
            C24750yX.A0G(num, 0);
            C62112rg c62112rgA0A = C18O.A0A(c41853JqY.A00, C18M.A00(2052));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("error_message", null);
                c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
                c62112rgA0A.A7f(AnonymousClass000.A00(122), null);
                c62112rgA0A.A5q(C83W.CLICK, AbstractC36434HSp.A00(9));
                AbstractC93734aB.A1M(c62112rgA0A, c41853JqY.A01);
                c62112rgA0A.A7f("media_type", c41853JqY.A02);
                c62112rgA0A.A6X("position", null);
                c62112rgA0A.A6X(TraceFieldType.Duration, lValueOf);
                c62112rgA0A.Beo();
            }
        }
        InterfaceC36397HQx interfaceC36397HQx = mediaViewFragment.A0O;
        if (interfaceC36397HQx == null) {
            return true;
        }
        interfaceC36397HQx.CEW("ellipsis");
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQj() {
        MediaViewFragment mediaViewFragment = this.A00;
        MediaViewFragment.A0N(mediaViewFragment, C0RG.A0N);
        MediaViewFragment.A0O(mediaViewFragment, "Remix");
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQk(Function0 function0, int i) {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQl(int i) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017c  */
    @Override // p000X.InterfaceC44613KzX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BQr() throws NumberFormatException {
        MediaMessageItem mediaMessageItem;
        String strA00;
        String str;
        SettableFuture settableFutureA07;
        C28534DcO c28534DcOA00;
        VideoAttachmentData videoAttachmentData;
        MediaViewFragment mediaViewFragment = this.A00;
        Integer num = C0RG.A01;
        MediaViewFragment.A0N(mediaViewFragment, num);
        MediaViewFragment.A0M(mediaViewFragment, num);
        SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = mediaViewFragment.A0V;
        if (sharedAlbumMediaViewerArgs == null) {
            mediaMessageItem = mediaViewFragment.A0e;
            if (mediaMessageItem != null) {
                C273418w.A06(mediaViewFragment.A16).DBI("MediaViewFragment", "SelectedMediaItem is null when try to handle save clicked");
            } else if (mediaMessageItem.Ayd().A0R == C5VO.A0I) {
                C34820Gfu c34820GfuA06 = MediaViewFragment.A06(mediaViewFragment);
                if (c34820GfuA06 != null) {
                    c34820GfuA06.ABM();
                }
                ThreadKey threadKey = mediaViewFragment.A0X;
                if (threadKey != null) {
                    str = "themeWrappedContext";
                    if (threadKey.A15()) {
                        C41996JtR c41996JtR = (C41996JtR) C273418w.A0D(mediaViewFragment.A1J);
                        Context context = mediaViewFragment.A06;
                        if (context != null) {
                            MediaResource mediaResourceAyd = mediaMessageItem.Ayd();
                            Uri uri = mediaResourceAyd.A0G;
                            String strA02 = mediaResourceAyd.A02();
                            C22554AnZ c22554AnZ = new C22554AnZ(c34820GfuA06, 38);
                            C24750yX.A0G(uri, 1);
                            c41996JtR.A04(context, uri, mediaViewFragment, strA02, c22554AnZ, false);
                            return true;
                        }
                    } else {
                        if (mediaMessageItem instanceof VideoMessageItem) {
                            videoAttachmentData = ((VideoMessageItem) mediaMessageItem).A02;
                        } else {
                            Parcelable.Creator creator = VideoDataSource.CREATOR;
                            C45V c45v = new C45V();
                            c45v.A03 = mediaMessageItem.Ayd().A0G;
                            VideoDataSource videoDataSource = new VideoDataSource(c45v);
                            AnonymousClass492 anonymousClass492 = AnonymousClass492.MESSAGE_ATTACHMENT;
                            List listA07 = C24750yX.A07(videoDataSource);
                            String strA022 = mediaMessageItem.Ayd().A02();
                            videoAttachmentData = new VideoAttachmentData(null, null, null, anonymousClass492, null, null, null, null, strA022 != null ? strA022 : null, null, null, null, null, listA07, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, false, false, false);
                        }
                        C137366cA c137366cA = (C137366cA) C273418w.A0D(mediaViewFragment.A1D);
                        CallerContext callerContextA08 = CallerContext.A08(mediaViewFragment.getClass(), "video_save_video_view");
                        Context context2 = mediaViewFragment.A06;
                        if (context2 != null) {
                            InterfaceC165107nL interfaceC165107nL = mediaViewFragment.A0g;
                            if (interfaceC165107nL == null) {
                                str = "runtimePermissionsManager";
                            } else {
                                settableFutureA07 = c137366cA.A0B(context2, callerContextA08, videoAttachmentData, interfaceC165107nL, true);
                                if (c34820GfuA06 != null) {
                                    c28534DcOA00 = C28534DcO.A00(c34820GfuA06, 44);
                                    C273418w.A0J(mediaViewFragment.A1R, c28534DcOA00, settableFutureA07);
                                    return true;
                                }
                            }
                        }
                    }
                } else {
                    str = "threadKey";
                }
                C24750yX.A0O(str);
            } else {
                C34820Gfu c34820GfuA062 = MediaViewFragment.A06(mediaViewFragment);
                if (c34820GfuA062 != null) {
                    c34820GfuA062.ABM();
                }
                ThreadKey threadKey2 = mediaViewFragment.A0X;
                if (threadKey2 != null) {
                    strA00 = "themeWrappedContext";
                    if (threadKey2.A19()) {
                        C23927BRe c23927BRe = new C23927BRe(C24750yX.A03(mediaMessageItem.AsZ()), 1, mediaMessageItem.Ayd().A0y, mediaMessageItem.AyR(), mediaMessageItem.BV8());
                        C41996JtR c41996JtR2 = (C41996JtR) C273418w.A0D(mediaViewFragment.A1J);
                        Context context3 = mediaViewFragment.A06;
                        if (context3 != null) {
                            c41996JtR2.A06(context3, mediaViewFragment, c23927BRe, new C22554AnZ(c34820GfuA062, 37));
                            return true;
                        }
                    } else {
                        Message messageAzZ = mediaMessageItem.AzZ();
                        ImmutableList immutableList = C2A7.A06;
                        if (messageAzZ != null) {
                            boolean z = ThreadKey.A0v(messageAzZ.A0V);
                            str = "runtimePermissionsManager";
                            if (z || mediaMessageItem.Ayd().A02() == null) {
                                C137366cA c137366cA2 = (C137366cA) C273418w.A0D(mediaViewFragment.A1D);
                                CallerContext callerContextA082 = CallerContext.A08(mediaViewFragment.getClass(), "photo_save_photo_view");
                                Context context4 = mediaViewFragment.A06;
                                if (context4 != null) {
                                    InterfaceC165107nL interfaceC165107nL2 = mediaViewFragment.A0g;
                                    if (interfaceC165107nL2 != null) {
                                        settableFutureA07 = c137366cA2.A07(context4, mediaMessageItem.Ayd().A0G, callerContextA082, interfaceC165107nL2);
                                        if (c34820GfuA062 != null) {
                                            c28534DcOA00 = C28534DcO.A00(c34820GfuA062, 43);
                                            C273418w.A0J(mediaViewFragment.A1R, c28534DcOA00, settableFutureA07);
                                            return true;
                                        }
                                    }
                                }
                            } else {
                                C0M4 c0m4 = mediaViewFragment.A1D.A00;
                                C137366cA c137366cA3 = (C137366cA) c0m4.get();
                                FbUserSession fbUserSession = mediaViewFragment.A0A;
                                if (fbUserSession == null) {
                                    str = "fbUserSession";
                                } else {
                                    CallerContext callerContextA083 = CallerContext.A08(mediaViewFragment.getClass(), "photo_save_photo_view");
                                    Context context5 = mediaViewFragment.A06;
                                    if (context5 != null) {
                                        c0m4.get();
                                        PhotoToDownload photoToDownloadA00 = C137366cA.A00(mediaMessageItem);
                                        InterfaceC165107nL interfaceC165107nL3 = mediaViewFragment.A0g;
                                        if (interfaceC165107nL3 != null) {
                                            settableFutureA07 = c137366cA3.A09(context5, fbUserSession, null, callerContextA083, photoToDownloadA00, interfaceC165107nL3);
                                            if (c34820GfuA062 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(strA00);
                }
                C24750yX.A0O(str);
            }
            return true;
        }
        Integer num2 = mediaViewFragment.A0j;
        if (num2 == null) {
            strA00 = AbstractC93724aA.A00(91);
        } else if (num2 == C0RG.A0N) {
            C40995JaQ c40995JaQ = mediaViewFragment.A0I;
            if (c40995JaQ == null) {
                strA00 = "mediaViewPagerController";
            } else {
                long j = Long.parseLong(C18N.A0w(sharedAlbumMediaViewerArgs.A02, c40995JaQ.A03.A0I()));
                C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(mediaViewFragment.A1N);
                ThreadKey threadKey3 = mediaViewFragment.A0X;
                if (threadKey3 != null) {
                    C22470AmA.A06(EnumC26024CNy.MEDIA_VIEWER, threadKey3, c22470AmAA0Y, "button_save", "click", AbstractC22360AkL.A0u(j), sharedAlbumMediaViewerArgs.A00);
                    mediaMessageItem = mediaViewFragment.A0e;
                    if (mediaMessageItem != null) {
                    }
                    return true;
                }
                strA00 = "threadKey";
            }
        }
        C24750yX.A0O(strA00);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQt() {
        MediaViewFragment mediaViewFragment = this.A00;
        String str = mediaViewFragment.A0k;
        if (str == null) {
            return true;
        }
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 == null) {
                return true;
            }
            C140926iV c140926iV = (C140926iV) C273418w.A0D(mediaViewFragment.A1A);
            FbUserSession fbUserSession = mediaViewFragment.A0A;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c140926iV.A0L(mediaViewFragment.requireContext(), uriA04, fbUserSession, EnumC93794aH.A09);
            return true;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return true;
        }
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQy() {
        MediaViewFragment mediaViewFragment = this.A00;
        Integer num = C0RG.A0C;
        MediaViewFragment.A0N(mediaViewFragment, num);
        MediaViewFragment.A0M(mediaViewFragment, num);
        InterfaceC36397HQx interfaceC36397HQx = mediaViewFragment.A0O;
        if (interfaceC36397HQx != null) {
            interfaceC36397HQx.CEW("share");
        }
        MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
        if (mediaMessageItem != null) {
            C5VO c5vo = mediaMessageItem.Ayd().A0R;
            String str = "threadKey";
            if (c5vo == C5VO.A0I) {
                ThreadKey threadKey = mediaViewFragment.A0X;
                if (threadKey != null) {
                    if (threadKey.A15()) {
                        C41996JtR c41996JtR = (C41996JtR) C273418w.A0D(mediaViewFragment.A1J);
                        Context context = mediaViewFragment.A06;
                        if (context != null) {
                            MediaResource mediaResourceAyd = mediaMessageItem.Ayd();
                            c41996JtR.A04(context, mediaResourceAyd.A0G, mediaViewFragment, mediaResourceAyd.A02(), new C22554AnZ(mediaViewFragment, 40), true);
                            return true;
                        }
                    } else {
                        Parcelable.Creator creator = VideoDataSource.CREATOR;
                        C45V c45v = new C45V();
                        c45v.A03 = mediaMessageItem.Ayd().A0G;
                        VideoDataSource videoDataSource = new VideoDataSource(c45v);
                        AnonymousClass492 anonymousClass492 = AnonymousClass492.MESSAGE_ATTACHMENT;
                        List listA07 = C24750yX.A07(videoDataSource);
                        String strA02 = mediaMessageItem.Ayd().A02();
                        VideoAttachmentData videoAttachmentData = new VideoAttachmentData(null, null, null, anonymousClass492, null, null, null, null, strA02 != null ? strA02 : null, null, null, null, null, listA07, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, false, false, false);
                        C137366cA c137366cA = (C137366cA) C273418w.A0D(mediaViewFragment.A1D);
                        CallerContext callerContextA08 = CallerContext.A08(mediaViewFragment.getClass(), "video_save_video_view");
                        Context context2 = mediaViewFragment.A06;
                        if (context2 != null) {
                            InterfaceC165107nL interfaceC165107nL = mediaViewFragment.A0g;
                            if (interfaceC165107nL != null) {
                                C273418w.A0J(mediaViewFragment.A1R, C28534DcO.A00(mediaViewFragment, 45), c137366cA.A0B(context2, callerContextA08, videoAttachmentData, interfaceC165107nL, false));
                                return true;
                            }
                            str = "runtimePermissionsManager";
                        }
                    }
                    str = "themeWrappedContext";
                }
            } else {
                if (c5vo != C5VO.A0G) {
                    C18960nH.A0N("MediaViewFragment", "handleShareClicked with unexpected MediaResource.Type %s", c5vo.DBSerialValue);
                    return true;
                }
                FbUserSession fbUserSession = mediaViewFragment.A0A;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    AbstractC26206CYn abstractC26206CYn = (AbstractC26206CYn) C1C7.A05(fbUserSession, 81933);
                    ThreadKey threadKey2 = mediaViewFragment.A0X;
                    if (threadKey2 != null) {
                        if (!abstractC26206CYn.A01(threadKey2, mediaMessageItem)) {
                            MediaViewFragment.A0L(mediaViewFragment, mediaMessageItem);
                            return true;
                        }
                        Context context3 = mediaViewFragment.getContext();
                        if (context3 != null) {
                            ThreadKey threadKey3 = mediaViewFragment.A0X;
                            if (threadKey3 != null) {
                                abstractC26206CYn.A00(context3, threadKey3, C29691Dwk.A01(mediaViewFragment, mediaMessageItem, 13));
                                return true;
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C273418w.A06(mediaViewFragment.A16).DBI("MediaViewFragment", "SelectedMediaItem is null when try to handle share clicked");
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BR8() {
        MediaViewFragment mediaViewFragment = this.A00;
        AbstractC272018e.A05(66089);
        C0X0 c0x0BH4 = mediaViewFragment.requireActivity().BH4();
        C24750yX.A0C(c0x0BH4);
        if (mediaViewFragment.A0A == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        new ViewOncePermanentNuxFragment().A0x(c0x0BH4, "ViewOncePermanentNuxFragment");
        return true;
    }
}
