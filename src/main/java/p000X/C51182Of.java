package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;

/* renamed from: X.2Of */
/* loaded from: classes2.dex */
public final class C51182Of {
    public final C0M4 A00 = new C271818c(65727);
    public final Boolean A01 = (Boolean) AbstractC272018e.A05(65598);
    public final String A02;

    public C51182Of() {
        String string = ((InterfaceC76523fT) AbstractC272018e.A05(98451)).AqX().toString();
        this.A02 = string.endsWith("/") ? string : AbstractC10760Rg.A0M(string, '/');
    }

    public static int A00(C53512a1 c53512a1) {
        return c53512a1.A04 == EnumC53502a0.SMS_CONTACT ? 167772160 : 0;
    }

    private Uri A01(UserKey userKey, PicSquare picSquare, int i, int i2) {
        if (picSquare == null) {
            return null;
        }
        PicSquareUrlWithSize picSquareUrlWithSizeA00 = picSquare.A00(i2);
        PicSquareUrlWithSize picSquareUrlWithSizeA002 = picSquare.A00(i2 - ((i2 * 25) / 100));
        if (Math.abs(i2 - picSquareUrlWithSizeA002.size) < Math.abs(i2 - picSquareUrlWithSizeA00.size)) {
            picSquareUrlWithSizeA00 = picSquareUrlWithSizeA002;
        }
        Uri uriA04 = C0C4.A04(picSquareUrlWithSizeA00.url);
        if (uriA04.isAbsolute()) {
            return uriA04;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Invalid PicSquareUri:");
        sbA0k.append(picSquareUrlWithSizeA00.url);
        if (userKey != null) {
            sbA0k.append("|user=");
            AnonymousClass001.A1H(sbA0k, userKey);
        }
        sbA0k.append("|tw=");
        sbA0k.append(i);
        sbA0k.append("|th=");
        sbA0k.append(i2);
        C4GG it = picSquare.mPicSquareUrlsWithSizes.iterator();
        while (it.hasNext()) {
            PicSquareUrlWithSize picSquareUrlWithSize = (PicSquareUrlWithSize) it.next();
            sbA0k.append("|url_");
            sbA0k.append(picSquareUrlWithSize.size);
            sbA0k.append(":");
            sbA0k.append(picSquareUrlWithSize.url);
        }
        C18N.A0I(this.A00).DBI(C51182Of.class.toString(), sbA0k.toString());
        return null;
    }

    public Uri A02(C53512a1 c53512a1) {
        if (c53512a1 != null) {
            int iA01 = c53512a1.A00;
            if (iA01 == 0) {
                if (c53512a1.A04 == EnumC53502a0.SMS_CONTACT) {
                    MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(FbInjector.A00(), null, 66203);
                    C33291be c33291be = new C33291be();
                    c33291be.A00 = Integer.valueOf(C01892.msgr_ic_placeholder_woman_36_dark);
                    c33291be.A01 = Integer.valueOf(C01892.msgr_ic_placeholder_woman_36);
                    iA01 = AnonymousClass001.A01(migColorScheme.CsK(c33291be.A00()));
                }
            }
            return C0C4.A04(AbstractC10760Rg.A0V("res:///", iA01));
        }
        return null;
    }

    public Uri A03(C53512a1 c53512a1, int i, int i2) {
        Uri uriA01;
        Uri uriA012;
        if (c53512a1 == null) {
            return null;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        int iOrdinal = c53512a1.A04.ordinal();
        if (iOrdinal == 0) {
            return A01(c53512a1.A02, c53512a1.A03, i, i2);
        }
        if (iOrdinal == 1) {
            UserKey userKey = c53512a1.A02;
            User userA00 = ((C48332Ba) C1C7.A04(fbUserSessionA06, 65744)).A00(userKey);
            if (userA00 != null && userA00.A04() != null && (uriA01 = A01(userKey, userA00.A04(), i, i2)) != null && !C0CU.A02(uriA01)) {
                return uriA01;
            }
            if (userKey != null && userKey.type == EnumC27841Bf.FACEBOOK && !Objects.equal(userKey.f3830id, ConstantsKt.CAMERA_ID_FRONT)) {
                return A04(userKey.f3830id, i, i2);
            }
        } else {
            if (iOrdinal == 2) {
                UserKey userKey2 = c53512a1.A02;
                User userA002 = ((C48332Ba) C1C7.A04(fbUserSessionA06, 65744)).A00(userKey2);
                if (userA002 != null && userA002.A04() != null && (uriA012 = A01(userKey2, userA002.A04(), i, i2)) != null) {
                    return uriA012;
                }
                PicSquare picSquare = c53512a1.A03;
                if (picSquare != null) {
                    return A01(userKey2, picSquare, i, i2);
                }
                return null;
            }
            if (iOrdinal == 4) {
                return c53512a1.A01;
            }
        }
        return A02(c53512a1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Uri A04(String str, int i, int i2) {
        String str2;
        StringBuilder sb = new StringBuilder(128);
        sb.append(this.A02);
        sb.append(str);
        sb.append("/picture?type=square&width=");
        sb.append(i);
        sb.append("&height=");
        sb.append(i2);
        if (this.A01.booleanValue()) {
            InterfaceC89084Dk interfaceC89084Dk = (InterfaceC89084Dk) C272118f.A01(65648);
            if (interfaceC89084Dk.Ax1() != ViewerContext.A01) {
                sb.append("&access_token=");
                str2 = interfaceC89084Dk.Ax1().mAuthToken;
            } else {
                sb.append("&access_token=");
                str2 = "257931075544071|a19fbd5886d2081430fe02ba9e10ca7d";
            }
        }
        sb.append(Uri.encode(str2));
        return C0C4.A04(sb.toString());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51182Of c51182Of = (C51182Of) obj;
                if (!Objects.equal(this.A01, c51182Of.A01) || !Objects.equal(this.A02, c51182Of.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(this.A01, this.A02);
    }
}
