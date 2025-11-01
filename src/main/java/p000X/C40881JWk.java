package p000X;

import android.content.Context;
import com.facebook.messaging.photos.service.MediaMessageItem;

/* renamed from: X.JWk */
/* loaded from: classes8.dex */
public final class C40881JWk {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C37629Hu2 A01;
    public final /* synthetic */ C39238IkA A02;
    public final /* synthetic */ MediaMessageItem A03;

    public C40881JWk(Context context, C37629Hu2 c37629Hu2, C39238IkA c39238IkA, MediaMessageItem mediaMessageItem) {
        this.A02 = c39238IkA;
        this.A01 = c37629Hu2;
        this.A00 = context;
        this.A03 = mediaMessageItem;
    }

    public final void A00(boolean z) {
        C39238IkA c39238IkA = this.A02;
        C1282862g c1282862gA01 = ((AbstractC188088tg) C273418w.A0D(this.A01.A04)).A01(this.A00, this.A03, z);
        c39238IkA.A0c = z;
        c39238IkA.A0U = c1282862gA01;
        if (z || c1282862gA01 != null) {
            c39238IkA.A06(true);
        } else {
            c39238IkA.A05();
        }
        c39238IkA.setVisibility(0);
    }
}
