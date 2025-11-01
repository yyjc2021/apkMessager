package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.6vx */
/* loaded from: classes4.dex */
public final class C148406vx implements CallerContextable {
    public static final String __redex_internal_original_name = "MediaResourceDownloader";
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final CallerContext A07;
    public final C60262oM A08;

    public C148406vx(Context context) {
        C24750yX.A0G(context, 1);
        this.A05 = C273318u.A01(context, 65552);
        C273418w c273418wA00 = C273518x.A00(49259);
        C273418w c273418wA002 = C273518x.A00(16900);
        this.A01 = c273418wA002;
        this.A06 = C273518x.A00(16901);
        this.A03 = C273518x.A00(16903);
        this.A00 = C273518x.A00(65870);
        this.A02 = C273318u.A00(67727);
        this.A04 = C273518x.A00(131280);
        C60192oE c60192oE = (C60192oE) c273418wA002.A00.get();
        this.A08 = new C60262oM(context, (C60212oG) this.A06.A00.get(), (OZF) this.A00.A00.get(), c60192oE, (C60222oI) this.A03.A00.get(), c273418wA00, (C4LK) this.A02.A00.get(), "tam_gif_download");
        this.A07 = CallerContext.A06(C148406vx.class);
    }

    private final Uri A00(Uri uri, String str) throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        try {
            C60262oM c60262oM = this.A08;
            ImmutableMap immutableMap = C112425Or.A06;
            L9S l9s = (L9S) C273418w.A0D(this.A04);
            C24750yX.A0G(l9s, 1);
            C159247dK c159247dK = new C159247dK();
            c159247dK.A00 = l9s;
            c159247dK.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objA02 = c60262oM.A02(new C112425Or(uri, this.A07, c159247dK));
            C24750yX.A0F(objA02);
            return (Uri) objA02;
        } catch (IOException unused) {
            Uri uri2 = Uri.EMPTY;
            C24750yX.A0F(uri2);
            return uri2;
        }
    }

    public final MediaResource A01(MediaResource mediaResource) throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        Uri uriA00;
        Uri uri = mediaResource.A0G;
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (fileExtensionFromUrl.length() == 0) {
            fileExtensionFromUrl = null;
        }
        if (fileExtensionFromUrl == null) {
            fileExtensionFromUrl = "";
        }
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A05);
        Uri uriA002 = A00(uri, fileExtensionFromUrl);
        Uri uri2 = mediaResource.A0F;
        if (uri2 != null) {
            String fileExtensionFromUrl2 = MimeTypeMap.getFileExtensionFromUrl(uri2.toString());
            uriA00 = A00(uri2, fileExtensionFromUrl2.length() != 0 ? fileExtensionFromUrl2 : "");
        } else {
            uriA00 = null;
        }
        C5VS c5vsA01 = C5VS.A01(mediaResource);
        c5vsA01.A03(uriA002);
        c5vsA01.A0F = uriA00;
        return AbstractC93734aB.A0p(c5vsA01);
    }

    public final MediaResource A02(MediaResource mediaResource, boolean z) {
        EnumC118355hZ enumC118355hZ;
        String str;
        C24750yX.A0G(mediaResource, 0);
        Uri uri = mediaResource.A0D;
        if (uri == null) {
            return mediaResource;
        }
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A05);
        Uri uriA00 = z ? A00(uri, ".mp4") : A00(uri, ".webp");
        Uri uri2 = mediaResource.A0F;
        Uri uriA002 = (uri2 == null || uri.equals(uri2)) ? uriA00 : A00(uri2, ".mp4");
        if (z) {
            str = mediaResource.A0y;
            if (str == null) {
                enumC118355hZ = EnumC118355hZ.A02;
            }
            C5VS c5vsA01 = C5VS.A01(mediaResource);
            c5vsA01.A03(uriA00);
            c5vsA01.A0F = uriA002;
            c5vsA01.A07(C5VO.A03);
            c5vsA01.A0x = str;
            return AbstractC93734aB.A0p(c5vsA01);
        }
        enumC118355hZ = EnumC118355hZ.A08;
        str = enumC118355hZ.value;
        C5VS c5vsA012 = C5VS.A01(mediaResource);
        c5vsA012.A03(uriA00);
        c5vsA012.A0F = uriA002;
        c5vsA012.A07(C5VO.A03);
        c5vsA012.A0x = str;
        return AbstractC93734aB.A0p(c5vsA012);
    }
}
