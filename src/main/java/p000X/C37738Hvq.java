package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* renamed from: X.Hvq */
/* loaded from: classes8.dex */
public final class C37738Hvq extends OGP {
    public static final String __redex_internal_original_name = "StaticMapView$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ AbstractC37308Hn4 A02;
    public final /* synthetic */ String A03;

    public C37738Hvq(Uri uri, View view, AbstractC37308Hn4 abstractC37308Hn4, String str) {
        this.A02 = abstractC37308Hn4;
        this.A01 = view;
        this.A03 = str;
        this.A00 = uri;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(2:67|46)|69|53|(1:79)(2:57|58)) */
    @Override // p000X.OGP, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IOException {
        InputStream inputStreamOpenStream;
        Drawable drawableCreateFromStream = null;
        try {
            inputStreamOpenStream = new URL(this.A00.toString()).openStream();
        } catch (IOException e) {
            e = e;
            inputStreamOpenStream = null;
        } catch (Throwable th) {
            throw th;
        }
        if (inputStreamOpenStream != null) {
            try {
                try {
                    drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenStream, "mapImage");
                } finally {
                }
            } catch (IOException e2) {
                e = e2;
                C53996QlE.A0P.A04(e);
                if (inputStreamOpenStream == null) {
                    return;
                }
                inputStreamOpenStream.close();
                if (drawableCreateFromStream == null) {
                } else {
                    return;
                }
            }
            inputStreamOpenStream.close();
            if (drawableCreateFromStream == null && this.A02.A0E == this) {
                NOh.A02.post(new C37737Hvp(drawableCreateFromStream, this, this));
            }
        }
    }
}
