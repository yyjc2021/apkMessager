package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.orca.R;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5LT */
/* loaded from: classes4.dex */
public final class C5LT {
    public final C0M4 A00 = C273518x.A00(98397);
    public final C0M4 A01 = C273518x.A00(69516);

    /* JADX WARN: Removed duplicated region for block: B:112:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Uri uri, CallerContext callerContext, C7n7 c7n7, C157097Xy c157097Xy, C5LT c5lt, InterfaceC162197iL interfaceC162197iL, C0M4 c0m4) throws IOException {
        EnumC36520HWx enumC36520HWx;
        String path;
        Drawable layerDrawable;
        int width;
        int height;
        c0m4.get();
        c0m4.get();
        boolean z = interfaceC162197iL instanceof C3Q6;
        int i = z ? ((C3Q6) interfaceC162197iL).A00 : 0;
        c0m4.get();
        String strA0G = callerContext != null ? callerContext.A0G() : null;
        if (uri == null || !"/safe_image.php".equals(uri.getPath())) {
            if (callerContext != null) {
                String str = callerContext.A04;
                if (str == null) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
                if ("VIDEO".equalsIgnoreCase(str)) {
                    enumC36520HWx = EnumC36520HWx.VIDEO;
                } else if ("VIDEO_STORY".equalsIgnoreCase(str)) {
                    enumC36520HWx = EnumC36520HWx.VIDEO_STORY;
                }
            } else if (strA0G == null || !AbstractC18130li.A0V(strA0G, "Shorts", false)) {
                String host = uri != null ? uri.getHost() : null;
                String str2 = "";
                if (host == null) {
                    host = "";
                }
                if (uri != null && (path = uri.getPath()) != null) {
                    str2 = path;
                }
                enumC36520HWx = (host.startsWith("external") && host.endsWith(AnonymousClass000.A00(161)) && str2.startsWith("/emg1/")) ? EnumC36520HWx.LINK : EnumC36520HWx.PHOTO;
            } else {
                enumC36520HWx = EnumC36520HWx.REEL;
            }
        }
        String strName = enumC36520HWx.name();
        C40150J2o c40150J2o = new C40150J2o();
        c40150J2o.A01 = strName;
        c40150J2o.A00 = enumC36520HWx;
        c157097Xy.A00 = c40150J2o;
        C0M4 c0m42 = c5lt.A01;
        if (!((C54U) c0m42.get()).A00(uri, callerContext, c157097Xy.A00, c157097Xy.A01)) {
            C24750yX.A0G(strName, 0);
            if (!strName.equals("cover_photo") && !strName.equals("reaction_photos") && !strName.equals("entity_cards")) {
                C1075053c.A01().Cmq(c7n7);
                if (!AbstractC93734aB.A0S(c0m4).A0P() || "".length() <= 0) {
                    AbstractC90794Lp abstractC90794LpA0S = AbstractC93734aB.A0S(c0m4);
                    AbstractC90794Lp abstractC90794LpA0S2 = AbstractC93734aB.A0S(c0m4);
                    FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(((C41801sJ) abstractC90794LpA0S).A04, 65552));
                    C37065Hhy c37065Hhy = new C37065Hhy();
                    c37065Hhy.A01 = new Paint();
                    c37065Hhy.A02 = fbUserSessionA08;
                    c37065Hhy.A04 = abstractC90794LpA0S2;
                    c37065Hhy.A03 = c40150J2o;
                    c37065Hhy.A00 = i;
                    c37065Hhy.A05 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    layerDrawable = c37065Hhy;
                } else {
                    C41801sJ c41801sJ = (C41801sJ) AbstractC93734aB.A0S(c0m4);
                    AbstractC93744aC.A17(c41801sJ.A04);
                    C157087Xx c157087Xx = (C157087Xx) c41801sJ.A0J.get();
                    C41801sJ c41801sJ2 = (C41801sJ) AbstractC93734aB.A0S(c157087Xx.A00);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(c41801sJ2.A04, 65552));
                    C157077Xw c157077Xw = (C157077Xw) c41801sJ2.A0I.get();
                    InputStream inputStreamOpenRawResource = null;
                    try {
                        try {
                            try {
                                inputStreamOpenRawResource = c157077Xw.A00.getResources().openRawResource(R.raw.header);
                                byte[] bArrDecode = Base64.decode("", 0);
                                int length = bArrDecode.length - 3;
                                int i2 = length + 607;
                                byte[] bArr = new byte[i2];
                                inputStreamOpenRawResource.read(bArr, 0, 607);
                                bArr[162] = bArrDecode[1];
                                bArr[160] = bArrDecode[2];
                                System.arraycopy(bArrDecode, 3, bArr, 607, length);
                                inputStreamOpenRawResource.close();
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inMutable = true;
                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i2, options);
                                if (bitmapDecodeByteArray != null) {
                                    NativeBlurFilter.nativeIterativeBoxBlur(bitmapDecodeByteArray, 2, 1);
                                    Resources system = Resources.getSystem();
                                    int iMax = Math.max(bitmapDecodeByteArray.getWidth(), ((HTD) c157087Xx.A01.get()).A07() / 10);
                                    float f = iMax;
                                    int iMax2 = Math.max(bitmapDecodeByteArray.getHeight(), Math.round(f / 1.6f));
                                    float fMin = 1.0f;
                                    if (iMax > bitmapDecodeByteArray.getWidth() || iMax2 > bitmapDecodeByteArray.getHeight()) {
                                        fMin = Math.min((f * 1.0f) / bitmapDecodeByteArray.getWidth(), (iMax2 * 1.0f) / bitmapDecodeByteArray.getHeight());
                                        width = (int) ((bitmapDecodeByteArray.getWidth() * fMin) + 0.5f);
                                        height = (int) ((bitmapDecodeByteArray.getHeight() * fMin) + 0.5f);
                                    } else {
                                        width = bitmapDecodeByteArray.getWidth();
                                        height = bitmapDecodeByteArray.getHeight();
                                    }
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                                    canvas.scale(fMin, fMin);
                                    Paint paint = new Paint(3);
                                    ColorMatrix colorMatrix = new ColorMatrix();
                                    colorMatrix.setSaturation(1.1f);
                                    float[] array = colorMatrix.getArray();
                                    float[] fArr = new float[20];
                                    int i3 = 0;
                                    System.arraycopy(array, 0, fArr, 0, array.length);
                                    do {
                                        fArr[i3] = fArr[i3] * 1.1f;
                                        i3++;
                                    } while (i3 < 15);
                                    fArr[4] = fArr[4] + 0.1f;
                                    fArr[9] = fArr[9] + 0.1f;
                                    fArr[14] = fArr[14] + 0.1f;
                                    colorMatrix.set(fArr);
                                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                    canvas.drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, paint);
                                    BitmapDrawable bitmapDrawable = new BitmapDrawable(system, bitmapCreateBitmap);
                                    bitmapDecodeByteArray.recycle();
                                    AbstractC90794Lp abstractC90794LpA0S3 = AbstractC93734aB.A0S(c0m4);
                                    AbstractC90794Lp abstractC90794LpA0S4 = AbstractC93734aB.A0S(c0m4);
                                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(((C41801sJ) abstractC90794LpA0S3).A04, 65552));
                                    C37065Hhy c37065Hhy2 = new C37065Hhy();
                                    c37065Hhy2.A01 = new Paint();
                                    c37065Hhy2.A02 = fbUserSessionA06;
                                    c37065Hhy2.A04 = abstractC90794LpA0S4;
                                    c37065Hhy2.A03 = c40150J2o;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    bitmapDrawable.setColorFilter(855638016, PorterDuff.Mode.SRC_ATOP);
                                    layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, c37065Hhy2});
                                }
                            } catch (IOException e) {
                                C18N.A0I(c157077Xw.A01).softReport("mini_preview_generator", e);
                                throw e;
                            }
                        } catch (Throwable th) {
                            if (inputStreamOpenRawResource != null) {
                                inputStreamOpenRawResource.close();
                            }
                            throw th;
                        }
                    } catch (IOException e2) {
                        C18N.A0I(c157077Xw.A01).softReport("mini_preview_generator", e2);
                    }
                }
                c7n7.D2R(layerDrawable);
                C54U c54u = (C54U) c0m42.get();
                String string = enumC36520HWx.toString();
                C24750yX.A0G(string, 0);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c54u.A01), C18M.A00(534));
                if (c62112rgA0A.isSampled()) {
                    try {
                        C0M4 c0m43 = c54u.A00;
                        c62112rgA0A.A7f("carrier_id", AbstractC93734aB.A0S(c0m43).A0E());
                        C62112rg.A06(c62112rgA0A, string);
                        c62112rgA0A.A7f("extra", AnonymousClass001.A15().put("product", AbstractC93734aB.A0t(((C41801sJ) AbstractC93734aB.A0S(c0m43)).A0B).A06(C18M.A00(327)) ? "autoflex" : "flex").put("controller", "vito").toString());
                        c62112rgA0A.A5N(AbstractC36434HSp.A00(331), Boolean.valueOf(AbstractC93734aB.A0S(c0m43).A0R()));
                        c62112rgA0A.Beo();
                        return true;
                    } catch (JSONException unused) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
