package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.common.sharing.GameAsyncShareExtras;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.J7u */
/* loaded from: classes8.dex */
public abstract class AbstractC40275J7u {
    public HXW A00(FbUserSession fbUserSession, C36798HdS c36798HdS) {
        C36800HdU c36800HdUA0w;
        C36801HdV c36801HdVA0w;
        C36802HdW c36802HdWA0w;
        String strA0t;
        C36799HdT c36799HdTA0w = c36798HdS.A0w();
        if (c36799HdTA0w == null || (c36800HdUA0w = c36799HdTA0w.A0w()) == null || (c36801HdVA0w = c36800HdUA0w.A0w()) == null || (c36802HdWA0w = c36801HdVA0w.A0w()) == null || (strA0t = c36802HdWA0w.A0t(1502950793)) == null) {
            return null;
        }
        return new HXW(null, fbUserSession, null, strA0t, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A01(InstantGameShareMedia instantGameShareMedia, String str, String str2, String str3) {
        FileWriter fileWriter;
        C38984Idi c38984Idi = (C38984Idi) this;
        if (!(instantGameShareMedia instanceof InstantGameImageShareMedia)) {
            ((NP2) AbstractC165627oS.A12(c38984Idi.A00, 132782)).A0J("async_share_failure", "Can't perform custom Video shares on Messenger yet");
            return C0RG.A0C;
        }
        NH0 nh0 = c38984Idi.A04;
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 != null) {
            String str4 = ((InstantGameImageShareMedia) instantGameShareMedia).A00;
            Context context = c38984Idi.A00;
            C41679Jle c41679Jle = (C41679Jle) AbstractC93744aC.A0c(context, 1, 115642);
            FileWriter fileWriter2 = null;
            file = null;
            file = null;
            File file = null;
            try {
                File fileA00 = C41679Jle.A00(c41679Jle, "str2file", ".png");
                fileWriter = new FileWriter(fileA00);
                try {
                    fileWriter.write(str4);
                    try {
                        fileWriter.close();
                    } catch (Exception e) {
                        NP2 np2 = c41679Jle.A02;
                        String message = e.getMessage();
                        if (message == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        np2.A0J("save_image_file_error", message);
                    }
                    file = fileA00;
                } catch (IOException unused) {
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (Exception e2) {
                            NP2 np22 = c41679Jle.A02;
                            String message2 = e2.getMessage();
                            if (message2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            np22.A0J("save_image_file_error", message2);
                        }
                    }
                    if (file != null) {
                    }
                    return C0RG.A1O;
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    if (fileWriter2 != null) {
                        try {
                            fileWriter2.close();
                            throw th;
                        } catch (Exception e3) {
                            NP2 np23 = c41679Jle.A02;
                            String message3 = e3.getMessage();
                            if (message3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            np23.A0J("save_image_file_error", message3);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
            }
            if (file != null) {
                try {
                    String absolutePath = file.getAbsolutePath();
                    C0M4 c0m4 = c38984Idi.A01;
                    AbstractC93754aD.A14((Context) ECG.A0s(c0m4));
                    C41679Jle c41679Jle2 = (C41679Jle) AbstractC93744aC.A0c(context, 1, 115642);
                    Context context2 = (Context) ECG.A0s(c0m4);
                    C24750yX.A0G(str4, 0);
                    byte[] bArrDecode = Base64.decode(AbstractC93734aB.A18(str4, AbstractC18130li.A04(str4, ',', 0) + 1), 1);
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    C24750yX.A0C(bitmapDecodeByteArray);
                    String strA01 = c41679Jle2.A01(context2, bitmapDecodeByteArray);
                    String str5 = c48215Mw4.A0f;
                    String str6 = c48215Mw4.A0g;
                    N36 n36 = nh0.A0B;
                    String strValueOf = String.valueOf(n36 != null ? n36.A00() : null);
                    N36 n362 = nh0.A0B;
                    String str7 = n362 != null ? n362.A00 : null;
                    GameAsyncShareExtras gameAsyncShareExtras = new GameAsyncShareExtras();
                    ((GameShareExtras) gameAsyncShareExtras).A01 = str5;
                    ((GameShareExtras) gameAsyncShareExtras).A02 = str6;
                    ((GameShareExtras) gameAsyncShareExtras).A03 = strValueOf;
                    ((GameShareExtras) gameAsyncShareExtras).A00 = str7;
                    Integer num = C0RG.A00;
                    gameAsyncShareExtras.A01 = num;
                    gameAsyncShareExtras.A06 = str2;
                    gameAsyncShareExtras.A03 = absolutePath;
                    gameAsyncShareExtras.A04 = strA01;
                    gameAsyncShareExtras.A05 = str3;
                    gameAsyncShareExtras.A02 = null;
                    gameAsyncShareExtras.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Intent intentA00 = AbstractC33089Fjl.A00(gameAsyncShareExtras);
                    MI7 mi7 = MI7.A0B;
                    nh0.A0O.put(mi7, str);
                    C18O.A0M().A0D(intentA00, ((C48285Myc) AbstractC93744aC.A0c(context, 1, 132790)).A00(), mi7.code);
                    return num;
                } catch (Exception e4) {
                    String message4 = e4.getMessage();
                    if (message4 == null) {
                        message4 = AbstractC22351AkC.A00(8);
                    }
                    ((NP2) AbstractC93744aC.A0c(context, 1, 132782)).A0J("async_share_failure", message4);
                }
            }
        }
        return C0RG.A1O;
    }
}
