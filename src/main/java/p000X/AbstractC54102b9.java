package p000X;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* renamed from: X.2b9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC54102b9 {
    public static final String A00(InterfaceC90034Hy interfaceC90034Hy) {
        try {
            String strBMF = interfaceC90034Hy.BMF();
            C24750yX.A0C(strBMF);
            Charset charsetForName = Charset.forName("UTF-8");
            C24750yX.A0C(charsetForName);
            byte[] bytes = strBMF.getBytes(charsetForName);
            C24750yX.A0C(bytes);
            return C0DI.A03(bytes);
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static final ArrayList A01(InterfaceC90034Hy interfaceC90034Hy) {
        try {
            ArrayList arrayList = new ArrayList(1);
            String strBMF = interfaceC90034Hy.BMF();
            C24750yX.A0C(strBMF);
            Charset charsetForName = Charset.forName("UTF-8");
            C24750yX.A0C(charsetForName);
            byte[] bytes = strBMF.getBytes(charsetForName);
            C24750yX.A0C(bytes);
            arrayList.add(C0DI.A03(bytes));
            return arrayList;
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
