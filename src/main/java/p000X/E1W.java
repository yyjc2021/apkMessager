package p000X;

import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E1W extends C0RQ implements Function1 {
    public static final E1W A00 = new E1W();

    public E1W() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MediaItem mediaItem = (MediaItem) obj;
        C24750yX.A0G(mediaItem, 0);
        String str = mediaItem.A0D;
        C24750yX.A0C(str);
        return str;
    }
}
