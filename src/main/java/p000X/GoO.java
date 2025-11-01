package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GoO implements InterfaceC44450Kws {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ GRf A01;
    public final /* synthetic */ SettableFuture A02;

    public GoO(Context context, GRf gRf, SettableFuture settableFuture) {
        this.A02 = settableFuture;
        this.A01 = gRf;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC44450Kws
    public void Bru() {
        this.A02.setException(AnonymousClass001.A0T("onBitmapFetchFailed"));
    }

    @Override // p000X.InterfaceC44450Kws
    public void Bw3(List list) {
        C2D5 c2d5;
        Bitmap bitmap;
        GRf gRf = this.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object objA09 = ((C2D2) it.next()).A09();
            Bitmap bitmapA04 = null;
            if ((objA09 instanceof C2D5) && (c2d5 = (C2D5) objA09) != null && (bitmap = c2d5.A04) != null) {
                bitmapA04 = gRf.A04(bitmap);
            }
            arrayListA1R.add(bitmapA04);
        }
        C2D2.A05(list);
        this.A02.set(arrayListA1R);
    }
}
