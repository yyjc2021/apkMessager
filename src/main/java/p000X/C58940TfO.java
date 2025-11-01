package p000X;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.CombinedClickableElement;
import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.jvm.functions.Function0;

/* renamed from: X.TfO */
/* loaded from: classes11.dex */
public final class C58940TfO implements InterfaceC60198UDd {
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ Function0 A01;
    public final /* synthetic */ Function0 A02;

    public C58940TfO(Drawable drawable, Function0 function0, Function0 function02) {
        this.A02 = function0;
        this.A01 = function02;
        this.A00 = drawable;
    }

    @Override // p000X.InterfaceC60198UDd
    public final void A3S(InterfaceC10960Sg interfaceC10960Sg) {
        interfaceC10960Sg.DCf(-1969666150);
        AbstractC57353Slt.A00(interfaceC10960Sg, null, TNZ.A00(new CombinedClickableElement(null, null, null, this.A01, this.A02, true, true), 12.0f), null, TK9.A00(this.A00, interfaceC10960Sg), null, null, 0.0f, 48, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        AbstractC56225RyY.A1H(interfaceC10960Sg);
    }
}
