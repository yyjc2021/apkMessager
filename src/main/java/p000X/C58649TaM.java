package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.TaM */
/* loaded from: classes11.dex */
public final class C58649TaM implements UB7 {
    public Canvas A00 = AbstractC58481TIl.A00;
    public Rect A01;
    public Rect A02;

    @Override // p000X.UB7
    public void AG9(UBQ ubq) {
        Canvas canvas = this.A00;
        if (!(ubq instanceof C58657TaU)) {
            throw AnonymousClass001.A0q("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C58657TaU) ubq).A00, Region.Op.INTERSECT);
    }

    @Override // p000X.UB7
    public void AGA(float f, float f2, float f3, float f4) {
        this.A00.clipRect(f, f2, f3, f4, Region.Op.INTERSECT);
    }

    @Override // p000X.UB7
    public void AOX() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC40567JJi.A00(this.A00, false);
    }

    @Override // p000X.UB7
    public void APX(U9C u9c, float f, float f2, float f3, float f4, float f5, float f6) {
        this.A00.drawArc(f, f2, f3, f4, f5, f6, false, ((C58656TaT) u9c).A01);
    }

    @Override // p000X.UB7
    public void APc(U9C u9c, float f, long j) {
        this.A00.drawCircle(AbstractC36440HSv.A00(j), AbstractC56224RyX.A03(j), f, ((C58656TaT) u9c).A01);
    }

    @Override // p000X.UB7
    public void APk(UBE ube, U9C u9c, long j, long j2) {
        if (this.A02 == null) {
            this.A02 = AbstractC36435HSq.A0Y();
            this.A01 = AbstractC36435HSq.A0Y();
        }
        Canvas canvas = this.A00;
        if (!(ube instanceof C58655TaS)) {
            throw AnonymousClass001.A0q("Unable to obtain android.graphics.Bitmap");
        }
        Bitmap bitmap = ((C58655TaS) ube).A00;
        Rect rect = this.A02;
        C24750yX.A0F(rect);
        int i = (int) (0 >> 32);
        rect.left = i;
        rect.top = 0;
        rect.right = i + ((int) (j >> 32));
        rect.bottom = (int) (j & KeyPairVersion.UINT32MAX);
        Rect rect2 = this.A01;
        C24750yX.A0F(rect2);
        rect2.left = i;
        rect2.top = 0;
        rect2.right = i + ((int) (j2 >> 32));
        rect2.bottom = (int) (j2 & KeyPairVersion.UINT32MAX);
        canvas.drawBitmap(bitmap, rect, rect2, ((C58656TaT) u9c).A01);
    }

    @Override // p000X.UB7
    public void APl(U9C u9c, UBQ ubq) {
        Canvas canvas = this.A00;
        if (!(ubq instanceof C58657TaU)) {
            throw AnonymousClass001.A0q("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C58657TaU) ubq).A00, ((C58656TaT) u9c).A01);
    }

    @Override // p000X.UB7
    public void APn(U9C u9c, float f, float f2, float f3, float f4) {
        this.A00.drawRect(f, f2, f3, f4, ((C58656TaT) u9c).A01);
    }

    @Override // p000X.UB7
    public void APp(U9C u9c, float f, float f2, float f3, float f4, float f5, float f6) {
        this.A00.drawRoundRect(f, f2, f3, f4, f5, f6, ((C58656TaT) u9c).A01);
    }

    @Override // p000X.UB7
    public void AQl() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC40567JJi.A00(this.A00, true);
    }

    @Override // p000X.UB7
    public void CsS() {
        this.A00.restore();
    }

    @Override // p000X.UB7
    public void CtZ() {
        this.A00.save();
    }

    @Override // p000X.UB7
    public void Ctj(TNO tno, U9C u9c) {
        this.A00.saveLayer(tno.A01, tno.A03, tno.A02, tno.A00, ((C58656TaT) u9c).A01, 31);
    }

    @Override // p000X.UB7
    public void Ctn(float f, float f2) {
        this.A00.scale(f, f2);
    }

    @Override // p000X.UB7
    public void DFr(float f, float f2) {
        this.A00.translate(f, f2);
    }
}
