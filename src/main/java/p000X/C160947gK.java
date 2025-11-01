package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160947gK extends C0RQ implements Function1 {
    public static final C160947gK A00 = new C160947gK();

    public C160947gK() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        Photo photoA08 = ((C5WZ) obj).A08();
        if (photoA08 == null || (str = photoA08.A0G) == null) {
            str = "";
        }
        return AbstractC10760Rg.A0Z("photoUri=", str);
    }
}
