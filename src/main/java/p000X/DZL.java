package p000X;

import android.net.Uri;
import com.facebook.messaging.media.mediapicker.standalone.composer.event.DismissStandaloneMediaPickerEvent;
import com.facebook.messaging.media.mediapicker.standalone.composer.event.SelectMediaItemEvent;
import com.facebook.messaging.media.mediapicker.standalone.composer.event.StandaloneMediaPickerStateChangeEvent;
import com.facebook.messaging.media.mediapicker.standalone.composer.event.UnselectMediaItemEvent;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZL implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final Function0 A02;
    public final Function0 A03;
    public final Function1 A04;

    public DZL(Cr6 cr6) {
        Function0 function0 = cr6.A00;
        Preconditions.checkNotNull(function0);
        this.A02 = function0;
        this.A03 = cr6.A01;
        Function1 function1 = cr6.A02;
        Preconditions.checkNotNull(function1);
        this.A04 = function1;
        this.A00 = null;
    }

    public static void A00(DZL dzl) {
        if (dzl.A01) {
            return;
        }
        dzl.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DismissStandaloneMediaPickerEvent.class, MessageSentEvent.class, UnselectMediaItemEvent.class, SelectionChangedGalleryEvent.class, SelectMediaItemEvent.class, StandaloneMediaPickerStateChangeEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "StandaloneMediaPickerStatePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        Function0 function0;
        LinkedHashMap linkedHashMap;
        StandaloneMediaPickerStateChangeEvent standaloneMediaPickerStateChangeEvent;
        if (!(composerEvent instanceof DismissStandaloneMediaPickerEvent)) {
            if (composerEvent instanceof StandaloneMediaPickerStateChangeEvent) {
                A00(this);
                Function1 function1 = this.A04;
                StandaloneMediaPickerStateChangeEvent standaloneMediaPickerStateChangeEvent2 = (StandaloneMediaPickerStateChangeEvent) composerEvent;
                C24750yX.A0I(function1, standaloneMediaPickerStateChangeEvent2);
                AbstractC165617oR.A1Z(function1, standaloneMediaPickerStateChangeEvent2.A00);
                return;
            }
            if (composerEvent instanceof SelectionChangedGalleryEvent) {
                A00(this);
                SelectionChangedGalleryEvent selectionChangedGalleryEvent = (SelectionChangedGalleryEvent) composerEvent;
                BWI bwi = (BWI) InterfaceC1518978u.A00(interfaceC1518978u, BWI.class);
                boolean zA1a = AbstractC22361AkM.A1a(c137236bs, selectionChangedGalleryEvent, bwi);
                GalleryMediaItem galleryMediaItem = selectionChangedGalleryEvent.A02;
                Uri uri = galleryMediaItem.A06;
                C24750yX.A0C(uri);
                if (galleryMediaItem.A0B) {
                    MediaResource mediaResourceA00 = C7VJ.A00(galleryMediaItem, selectionChangedGalleryEvent.A04);
                    SelectMediaItemEvent selectMediaItemEvent = new SelectMediaItemEvent();
                    selectMediaItemEvent.A00 = mediaResourceA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC167517se.A02(c137236bs, selectMediaItemEvent);
                    standaloneMediaPickerStateChangeEvent = new StandaloneMediaPickerStateChangeEvent();
                    standaloneMediaPickerStateChangeEvent.A00 = zA1a;
                } else {
                    UnselectMediaItemEvent unselectMediaItemEvent = new UnselectMediaItemEvent();
                    unselectMediaItemEvent.A00 = uri;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC167517se.A02(c137236bs, unselectMediaItemEvent);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(bwi.A00);
                    linkedHashMap2.remove(uri);
                    boolean z = !new BWI(linkedHashMap2).A00.isEmpty();
                    standaloneMediaPickerStateChangeEvent = new StandaloneMediaPickerStateChangeEvent();
                    standaloneMediaPickerStateChangeEvent.A00 = z;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, standaloneMediaPickerStateChangeEvent);
                return;
            }
            if (composerEvent instanceof UnselectMediaItemEvent) {
                A00(this);
                UnselectMediaItemEvent unselectMediaItemEvent2 = (UnselectMediaItemEvent) composerEvent;
                BWI bwi2 = (BWI) InterfaceC1518978u.A00(interfaceC1518978u, BWI.class);
                C24750yX.A0I(unselectMediaItemEvent2, bwi2);
                Uri uri2 = unselectMediaItemEvent2.A00;
                C24750yX.A0G(uri2, 0);
                linkedHashMap = new LinkedHashMap(bwi2.A00);
                linkedHashMap.remove(uri2);
            } else if (composerEvent instanceof SelectMediaItemEvent) {
                A00(this);
                SelectMediaItemEvent selectMediaItemEvent2 = (SelectMediaItemEvent) composerEvent;
                BWI bwi3 = (BWI) InterfaceC1518978u.A00(interfaceC1518978u, BWI.class);
                C24750yX.A0I(selectMediaItemEvent2, bwi3);
                MediaResource mediaResource = selectMediaItemEvent2.A00;
                Uri uri3 = mediaResource.A0G;
                C24750yX.A0G(uri3, 0);
                linkedHashMap = new LinkedHashMap(bwi3.A00);
                linkedHashMap.put(uri3, mediaResource);
            } else {
                if (!(composerEvent instanceof MessageSentEvent)) {
                    return;
                }
                A00(this);
                function0 = this.A03;
                if (function0 == null) {
                    return;
                }
            }
            interfaceC1518978u.Cvj(new BWI(linkedHashMap));
            return;
        }
        A00(this);
        function0 = this.A02;
        C24750yX.A0G(function0, 0);
        function0.invoke();
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
