package p000X;

import com.facebook.ipc.media.data.MediaData;
import com.google.common.base.Predicate;

/* loaded from: classes10.dex */
public final class RE1 implements Predicate {
    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        MediaData mediaData = (MediaData) obj;
        C24750yX.A0G(mediaData, 0);
        String strA05 = mediaData.A05();
        return strA05 != null && AnonymousClass001.A1V(strA05);
    }
}
