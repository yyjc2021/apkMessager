package p000X;

import com.facebook.common.util.TriState;
import com.facebook.user.model.User;
import com.google.common.p123io.Closeables;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.4k4 */
/* loaded from: classes4.dex */
public final class C99104k4 {
    public final Map A00;
    public final InterfaceC12750aj A01;
    public final InterfaceC12750aj A02;

    public C99104k4() {
        C4k5 c4k5 = new InterfaceC12750aj() { // from class: X.4k5
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return AbstractC272018e.A05(66265);
            }
        };
        C99134k8 c99134k8 = new InterfaceC12750aj() { // from class: X.4k8
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return AbstractC272018e.A05(81954);
            }
        };
        this.A02 = c4k5;
        this.A00 = new HashMap();
        this.A01 = c99134k8;
    }

    public void A00(String str) {
        C24750yX.A0G(str, 0);
        this.A00.remove(AbstractC93734aB.A18(str, AbstractC18130li.A05(str, '/', str.length() - 1) + 1));
        AnonymousClass001.A0G(AbstractC10760Rg.A0Z(str, "-uid")).delete();
    }

    public void A01(String str) throws Throwable {
        C24750yX.A0G(str, 0);
        if (TriState.YES != this.A01.get()) {
            return;
        }
        User user = (User) this.A02.get();
        int length = str.length() - 1;
        String strSubstring = str.substring(AbstractC18130li.A05(str, '/', length) + 1);
        C24750yX.A0C(strSubstring);
        Map map = this.A00;
        String str2 = (String) map.get(strSubstring);
        if (str2 == null) {
            File file = new File(AbstractC10760Rg.A0Z(str, "-uid"));
            if (file.exists()) {
                try {
                    byte[] bArrA00 = C101564oY.A00(file);
                    if (bArrA00 == null) {
                        C24750yX.A0F(bArrA00);
                    }
                    Charset charsetForName = Charset.forName("UTF-8");
                    C24750yX.A0C(charsetForName);
                    str2 = new String(bArrA00, charsetForName);
                    map.put(strSubstring, str2);
                } catch (IOException e) {
                    throw new IllegalStateException("Cannot Read From UID File", e);
                }
            } else {
                str2 = null;
            }
        }
        if (user == null) {
            if (str2 != null) {
                throw new C155157Ml("Expected uId to be null");
            }
            return;
        }
        if (str2 != null) {
            if (!str2.equals(user.A17)) {
                throw new C155157Ml("Expected uId to be equal to loggedInUser");
            }
            return;
        }
        String str3 = user.A17;
        C24750yX.A0C(str3);
        map.put(AbstractC93734aB.A18(str, AbstractC18130li.A05(str, '/', length) + 1), str3);
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(AnonymousClass001.A0G(AbstractC10760Rg.A0Z(str, "-uid")), "rw");
                try {
                    randomAccessFile2.setLength(0L);
                    Charset charsetForName2 = Charset.forName("UTF-8");
                    C24750yX.A0C(charsetForName2);
                    randomAccessFile2.write(AbstractC93744aC.A1Z(str3, charsetForName2));
                    try {
                        Closeables.A00(randomAccessFile2, false);
                    } catch (IOException e2) {
                        throw new C155157Ml("Error when closing file", e2);
                    }
                } catch (IOException e3) {
                    e = e3;
                    throw new C155157Ml("Error when writing to a file", e);
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    try {
                        Closeables.A00(randomAccessFile, true);
                        throw th;
                    } catch (IOException e4) {
                        throw new C155157Ml("Error when closing file", e4);
                    }
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
