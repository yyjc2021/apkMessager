package p000X;

import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E1O extends C0RQ implements Function1 {
    public static final E1O A00 = new E1O();

    public E1O() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj;
        C24750yX.A0G(sharedAlbumViewState, 0);
        return Long.valueOf(sharedAlbumViewState.A02);
    }
}
