package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;

/* loaded from: classes7.dex */
public final class GPI {
    public static final ImmutableSet A00 = new SingletonImmutableSet(C5VO.A0I);

    /* JADX WARN: Removed duplicated region for block: B:48:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(MediaResource mediaResource) {
        boolean z;
        EnumC113705Vb enumC113705Vb;
        ImmutableSet immutableSet = A00;
        C5VO c5vo = mediaResource.A0R;
        if (!immutableSet.contains(c5vo) || (enumC113705Vb = mediaResource.A0Y.A00) == EnumC113705Vb.A02 || enumC113705Vb == EnumC113705Vb.A03 || mediaResource.A14 || mediaResource.A0J != null || mediaResource.A0D != null || mediaResource.A19) {
            z = true;
        } else {
            z = false;
            if (C5VN.A06(mediaResource)) {
            }
        }
        return !z && c5vo == C5VO.A0I && mediaResource.A08 > 0;
    }
}
