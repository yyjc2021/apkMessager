package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Comparator;

/* renamed from: X.5VR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VR implements Comparator {
    public static final C5VR A00 = new C5VR();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return Long.signum(((MediaResource) obj2).A06 - ((MediaResource) obj).A06);
    }
}
