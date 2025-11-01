package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryDidSelectLoggingEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DYU implements InterfaceC30137E9x {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C142466lV A02;
    public final /* synthetic */ InterfaceC30111E8x A03;
    public final /* synthetic */ GalleryMediaItem A04;
    public final /* synthetic */ C142506lZ A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public DYU(C41681s6 c41681s6, C142466lV c142466lV, InterfaceC30111E8x interfaceC30111E8x, GalleryMediaItem galleryMediaItem, C142506lZ c142506lZ, int i, boolean z, boolean z2) {
        this.A05 = c142506lZ;
        this.A04 = galleryMediaItem;
        this.A01 = c41681s6;
        this.A00 = i;
        this.A06 = z;
        this.A02 = c142466lV;
        this.A03 = interfaceC30111E8x;
        this.A07 = z2;
    }

    @Override // p000X.InterfaceC30137E9x
    public void C2f() {
        Uri uri;
        LinkedHashMap linkedHashMap;
        C7m4 c7m4;
        ImmutableList immutableList;
        C142506lZ c142506lZ = this.A05;
        GalleryMediaItem galleryMediaItem = this.A04;
        synchronized (c142506lZ) {
            uri = galleryMediaItem.A06;
            C24750yX.A0C(uri);
            linkedHashMap = c142506lZ.A03;
            if (linkedHashMap.remove(uri) == null) {
                linkedHashMap.put(uri, galleryMediaItem);
                C142506lZ.A01(galleryMediaItem, c142506lZ, true);
            } else {
                C142506lZ.A01(galleryMediaItem, c142506lZ, false);
            }
            C142506lZ.A02(c142506lZ);
            c7m4 = c142506lZ.A00;
            immutableList = c142506lZ.A02;
        }
        if (c7m4 != null) {
            c7m4.CY6(immutableList);
        }
        GalleryMediaItem galleryMediaItem2 = (GalleryMediaItem) linkedHashMap.get(uri);
        if (galleryMediaItem2 == null) {
            C22535AnF c22535AnF = new C22535AnF(galleryMediaItem);
            c22535AnF.A0B = false;
            c22535AnF.A01 = -1;
            galleryMediaItem2 = new GalleryMediaItem(c22535AnF);
        }
        C89744Gn c89744GnA06 = C22501Amf.A06(this.A01);
        if (c89744GnA06 != null) {
            int i = this.A00;
            boolean z = this.A06;
            if (galleryMediaItem2.A0B) {
                String str = galleryMediaItem2.A09;
                C24750yX.A0C(str);
                String str2 = "video";
                if (!AbstractC18130li.A0V(str, "video", false)) {
                    str2 = "gif";
                    if (!AbstractC18130li.A0V(str, "gif", false)) {
                        str2 = "photo";
                    }
                }
                GalleryDidSelectLoggingEvent galleryDidSelectLoggingEvent = new GalleryDidSelectLoggingEvent();
                galleryDidSelectLoggingEvent.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C170877yM.A00(c89744GnA06, galleryDidSelectLoggingEvent);
            }
            Collection collectionA03 = c142506lZ.A03();
            SelectionChangedGalleryEvent selectionChangedGalleryEvent = new SelectionChangedGalleryEvent();
            selectionChangedGalleryEvent.A03 = collectionA03;
            selectionChangedGalleryEvent.A02 = galleryMediaItem2;
            selectionChangedGalleryEvent.A00 = i;
            selectionChangedGalleryEvent.A04 = z;
            selectionChangedGalleryEvent.A01 = collectionA03.size();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C170877yM.A00(c89744GnA06, selectionChangedGalleryEvent);
        }
    }

    @Override // p000X.InterfaceC30137E9x
    public void Cfd(GalleryMediaItem galleryMediaItem) {
        C41681s6 c41681s6 = this.A01;
        C142506lZ c142506lZ = this.A05;
        InterfaceC30111E8x interfaceC30111E8x = this.A03;
        boolean z = this.A06;
        boolean z2 = this.A07;
        C89744Gn c89744GnA06 = C22501Amf.A06(c41681s6);
        if (c89744GnA06 != null) {
            C170877yM.A00(c89744GnA06, AbstractC22363AkO.A0b(galleryMediaItem, null, z, z2));
        }
        interfaceC30111E8x.AGj();
        c142506lZ.A04();
    }
}
