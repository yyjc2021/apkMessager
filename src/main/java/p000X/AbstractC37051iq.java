package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC37051iq {
    public static final String A00(Context context, FbUserSession fbUserSession, EnumC28201Db enumC28201Db) {
        int i;
        String strBGE;
        C24750yX.A0H(fbUserSession, 0, enumC28201Db);
        AbstractC272018e.A05(68092);
        switch (enumC28201Db.ordinal()) {
            case 0:
                i = 2132029132;
                break;
            case 1:
            case 2:
            case 3:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            default:
                return "";
            case 4:
                strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(1189800782461076415L, C18N.A0t(context, 2132019547));
                C24750yX.A0C(strBGE);
                return strBGE;
            case 5:
                i = 2132019548;
                break;
            case 6:
                i = 2132019550;
                break;
            case 7:
                i = 2132019549;
                break;
            case 8:
                i = 2132034909;
                break;
            case 9:
                i = 2132018638;
                break;
            case 10:
                i = 2132034769;
                break;
            case 17:
                i = 2132023424;
                break;
            case 18:
                i = 2132025296;
                break;
            case 19:
                i = 2132025261;
                break;
            case 20:
                i = 2132025303;
                break;
            case 21:
                i = 2132025227;
                break;
            case 22:
                strBGE = context.getString(2132025902);
                C24750yX.A0C(strBGE);
                return strBGE;
        }
        String string = context.getString(i);
        C24750yX.A0F(string);
        return string;
    }
}
