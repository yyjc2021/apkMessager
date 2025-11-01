package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;

/* renamed from: X.QbS */
/* loaded from: classes10.dex */
public abstract class AbstractC53796QbS {
    public static final String A00(AbstractC78133k5 abstractC78133k5) throws IOException {
        Reader reader;
        Object objA23 = abstractC78133k5.A23();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("current token: ");
        sbA0k.append(abstractC78133k5.A24());
        sbA0k.append("\n");
        if (objA23 instanceof InputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            abstractC78133k5.A28(byteArrayOutputStream);
            byteArrayOutputStream.flush();
            A02(sbA0k, C24750yX.A03(byteArrayOutputStream));
            byteArrayOutputStream.close();
            while (true) {
                int i = ((InputStream) objA23).read();
                if (i == -1 || sbA0k.length() >= 100) {
                    break;
                }
                sbA0k.append((char) i);
            }
        } else if (objA23 instanceof Reader) {
            StringWriter stringWriter = new StringWriter();
            abstractC78133k5.A1N(stringWriter);
            stringWriter.flush();
            A02(sbA0k, C24750yX.A03(stringWriter));
            stringWriter.close();
            while (true) {
                reader = (Reader) objA23;
                int i2 = reader.read();
                if (i2 == -1 || sbA0k.length() >= 100) {
                    break;
                }
                sbA0k.append((char) i2);
            }
            reader.close();
        } else if (objA23 == null) {
            StringWriter stringWriter2 = new StringWriter();
            abstractC78133k5.A1N(stringWriter2);
            stringWriter2.flush();
            A02(sbA0k, C24750yX.A03(stringWriter2));
            stringWriter2.close();
        }
        if (sbA0k.length() == 100) {
            sbA0k.append("...");
        }
        return C24750yX.A03(sbA0k);
    }

    public static final void A01(AbstractC78133k5 abstractC78133k5, Class cls, Exception exc) {
        String strA00;
        C24750yX.A0I(cls, abstractC78133k5);
        try {
            strA00 = A00(abstractC78133k5);
        } catch (Exception unused) {
            strA00 = "failed to get parser text";
        }
        String strA0m = AbstractC18280lx.A0m(AbstractC10760Rg.A12("\n        Failed to deserialize to instance ", cls.getSimpleName(), "\n        ", strA00, "\n        "));
        C83703uc c83703ucA1h = abstractC78133k5.A1h();
        C79393mV c79393mV = new C79393mV(strA0m, exc);
        c79393mV._location = c83703ucA1h;
        c79393mV.A00 = null;
        throw c79393mV;
    }

    public static void A02(StringBuilder sb, String str) {
        char[] charArray = str.toCharArray();
        C24750yX.A0C(charArray);
        sb.append(charArray, 0, (int) Math.min(charArray.length, 100 - sb.length()));
    }
}
