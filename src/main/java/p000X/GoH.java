package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class GoH implements InterfaceC44449Kwr {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34442GSc A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ InterfaceC90164Io A04;
    public final /* synthetic */ SettableFuture A05;

    public GoH(Context context, FbUserSession fbUserSession, C34442GSc c34442GSc, ThreadSummary threadSummary, InterfaceC90164Io interfaceC90164Io, SettableFuture settableFuture) {
        this.A05 = settableFuture;
        this.A02 = c34442GSc;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = threadSummary;
        this.A04 = interfaceC90164Io;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        SettableFuture settableFuture = this.A05;
        C34442GSc c34442GSc = this.A02;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C24750yX.A0F(context);
        ECG.A1S(settableFuture, C34442GSc.A04(context, null, fbUserSession, c34442GSc, this.A03));
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        ThreadSummary threadSummary = this.A03;
        InterfaceC90164Io interfaceC90164Io = this.A04;
        try {
            Bitmap bitmapCreateBitmap = null;
            if (c2d2.A09() instanceof C2D5) {
                C4LQ c4lq = (C4LQ) c2d2.A09();
                C24750yX.A0K(c4lq, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap");
                C2D5 c2d5 = (C2D5) c4lq;
                bitmapCreateBitmap = c2d5.A04;
                if (c2d5.getWidth() != c2d5.getHeight()) {
                    ThreadKey threadKey = threadSummary.A0i;
                    boolean zA0X = ThreadKey.A0X(threadKey);
                    boolean zA0o = ThreadKey.A0o(threadKey);
                    if (zA0X || zA0o) {
                        if (C18N.A1X(interfaceC90164Io, 36322667271507219L)) {
                            int iMin = Math.min(c2d5.getWidth(), c2d5.getHeight());
                            int iMax = Math.max((c2d5.getWidth() / 2) - (c2d5.getHeight() / 2), 0);
                            int iMax2 = Math.max((c2d5.getHeight() / 2) - (c2d5.getWidth() / 2), 0);
                            Bitmap bitmap = c2d5.A04;
                            AbstractC11090Sv.A00(bitmap);
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iMax, iMax2, iMin, iMin);
                        }
                    } else if (C18N.A1X(interfaceC90164Io, 36322667271572756L)) {
                        int iMin2 = Math.min(c2d5.getWidth(), c2d5.getHeight());
                        int iMax3 = Math.max((c2d5.getWidth() / 2) - (c2d5.getHeight() / 2), 0);
                        int iMax22 = Math.max((c2d5.getHeight() / 2) - (c2d5.getWidth() / 2), 0);
                        Bitmap bitmap2 = c2d5.A04;
                        AbstractC11090Sv.A00(bitmap2);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, iMax3, iMax22, iMin2, iMin2);
                    }
                }
            }
            c2d2.close();
            SettableFuture settableFuture = this.A05;
            C34442GSc c34442GSc = this.A02;
            FbUserSession fbUserSession = this.A01;
            Context context = this.A00;
            C24750yX.A0F(context);
            ECG.A1S(settableFuture, C34442GSc.A04(context, bitmapCreateBitmap, fbUserSession, c34442GSc, threadSummary));
        } finally {
        }
    }
}
