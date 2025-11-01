package p000X;

import android.os.Bundle;
import com.facebook.messaging.media.mediapicker.standalone.composer.fragment.StandaloneMediaPickerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.gallery.event.GalleryOpenedEvent;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.CgD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26588CgD {
    public static final void A00(C0X0 c0x0, C149736yC c149736yC, ThreadKey threadKey, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, DYf dYf) {
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0J(1, c149736yC, threadKey, c0x0, capabilities);
        C24750yX.A0G(dYf, 6);
        InterfaceC163047jo interfaceC163047jo = dYf.A00;
        ImmutableList immutableList = dYf.A01;
        ImmutableList immutableList2 = dYf.A02;
        interfaceC1518978u.Cvj(new DYf(interfaceC163047jo, immutableList, immutableList2, dYf.A03, dYf.A04, new HashSet(dYf.A05)));
        StandaloneMediaPickerFragment standaloneMediaPickerFragment = new StandaloneMediaPickerFragment();
        Bundle bundleA0G = C18N.A0G();
        AbstractC22364AkP.A0o(bundleA0G, threadKey);
        AbstractC22363AkO.A0x(bundleA0G, capabilities, "capabilities");
        bundleA0G.putStringArrayList("standalone_media_picker_layout_missing_permissions", AnonymousClass001.A0v(immutableList2));
        bundleA0G.putStringArrayList("standalone_media_picker_layout_granted_permissions", AnonymousClass001.A0v(immutableList));
        standaloneMediaPickerFragment.setArguments(bundleA0G);
        standaloneMediaPickerFragment.A0t(c0x0, standaloneMediaPickerFragment.mTag);
        GalleryOpenedEvent galleryOpenedEvent = new GalleryOpenedEvent();
        galleryOpenedEvent.A01 = true;
        galleryOpenedEvent.A00 = AbstractC93724aA.A00(703);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, galleryOpenedEvent);
    }
}
