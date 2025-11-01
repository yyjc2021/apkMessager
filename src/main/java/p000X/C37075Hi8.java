package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;

/* renamed from: X.Hi8 */
/* loaded from: classes8.dex */
public final class C37075Hi8 extends Drawable {
    public final Paint A00;
    public final /* synthetic */ FDSDualProfilePhoto A01;
    public final /* synthetic */ InterfaceC881248q A02;

    public C37075Hi8(FDSDualProfilePhoto fDSDualProfilePhoto, InterfaceC881248q interfaceC881248q) {
        this.A02 = interfaceC881248q;
        this.A01 = fDSDualProfilePhoto;
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setColor(JCW.A00(EnumC41571rt.A0v, interfaceC881248q.AgU()));
        paintA0U.setAntiAlias(true);
        this.A00 = paintA0U;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        K6F k6f;
        EnumC40026Iyq enumC40026Iyq;
        C24750yX.A0G(canvas, 0);
        float fA03 = AbstractC36435HSq.A03(AbstractC36436HSr.A0J(this));
        float f = fA03 * 0.66f;
        float f2 = f / 2.0f;
        InterfaceC881248q interfaceC881248q = this.A02;
        FDSDualProfilePhoto fDSDualProfilePhoto = this.A01;
        if (AbstractC22356AkH.A02(interfaceC881248q, fDSDualProfilePhoto.dualProfilePhotoSize.profilePhotoSize) <= 40) {
            k6f = K6F.A00;
            enumC40026Iyq = EnumC40026Iyq.A0Z;
        } else {
            int iA02 = AbstractC22356AkH.A02(interfaceC881248q, fDSDualProfilePhoto.dualProfilePhotoSize.profilePhotoSize);
            k6f = K6F.A00;
            enumC40026Iyq = iA02 <= 72 ? EnumC40026Iyq.A0Y : EnumC40026Iyq.A0X;
        }
        float fIntValue = k6f.AIh(enumC40026Iyq) != null ? r0.intValue() : 0.0f;
        int iOrdinal = fDSDualProfilePhoto.type.ordinal();
        if (iOrdinal == 0) {
            Paint paint = this.A00;
            canvas.drawRoundRect(0.0f, 0.0f, f, f, fIntValue, fIntValue, paint);
            float f3 = fA03 - f2;
            canvas.drawCircle(f3, f3, f2, paint);
            return;
        }
        if (iOrdinal != 1) {
            throw C18N.A16();
        }
        Paint paint2 = this.A00;
        canvas.drawCircle(f2, fA03 - f2, f2, paint2);
        canvas.drawRoundRect(fA03 - f, 0.0f, fA03, f, fIntValue, fIntValue, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.setAlpha((i * 80) / 255);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
    }
}
