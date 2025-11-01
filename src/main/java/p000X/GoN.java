package p000X;

import android.graphics.Bitmap;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.publicchats.notify.BaseMessengerChannelsNotification;
import java.util.List;

/* loaded from: classes7.dex */
public final class GoN implements InterfaceC44449Kwr {
    public final List A00 = AnonymousClass001.A0t();
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1518078k A03;
    public final /* synthetic */ BaseMessengerChannelsNotification A04;
    public final /* synthetic */ C32945Ffi A05;
    public final /* synthetic */ C03G A06;

    public GoN(C1518078k c1518078k, BaseMessengerChannelsNotification baseMessengerChannelsNotification, C32945Ffi c32945Ffi, C03G c03g, int i, long j) {
        this.A06 = c03g;
        this.A05 = c32945Ffi;
        this.A03 = c1518078k;
        this.A04 = baseMessengerChannelsNotification;
        this.A02 = j;
        this.A01 = i;
    }

    public static void A00(GoN goN) {
        Bitmap bitmap = (Bitmap) goN.A06.element;
        if (bitmap != null) {
            C1518078k c1518078k = goN.A03;
            goN.A05.A06.A00.get();
            CallerContext callerContext = C876846i.A0M;
            c1518078k.A0D(bitmap.copy(bitmap.getConfig(), bitmap.isMutable()));
        }
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        A00(this);
        C32945Ffi c32945Ffi = this.A05;
        C1518078k c1518078k = this.A03;
        BaseMessengerChannelsNotification baseMessengerChannelsNotification = this.A04;
        long j = this.A02;
        ECI.A1D(c1518078k, ECH.A0P(c32945Ffi.A07), baseMessengerChannelsNotification, String.valueOf(j), this.A01);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        List list = this.A00;
        list.add(c2d2);
        try {
            if (c2d2.A09() instanceof C2D5) {
                this.A06.element = ECJ.A05(c2d2);
            }
        } finally {
            A00(this);
            C32945Ffi c32945Ffi = this.A05;
            C1518078k c1518078k = this.A03;
            BaseMessengerChannelsNotification baseMessengerChannelsNotification = this.A04;
            long j = this.A02;
            ECI.A1D(c1518078k, ECH.A0P(c32945Ffi.A07), baseMessengerChannelsNotification, String.valueOf(j), this.A01);
            C2D2.A05(list);
        }
    }
}
