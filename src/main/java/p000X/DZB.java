package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.GalleryOpenedEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZB implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final LifecycleOwner A02;
    public final OnDeviceMemoriesController A03;

    public DZB(C27198CqT c27198CqT) {
        LifecycleOwner lifecycleOwner = c27198CqT.A00;
        Preconditions.checkNotNull(lifecycleOwner);
        this.A02 = lifecycleOwner;
        OnDeviceMemoriesController onDeviceMemoriesController = c27198CqT.A01;
        Preconditions.checkNotNull(onDeviceMemoriesController);
        this.A03 = onDeviceMemoriesController;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{GalleryOpenedEvent.class, SelectionChangedGalleryEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "OnDeviceMemoriesPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof GalleryOpenedEvent) {
            OnDeviceMemoriesController onDeviceMemoriesController = this.A03;
            AbstractC93764aE.A13(c137236bs, onDeviceMemoriesController, this.A02);
            onDeviceMemoriesController.A05(c137236bs.A00);
            return;
        }
        if (composerEvent instanceof SelectionChangedGalleryEvent) {
            OnDeviceMemoriesController onDeviceMemoriesController2 = this.A03;
            LifecycleOwner lifecycleOwner = this.A02;
            SelectionChangedGalleryEvent selectionChangedGalleryEvent = (SelectionChangedGalleryEvent) composerEvent;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0W(onDeviceMemoriesController2, lifecycleOwner, selectionChangedGalleryEvent);
            GalleryMediaItem galleryMediaItem = selectionChangedGalleryEvent.A02;
            if (galleryMediaItem.A0B) {
                String str = galleryMediaItem.A09;
                C24750yX.A0C(str);
                if (AbstractC18130li.A0V(str, "image", false)) {
                    long j = galleryMediaItem.A05;
                    if (1 > j || j >= 15728641) {
                        return;
                    }
                    MediaResource mediaResourceA00 = C7VJ.A00(galleryMediaItem, selectionChangedGalleryEvent.A04);
                    Context context = c137236bs.A00;
                    if (OnDeviceMemoriesController.A04(onDeviceMemoriesController2.A00, onDeviceMemoriesController2)) {
                        return;
                    }
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22378Ake(context, mediaResourceA00, onDeviceMemoriesController2, (InterfaceC09350Kg) null, 21), (C4D0) onDeviceMemoriesController2.A09.getValue(), 2);
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A01) {
            return;
        }
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class);
        OnDeviceMemoriesController onDeviceMemoriesController = this.A03;
        LifecycleOwner lifecycleOwner = this.A02;
        C18Q.A0J(0, c137236bs, anonymousClass705, onDeviceMemoriesController, lifecycleOwner);
        C1510771f c1510771fA0d = anonymousClass705.A00;
        if (c1510771fA0d == null) {
            c1510771fA0d = AbstractC22363AkO.A0d(interfaceC1518978u, anonymousClass705);
        }
        Context context = c137236bs.A00;
        DEX dex = new DEX();
        dex.A02 = onDeviceMemoriesController;
        dex.A00 = context;
        dex.A01 = lifecycleOwner;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1510771fA0d.A00(dex);
        this.A01 = true;
    }
}
