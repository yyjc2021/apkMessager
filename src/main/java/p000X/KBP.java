package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KBP implements InterfaceC44437Kwf {
    public final /* synthetic */ Canvas A00;
    public final /* synthetic */ Paint A01;
    public final /* synthetic */ C2D2 A02;
    public final /* synthetic */ C34173GAr A03;
    public final /* synthetic */ Function1 A04;

    public KBP(Canvas canvas, Paint paint, C2D2 c2d2, C34173GAr c34173GAr, Function1 function1) {
        this.A00 = canvas;
        this.A01 = paint;
        this.A03 = c34173GAr;
        this.A02 = c2d2;
        this.A04 = function1;
    }

    @Override // p000X.InterfaceC44437Kwf
    public void CXh(C2D2 c2d2) {
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.postTranslate((545 - AbstractC22353AkE.A0D(c2d2).getWidth()) / 2.0f, (280 - AbstractC22353AkE.A0D(c2d2).getHeight()) / 2.0f);
        this.A00.drawBitmap(AbstractC22353AkE.A0D(c2d2), matrixA0T, this.A01);
        c2d2.close();
        C2D2 c2d22 = this.A02;
        Function1 function1 = this.A04;
        Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d22);
        Bitmap bitmapCopy = bitmapA0C.copy(Bitmap.Config.ARGB_8888, bitmapA0C.isMutable());
        C24750yX.A0F(bitmapCopy);
        function1.invoke(bitmapCopy);
        c2d22.close();
    }

    @Override // p000X.InterfaceC44437Kwf
    public void onFailure(Throwable th) {
        C273418w.A06(this.A03.A03).softReport("EncryptedLocationXmaSenderUtil", "Fail to fetch pin bitmap via image request", th);
        C18960nH.A0H("EncryptedLocationXmaSenderUtil", "Fail to construct location preview ", th);
    }
}
