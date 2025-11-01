package p000X;

import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.GalleryOpenedEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ShowAlbumsEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryAddToAlbumLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryCloseLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryCollapsedLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryDeselectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryDidSelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryDidSendLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryEditClickLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryExpandedLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryHdNuxDismissedEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryHdSelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryHdUnselectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryLoadingLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GallerySelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GallerySendClickLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryViewOnceSelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryViewOnceUnselectLoggingEvent;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6yA */
/* loaded from: classes4.dex */
public final class C149716yA implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final ThreadKey A02;
    public final C146906tL A03 = new C146906tL();

    public C149716yA(C149706y9 c149706y9) {
        ThreadKey threadKey = c149706y9.A00;
        if (threadKey == null) {
            Preconditions.checkNotNull(threadKey);
            throw C0RU.createAndThrow();
        }
        this.A02 = threadKey;
        this.A00 = null;
    }

    @NeverInline
    private void A00() {
        if (this.A01) {
            return;
        }
        C146906tL c146906tL = this.A03;
        C24750yX.A0G(c146906tL, 1);
        c146906tL.A00 = AbstractC272018e.A05(69240);
        this.A01 = true;
    }

    @NeverInline
    public static boolean A01(AnonymousClass088 anonymousClass088, C62112rg c62112rg, ThreadKey threadKey) {
        c62112rg.A0H("minor_entry_point");
        c62112rg.A5q(anonymousClass088, "thread_type");
        return threadKey.A15();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(GalleryDidSelectLoggingEvent.class, GalleryOpenedEvent.class, GallerySendClickLoggingEvent.class, GalleryDidSendLoggingEvent.class, GalleryHdUnselectLoggingEvent.class, GalleryDeselectLoggingEvent.class, GalleryExpandedLoggingEvent.class, ShowAlbumsEvent.class, GalleryEditClickLoggingEvent.class, GalleryAddToAlbumLoggingEvent.class, GalleryViewOnceUnselectLoggingEvent.class, GalleryHdSelectLoggingEvent.class, GalleryLoadingLoggingEvent.class, GalleryCloseLoggingEvent.class, GalleryCollapsedLoggingEvent.class, GalleryHdNuxDismissedEvent.class, GallerySelectLoggingEvent.class, GalleryViewOnceSelectLoggingEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "GalleryLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        UserFlowLogger userFlowLoggerA00;
        long j;
        String str;
        PointEditor pointEditorAddPointData;
        boolean z;
        int i;
        UserFlowLogger userFlowLoggerA002;
        long j2;
        String str2;
        int i2;
        UserFlowLogger userFlowLoggerA003;
        long j3;
        String str3;
        PointEditor pointEditorAddPointData2;
        String str4;
        String str5;
        C62112rg c62112rgA0A;
        C48623NCv c48623NCv;
        int i3;
        int i4;
        String str6;
        String str7;
        if (composerEvent instanceof GalleryOpenedEvent) {
            A00();
            GalleryOpenedEvent galleryOpenedEvent = (GalleryOpenedEvent) composerEvent;
            ThreadKey threadKey = this.A02;
            C7ZY c7zy = (C7ZY) this.A03.A00;
            C24750yX.A0G(galleryOpenedEvent, 0);
            C18P.A1I(threadKey, c7zy);
            String strA0e = C18O.A0e();
            AbstractC146746t4.A00 = strA0e;
            if (strA0e != null) {
                C48623NCv c48623NCv2 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                boolean z2 = galleryOpenedEvent.A01;
                c48623NCv2.A00 = C48623NCv.A00(c48623NCv2).generateNewFlowId(1062147522);
                C48623NCv.A00(c48623NCv2).flowStart(c48623NCv2.A00, "MessengerMediaPickerFunnelLogger", false);
                C48623NCv.A00(c48623NCv2).flowAnnotate(c48623NCv2.A00, "thread_key", threadKey.toString());
                C48623NCv.A00(c48623NCv2).flowAnnotate(c48623NCv2.A00, "creation_session_id", strA0e);
                C48623NCv.A00(c48623NCv2).flowAnnotate(c48623NCv2.A00, "is_detached_bottom_sheet_media_picker", z2);
                c7zy.A01(ComposerInitParamsSpec$ComposerLaunchSource.A05, threadKey, strA0e, false);
                return;
            }
            return;
        }
        if (composerEvent instanceof GalleryCloseLoggingEvent) {
            A00();
            C48623NCv c48623NCv3 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
            C48623NCv.A00(c48623NCv3).flowEndSuccess(c48623NCv3.A00, "media_picker_close");
            c48623NCv3.A00 = 0L;
            return;
        }
        if (composerEvent instanceof GallerySelectLoggingEvent) {
            A00();
            GallerySelectLoggingEvent gallerySelectLoggingEvent = (GallerySelectLoggingEvent) composerEvent;
            C24750yX.A0G(gallerySelectLoggingEvent, 0);
            c48623NCv = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
            i3 = gallerySelectLoggingEvent.A00;
            i4 = gallerySelectLoggingEvent.A01;
            str6 = gallerySelectLoggingEvent.A02.A09;
            C24750yX.A0C(str6);
            str7 = "media_select";
        } else {
            if (!(composerEvent instanceof GalleryDeselectLoggingEvent)) {
                if (composerEvent instanceof GalleryEditClickLoggingEvent) {
                    A00();
                    GalleryEditClickLoggingEvent galleryEditClickLoggingEvent = (GalleryEditClickLoggingEvent) composerEvent;
                    ThreadKey threadKey2 = this.A02;
                    C7ZY c7zy2 = (C7ZY) this.A03.A00;
                    C24750yX.A0G(galleryEditClickLoggingEvent, 0);
                    C18P.A1I(threadKey2, c7zy2);
                    C48623NCv c48623NCv4 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                    String str8 = galleryEditClickLoggingEvent.A00.A09;
                    C24750yX.A0C(str8);
                    C48623NCv.A00(c48623NCv4).markPointWithEditor(c48623NCv4.A00, "edit_click").addPointData("media_type", C24750yX.A0W("image/", 1, str8) ? "photo" : C24750yX.A0W("video/", 1, str8) ? "video" : "other").pointEditingCompleted();
                    String str9 = AbstractC146746t4.A00;
                    if (str9 != null) {
                        c7zy2.A00(ComposerInitParamsSpec$ComposerLaunchSource.A05, threadKey2, str9, false);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof GalleryAddToAlbumLoggingEvent) {
                    A00();
                    ThreadKey threadKey3 = this.A02;
                    C7ZY c7zy3 = (C7ZY) this.A03.A00;
                    C18P.A1I(threadKey3, c7zy3);
                    String str10 = AbstractC146746t4.A00;
                    if (str10 == null) {
                        return;
                    }
                    ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = ComposerInitParamsSpec$ComposerLaunchSource.A05;
                    if (!c7zy3.A01) {
                        return;
                    }
                    c62112rgA0A = C18O.A0A(C273418w.A03(c7zy3.A00), C18M.A00(1852));
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey3);
                    c62112rgA0A.A7f("creation_session_id", str10);
                    C62112rg.A07(c62112rgA0A, "major_entry_point", C7U8.A00(composerInitParamsSpec$ComposerLaunchSource));
                    c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(A01(enumC77263iLA00, c62112rgA0A, threadKey3)));
                } else {
                    if (composerEvent instanceof GalleryDidSelectLoggingEvent) {
                        A00();
                        GalleryDidSelectLoggingEvent galleryDidSelectLoggingEvent = (GalleryDidSelectLoggingEvent) composerEvent;
                        ThreadKey threadKey4 = this.A02;
                        C7ZY c7zy4 = (C7ZY) this.A03.A00;
                        AbstractC93764aE.A13(galleryDidSelectLoggingEvent, threadKey4, c7zy4);
                        String str11 = AbstractC146746t4.A00;
                        if (str11 == null) {
                            return;
                        }
                        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource2 = ComposerInitParamsSpec$ComposerLaunchSource.A05;
                        str5 = galleryDidSelectLoggingEvent.A00;
                        C24750yX.A0G(str5, 3);
                        if (!c7zy4.A01) {
                            return;
                        }
                        c62112rgA0A = C18O.A0A(C273418w.A03(c7zy4.A00), C18M.A00(1855));
                        if (!c62112rgA0A.isSampled()) {
                            return;
                        }
                        String strA0g = C18O.A0g(threadKey4);
                        EnumC77263iL enumC77263iLA002 = AbstractC77253iK.A00(threadKey4);
                        c62112rgA0A.A7f("creation_session_id", str11);
                        C62112rg.A07(c62112rgA0A, "major_entry_point", C7U8.A00(composerInitParamsSpec$ComposerLaunchSource2));
                        c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(A01(enumC77263iLA002, c62112rgA0A, threadKey4)));
                        c62112rgA0A.A7f("thread_id", strA0g);
                    } else {
                        if (!(composerEvent instanceof GalleryDidSendLoggingEvent)) {
                            if (!(composerEvent instanceof GallerySendClickLoggingEvent)) {
                                if (composerEvent instanceof GalleryViewOnceSelectLoggingEvent) {
                                    A00();
                                    GalleryViewOnceSelectLoggingEvent galleryViewOnceSelectLoggingEvent = (GalleryViewOnceSelectLoggingEvent) composerEvent;
                                    C24750yX.A0G(galleryViewOnceSelectLoggingEvent, 0);
                                    C48623NCv c48623NCv5 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                    i2 = galleryViewOnceSelectLoggingEvent.A00;
                                    userFlowLoggerA003 = C48623NCv.A00(c48623NCv5);
                                    j3 = c48623NCv5.A00;
                                    str3 = "view_once_click";
                                } else {
                                    if (composerEvent instanceof GalleryViewOnceUnselectLoggingEvent) {
                                        A00();
                                        GalleryViewOnceUnselectLoggingEvent galleryViewOnceUnselectLoggingEvent = (GalleryViewOnceUnselectLoggingEvent) composerEvent;
                                        z = false;
                                        C24750yX.A0G(galleryViewOnceUnselectLoggingEvent, 0);
                                        C48623NCv c48623NCv6 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                        i = galleryViewOnceUnselectLoggingEvent.A00;
                                        userFlowLoggerA002 = C48623NCv.A00(c48623NCv6);
                                        j2 = c48623NCv6.A00;
                                        str2 = "view_once_click";
                                    } else if (composerEvent instanceof GalleryHdSelectLoggingEvent) {
                                        A00();
                                        GalleryHdSelectLoggingEvent galleryHdSelectLoggingEvent = (GalleryHdSelectLoggingEvent) composerEvent;
                                        C24750yX.A0G(galleryHdSelectLoggingEvent, 0);
                                        C48623NCv c48623NCv7 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                        i2 = galleryHdSelectLoggingEvent.A00;
                                        userFlowLoggerA003 = C48623NCv.A00(c48623NCv7);
                                        j3 = c48623NCv7.A00;
                                        str3 = "hd_click";
                                    } else {
                                        if (!(composerEvent instanceof GalleryHdUnselectLoggingEvent)) {
                                            if (composerEvent instanceof GalleryExpandedLoggingEvent) {
                                                A00();
                                                C48623NCv c48623NCv8 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                                userFlowLoggerA00 = C48623NCv.A00(c48623NCv8);
                                                j = c48623NCv8.A00;
                                                str = "media_picker_expanded";
                                            } else if (composerEvent instanceof GalleryCollapsedLoggingEvent) {
                                                A00();
                                                C48623NCv c48623NCv9 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                                userFlowLoggerA00 = C48623NCv.A00(c48623NCv9);
                                                j = c48623NCv9.A00;
                                                str = "media_picker_collapsed";
                                            } else if (composerEvent instanceof GalleryLoadingLoggingEvent) {
                                                A00();
                                                GalleryLoadingLoggingEvent galleryLoadingLoggingEvent = (GalleryLoadingLoggingEvent) composerEvent;
                                                C24750yX.A0G(galleryLoadingLoggingEvent, 0);
                                                int iIntValue = galleryLoadingLoggingEvent.A01.intValue();
                                                if (iIntValue == 0) {
                                                    C48623NCv c48623NCv10 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                                    if (c48623NCv10.A00 == 0) {
                                                        return;
                                                    }
                                                    userFlowLoggerA00 = C48623NCv.A00(c48623NCv10);
                                                    j = c48623NCv10.A00;
                                                    str = "media_picker_loading_started";
                                                } else {
                                                    if (iIntValue == 1) {
                                                        C48623NCv c48623NCv11 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                                        int i5 = galleryLoadingLoggingEvent.A00;
                                                        if (c48623NCv11.A00 != 0) {
                                                            pointEditorAddPointData = C48623NCv.A00(c48623NCv11).markPointWithEditor(c48623NCv11.A00, "media_picker_loading_success").addPointData("num_items_loaded", i5);
                                                            pointEditorAddPointData.pointEditingCompleted();
                                                        }
                                                        return;
                                                    }
                                                    if (iIntValue != 2) {
                                                        throw new C0zg();
                                                    }
                                                    C48623NCv c48623NCv12 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                                    if (c48623NCv12.A00 == 0) {
                                                        return;
                                                    }
                                                    userFlowLoggerA00 = C48623NCv.A00(c48623NCv12);
                                                    j = c48623NCv12.A00;
                                                    str = "media_picker_loading_failure";
                                                }
                                            } else {
                                                if (!(composerEvent instanceof ShowAlbumsEvent)) {
                                                    return;
                                                }
                                                A00();
                                                C48623NCv c48623NCv13 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                                if (c48623NCv13.A00 == 0) {
                                                    return;
                                                }
                                                userFlowLoggerA00 = C48623NCv.A00(c48623NCv13);
                                                j = c48623NCv13.A00;
                                                str = "show_albums";
                                            }
                                            userFlowLoggerA00.flowMarkPoint(j, str);
                                            return;
                                        }
                                        A00();
                                        GalleryHdUnselectLoggingEvent galleryHdUnselectLoggingEvent = (GalleryHdUnselectLoggingEvent) composerEvent;
                                        z = false;
                                        C24750yX.A0G(galleryHdUnselectLoggingEvent, 0);
                                        C48623NCv c48623NCv14 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                                        i = galleryHdUnselectLoggingEvent.A00;
                                        userFlowLoggerA002 = C48623NCv.A00(c48623NCv14);
                                        j2 = c48623NCv14.A00;
                                        str2 = "hd_click";
                                    }
                                    pointEditorAddPointData2 = userFlowLoggerA002.markPointWithEditor(j2, str2).addPointData("num_selected", i);
                                    str4 = "is_enabled";
                                }
                                pointEditorAddPointData = userFlowLoggerA003.markPointWithEditor(j3, str3).addPointData("num_selected", i2).addPointData("is_enabled", true);
                                pointEditorAddPointData.pointEditingCompleted();
                            }
                            A00();
                            GallerySendClickLoggingEvent gallerySendClickLoggingEvent = (GallerySendClickLoggingEvent) composerEvent;
                            C24750yX.A0G(gallerySendClickLoggingEvent, 0);
                            C48623NCv c48623NCv15 = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
                            int i6 = gallerySendClickLoggingEvent.A00;
                            z = gallerySendClickLoggingEvent.A01;
                            pointEditorAddPointData2 = C48623NCv.A00(c48623NCv15).markPointWithEditor(c48623NCv15.A00, "send_click").addPointData("num_selected", i6);
                            str4 = "is_text_message_included";
                            pointEditorAddPointData = pointEditorAddPointData2.addPointData(str4, z);
                            pointEditorAddPointData.pointEditingCompleted();
                        }
                        A00();
                        GalleryDidSendLoggingEvent galleryDidSendLoggingEvent = (GalleryDidSendLoggingEvent) composerEvent;
                        ThreadKey threadKey5 = this.A02;
                        C7ZY c7zy5 = (C7ZY) this.A03.A00;
                        AbstractC93764aE.A13(galleryDidSendLoggingEvent, threadKey5, c7zy5);
                        String str12 = AbstractC146746t4.A00;
                        if (str12 == null) {
                            return;
                        }
                        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource3 = ComposerInitParamsSpec$ComposerLaunchSource.A05;
                        boolean z3 = galleryDidSendLoggingEvent.A01;
                        str5 = galleryDidSendLoggingEvent.A00;
                        C24750yX.A0G(str5, 4);
                        if (!c7zy5.A01) {
                            return;
                        }
                        c62112rgA0A = C18O.A0A(C273418w.A03(c7zy5.A00), C18M.A00(1856));
                        if (!c62112rgA0A.isSampled()) {
                            return;
                        }
                        EnumC77263iL enumC77263iLA003 = AbstractC77253iK.A00(threadKey5);
                        c62112rgA0A.A7f("creation_session_id", str12);
                        C62112rg.A07(c62112rgA0A, "major_entry_point", C7U8.A00(composerInitParamsSpec$ComposerLaunchSource3));
                        c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(A01(enumC77263iLA003, c62112rgA0A, threadKey5)));
                        c62112rgA0A.A5N("is_hd", Boolean.valueOf(z3));
                    }
                    c62112rgA0A.A7f("visual_type", str5);
                }
                c62112rgA0A.Beo();
                return;
            }
            A00();
            GalleryDeselectLoggingEvent galleryDeselectLoggingEvent = (GalleryDeselectLoggingEvent) composerEvent;
            C24750yX.A0G(galleryDeselectLoggingEvent, 0);
            c48623NCv = (C48623NCv) C273418w.A0D(AbstractC146746t4.A01);
            i3 = galleryDeselectLoggingEvent.A00;
            i4 = galleryDeselectLoggingEvent.A01;
            str6 = galleryDeselectLoggingEvent.A02.A09;
            C24750yX.A0C(str6);
            str7 = "media_deselect";
        }
        pointEditorAddPointData = C48623NCv.A00(c48623NCv).markPointWithEditor(c48623NCv.A00, str7).addPointData(AbstractC44809L6o.A00(58), i3).addPointData("num_selected", i4).addPointData("media_type", C24750yX.A0W("image/", 1, str6) ? "photo" : C24750yX.A0W("video/", 1, str6) ? "video" : "other");
        pointEditorAddPointData.pointEditingCompleted();
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}
