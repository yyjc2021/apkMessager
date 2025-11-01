package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AnG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22536AnG extends C0RQ implements Function0 {
    public static final C22536AnG A00 = new C22536AnG();

    public C22536AnG() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C22535AnF c22535AnF = new C22535AnF();
        c22535AnF.A00(Uri.EMPTY);
        c22535AnF.A01(C0RG.A01);
        return new GalleryMediaItem(c22535AnF);
    }
}
