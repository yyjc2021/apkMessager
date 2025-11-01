package p000X;

import android.graphics.Bitmap;
import com.facebook.msys.mca.MailboxCallback;
import java.io.ByteArrayOutputStream;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.ErB */
/* loaded from: classes7.dex */
public final class C31710ErB extends AbstractC37843Hyi {

    /* renamed from: $t */
    public final int f1726$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C31710ErB(int i, Object obj, Object obj2, Object obj3) {
        this.f1726$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    public static void A00(Bitmap.CompressFormat compressFormat, Bitmap bitmap, MailboxCallback mailboxCallback, C37781kC c37781kC, Executor executor) {
        C24750yX.A0G(executor, 4);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0C(byteArray);
        C1070751e c1070751eA0B = c37781kC.A0B(byteArray);
        c1070751eA0B.Cwv(executor);
        c1070751eA0B.D4A(mailboxCallback);
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        switch (this.f1726$t) {
            case 0:
                ECH.A1W(this.A00);
                break;
            case 1:
                C24750yX.A0G(c4ag, 0);
                C34083G3w c34083G3w = (C34083G3w) this.A00;
                c34083G3w.A02.setException(ECF.A1I(AbstractC10760Rg.A0Z("Error when fetching image for URL: ", c34083G3w.A03)));
                break;
            default:
                C24750yX.A0G(c4ag, 0);
                G40 g40 = (G40) this.A00;
                g40.A02.setException(ECF.A1I(AbstractC10760Rg.A0Z("Error when fetching image for URL: ", g40.A03)));
                break;
        }
    }

    @Override // p000X.AbstractC37843Hyi
    public void A05(Bitmap bitmap) {
        AbstractC62992t9 abstractC62992t9;
        Bitmap bitmapCreateBitmap;
        C2D2 c2d2A00;
        String str;
        InterfaceC90584Kp interfaceC90584Kp;
        Map mapAnh;
        InterfaceC90584Kp interfaceC90584Kp2;
        Map mapAnh2;
        String str2;
        InterfaceC90584Kp interfaceC90584Kp3;
        Map mapAnh3;
        InterfaceC90584Kp interfaceC90584Kp4;
        Map mapAnh4;
        switch (this.f1726$t) {
            case 0:
                if (bitmap == null) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    c2d2A00 = null;
                } else {
                    int width = bitmap.getWidth() * bitmap.getHeight();
                    C0M4 c0m4 = ((D3J) this.A02).A03.A00;
                    C34781ei.A02((C34781ei) c0m4.get());
                    long jA0B = C18N.A0B(C1CO.A03(), 72623125268595989L);
                    C34781ei.A02((C34781ei) c0m4.get());
                    if (!C18N.A1X(C1CO.A03(), 72341650291957149L) || jA0B == 0 || width < jA0B) {
                        abstractC62992t9 = (AbstractC62992t9) this.A00;
                        AbstractC11090Sv.A00(bitmap);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                    } else {
                        double dSqrt = Math.sqrt(jA0B / width);
                        abstractC62992t9 = (AbstractC62992t9) this.A00;
                        int iA00 = C09670Ly.A00(bitmap.getWidth() * dSqrt);
                        int iA002 = C09670Ly.A00(bitmap.getHeight() * dSqrt);
                        AbstractC11090Sv.A00(bitmap);
                        bitmapCreateBitmap = Bitmap.createScaledBitmap(bitmap, iA00, iA002, true);
                    }
                    c2d2A00 = C2D2.A00(C2D2.A05, HXY.A01(), bitmapCreateBitmap);
                }
                abstractC62992t9.set(c2d2A00);
                break;
            case 1:
                C34083G3w c34083G3w = (C34083G3w) this.A00;
                C4AG c4ag = (C4AG) this.A01;
                C2D2 c2d2 = (C2D2) c4ag.BAr();
                Object obj = null;
                Object obj2 = (c2d2 == null || (interfaceC90584Kp2 = (InterfaceC90584Kp) c2d2.A09()) == null || (mapAnh2 = interfaceC90584Kp2.Anh()) == null) ? null : mapAnh2.get("image_format");
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                Locale locale = Locale.ROOT;
                String strA1B = AbstractC93734aB.A1B(locale, str3);
                String str5 = AbstractC18130li.A0V(strA1B, "webp", false) ? "image/webp" : (AbstractC18130li.A0V(strA1B, "jpeg", false) || AbstractC18130li.A0V(strA1B, "jpg", false)) ? "image/jpeg" : AbstractC18130li.A0V(strA1B, "png", false) ? "image/png" : AbstractC18130li.A0V(strA1B, "gif", false) ? "image/gif" : "";
                C2D2 c2d22 = (C2D2) c4ag.BAr();
                if (c2d22 != null && (interfaceC90584Kp = (InterfaceC90584Kp) c2d22.A09()) != null && (mapAnh = interfaceC90584Kp.Anh()) != null) {
                    obj = mapAnh.get("image_format");
                }
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    str4 = str;
                }
                String strA1B2 = AbstractC93734aB.A1B(locale, str4);
                Bitmap.CompressFormat compressFormat = AbstractC18130li.A0V(strA1B2, "webp", false) ? Bitmap.CompressFormat.WEBP : (AbstractC18130li.A0V(strA1B2, "jpeg", false) || AbstractC18130li.A0V(strA1B2, "jpg", false) || !AbstractC18130li.A0V(strA1B2, "png", false)) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
                if (bitmap != null) {
                    A00(compressFormat, bitmap, new GxI(bitmap, c34083G3w.A02, c34083G3w.A04, str5, c34083G3w.A03, 2), c34083G3w.A01, c34083G3w.A00.A03);
                    break;
                } else {
                    c34083G3w.A02.setException(ECF.A1I(AbstractC10760Rg.A0Z("No image fetched for URL: ", c34083G3w.A03)));
                    break;
                }
                break;
            default:
                G40 g40 = (G40) this.A00;
                C4AG c4ag2 = (C4AG) this.A01;
                C2D2 c2d23 = (C2D2) c4ag2.BAr();
                Object obj3 = null;
                Object obj4 = (c2d23 == null || (interfaceC90584Kp4 = (InterfaceC90584Kp) c2d23.A09()) == null || (mapAnh4 = interfaceC90584Kp4.Anh()) == null) ? null : mapAnh4.get("image_format");
                String str6 = obj4 instanceof String ? (String) obj4 : null;
                String str7 = "";
                if (str6 == null) {
                    str6 = "";
                }
                Locale locale2 = Locale.ROOT;
                String strA1B3 = AbstractC93734aB.A1B(locale2, str6);
                String str8 = AbstractC18130li.A0V(strA1B3, "webp", false) ? "image/webp" : (AbstractC18130li.A0V(strA1B3, "jpeg", false) || AbstractC18130li.A0V(strA1B3, "jpg", false)) ? "image/jpeg" : AbstractC18130li.A0V(strA1B3, "png", false) ? "image/png" : AbstractC18130li.A0V(strA1B3, "gif", false) ? "image/gif" : "";
                C2D2 c2d24 = (C2D2) c4ag2.BAr();
                if (c2d24 != null && (interfaceC90584Kp3 = (InterfaceC90584Kp) c2d24.A09()) != null && (mapAnh3 = interfaceC90584Kp3.Anh()) != null) {
                    obj3 = mapAnh3.get("image_format");
                }
                if ((obj3 instanceof String) && (str2 = (String) obj3) != null) {
                    str7 = str2;
                }
                String strA1B4 = AbstractC93734aB.A1B(locale2, str7);
                Bitmap.CompressFormat compressFormat2 = AbstractC18130li.A0V(strA1B4, "webp", false) ? Bitmap.CompressFormat.WEBP : (AbstractC18130li.A0V(strA1B4, "jpeg", false) || AbstractC18130li.A0V(strA1B4, "jpg", false) || !AbstractC18130li.A0V(strA1B4, "png", false)) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
                if (bitmap != null) {
                    A00(compressFormat2, bitmap, new GxI(bitmap, g40.A02, g40.A04, str8, g40.A03, 3), g40.A01, g40.A00.A03);
                    break;
                } else {
                    g40.A02.setException(ECF.A1I(AbstractC10760Rg.A0Z("No image fetched for URL: ", g40.A03)));
                    break;
                }
                break;
        }
    }
}
