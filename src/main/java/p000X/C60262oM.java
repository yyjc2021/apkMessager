package p000X;

import android.content.Context;
import android.net.Uri;
import android.provider.ContactsContract;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.params.HttpClientParams;

/* renamed from: X.2oM */
/* loaded from: classes2.dex */
public class C60262oM {
    public final Context A00;
    public final C60212oG A01;
    public final OZF A02;
    public final C60192oE A03;
    public final C60222oI A04;
    public final C0M4 A05;
    public final C4LK A06;
    public final String A07;

    public C60262oM(Context context, C60212oG c60212oG, OZF ozf, C60192oE c60192oE, C60222oI c60222oI, C0M4 c0m4, C4LK c4lk, String str) {
        this.A00 = context;
        this.A03 = c60192oE;
        this.A07 = str;
        this.A01 = c60212oG;
        this.A05 = c0m4;
        this.A04 = c60222oI;
        this.A02 = ozf;
        this.A06 = c4lk;
    }

    public static C61402qR A00(C112425Or c112425Or, C60262oM c60262oM) {
        HttpUriRequest httpUriRequestA00 = c112425Or.A00();
        C4GG it = c112425Or.A05.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            httpUriRequestA00.addHeader(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        HttpClientParams.setRedirecting(httpUriRequestA00.getParams(), true);
        C60212oG c60212oG = c60262oM.A01;
        Uri uri = c112425Or.A00;
        c60212oG.A08(uri.toString());
        InterfaceC162827jS interfaceC162827jS = c112425Or.A03;
        C0M4 c0m4 = c60262oM.A05;
        C2q2 c2q2A00 = C61402qR.A00(c60262oM.A07, new C41K(uri, c60212oG, c60262oM.A02, c60262oM.A04, c0m4, interfaceC162827jS), httpUriRequestA00);
        c2q2A00.A05 = c112425Or.A01;
        c2q2A00.A01(C0RG.A01);
        c2q2A00.A07 = c112425Or.A02;
        return c2q2A00.A00();
    }

    public C85723yy A01(C112425Or c112425Or) {
        if (c112425Or.A04 != EnumC112435Os.HTTPS) {
            throw AnonymousClass001.A0q("Only https supported");
        }
        return this.A03.A00(A00(c112425Or, this));
    }

    public Object A02(C112425Or c112425Or) throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
        InputStream inputStreamOpenInputStream;
        Object objBQp;
        Context context = this.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        int iOrdinal = c112425Or.A04.ordinal();
        try {
            if (iOrdinal == 2) {
                Uri uri = c112425Or.A00;
                if (!"com.android.contacts".equals(uri.getAuthority())) {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "Media not found: ", AnonymousClass001.A0k()));
                    }
                } else if (uri.getPath().startsWith(ContactsContract.DisplayPhoto.CONTENT_URI.getPath())) {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "Media not found: ", AnonymousClass001.A0k()));
                    }
                } else {
                    inputStreamOpenInputStream = ContactsContract.Contacts.openContactPhotoInputStream(context.getContentResolver(), uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "Contact photo not found: ", AnonymousClass001.A0k()));
                    }
                }
                objBQp = c112425Or.A03.BQp(inputStreamOpenInputStream, C0RG.A0u, -1L);
            } else {
                if (iOrdinal == 3) {
                    Uri uri2 = c112425Or.A00;
                    C4LK c4lk = this.A06;
                    if (c4lk == null) {
                        throw new FileNotFoundException(AnonymousClass001.A0Z(uri2, "Media manager is not available for downloadResultFromEncryptedImagePipeline: ", AnonymousClass001.A0k()));
                    }
                    C22I c22iA00 = c4lk.A00(uri2);
                    try {
                        c22iA00.A01.await(5L, TimeUnit.SECONDS);
                    } catch (InterruptedException unused) {
                    }
                    Uri uri3 = (Uri) c22iA00.A00;
                    if (uri3 == null) {
                        throw new FileNotFoundException(AnonymousClass001.A0Z(uri2, "Media not found: ", AnonymousClass001.A0k()));
                    }
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri3);
                    try {
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException(AnonymousClass001.A0Z(uri2, "Media not found: ", AnonymousClass001.A0k()));
                        }
                        objBQp = c112425Or.A03.BQp(inputStreamOpenInputStream, C0RG.A0u, -1L);
                        return objBQp;
                    } catch (Throwable th) {
                        if (inputStreamOpenInputStream != null) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                throw th;
                            }
                        }
                        throw th;
                    }
                }
                if (iOrdinal != 4) {
                    return this.A03.A01(A00(c112425Or, this));
                }
                File file = new File(c112425Or.A00.getPath());
                inputStreamOpenInputStream = new FileInputStream(file);
                objBQp = c112425Or.A03.BQp(inputStreamOpenInputStream, C0RG.A0u, file.length());
            }
            return objBQp;
        } finally {
            inputStreamOpenInputStream.close();
        }
    }

    public C60262oM(Context context, C60212oG c60212oG, OZF ozf, C60192oE c60192oE, C60222oI c60222oI, C0M4 c0m4, String str) {
        this(context, c60212oG, ozf, c60192oE, c60222oI, c0m4, null, str);
    }
}
