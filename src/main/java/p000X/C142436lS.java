package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6lS */
/* loaded from: classes4.dex */
public final class C142436lS implements InterfaceC163027jm {
    public final MontageComposerFragmentParams A00;
    public final Function0 A01;

    public C142436lS(MontageComposerFragmentParams montageComposerFragmentParams, Function0 function0) {
        this.A00 = montageComposerFragmentParams;
        this.A01 = function0;
    }

    public Bundle A00(MediaResource mediaResource) {
        Bundle bundleA0G = C18N.A0G();
        MontageComposerFragmentParams.Builder builderA00 = this.A00.A00();
        builderA00.A0G = mediaResource;
        builderA00.A0X = false;
        builderA00.A0O = (String) this.A01.invoke();
        bundleA0G.putParcelable("fragment_params", builderA00.A00());
        return bundleA0G;
    }

    @Override // p000X.InterfaceC163027jm
    public Bundle AJf(GalleryMediaItem galleryMediaItem, String str, boolean z, boolean z2) {
        Bundle bundleA0G;
        C24750yX.A0G(galleryMediaItem, 0);
        String str2 = galleryMediaItem.A09;
        if (str2 == null) {
            bundleA0G = Bundle.EMPTY;
            if (bundleA0G == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            C5VS c5vsA00 = C5VS.A00();
            c5vsA00.A07 = galleryMediaItem.A05;
            c5vsA00.A00 = galleryMediaItem.A00;
            c5vsA00.A08 = galleryMediaItem.A04;
            c5vsA00.A05 = galleryMediaItem.A03;
            c5vsA00.A0x = str2;
            c5vsA00.A0R = str2.startsWith("image/") ? C5VO.A0G : C5VO.A0I;
            Uri uri = galleryMediaItem.A06;
            C24750yX.A0C(uri);
            c5vsA00.A0G = uri;
            c5vsA00.A0Q = z ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
            c5vsA00.A1F = true;
            c5vsA00.A04 = galleryMediaItem.A02;
            MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
            bundleA0G = C18N.A0G();
            MontageComposerFragmentParams.Builder builderA00 = this.A00.A00();
            builderA00.A0G = mediaResourceA0p;
            builderA00.A0X = z2;
            builderA00.A0O = (String) this.A01.invoke();
            bundleA0G.putParcelable("fragment_params", builderA00.A00());
            if (str != null && str.length() != 0) {
                bundleA0G.putString("TEXT_CONTENT_EXTRA", str);
                return bundleA0G;
            }
        }
        return bundleA0G;
    }
}
