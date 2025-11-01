package p000X;

import android.os.Handler;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/* renamed from: X.0qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20830qb {
    public Handler A00;
    public File A01;
    public Properties A02;
    public short A03;
    public boolean A04;
    public Map A05;
    public boolean A06;

    public synchronized String A01(short s) {
        String strA0c;
        FileInputStream fileInputStream;
        strA0c = null;
        if (this.A04) {
            if (!this.A06) {
                try {
                    fileInputStream = new FileInputStream(AnonymousClass001.A0F(this.A01, "strdict.txt"));
                } catch (IOException e) {
                    AbstractC23000uN.A00().C3q("StrEncoderDecode", e, null);
                }
                try {
                    this.A02.load(fileInputStream);
                    fileInputStream.close();
                    this.A05 = AnonymousClass001.A0w();
                    Properties properties = this.A02;
                    Iterator<String> it = properties.stringPropertyNames().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        String property = properties.getProperty(strA0h);
                        if (property != null) {
                            this.A05.put(Short.valueOf(Short.parseShort(property)), strA0h);
                        }
                    }
                    this.A06 = true;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            }
            Map map = this.A05;
            if (map != null) {
                strA0c = AnonymousClass001.A0c(Short.valueOf(s), map);
            }
        }
        return strA0c;
    }

    public synchronized short A02(String str) {
        short s;
        String property = this.A02.getProperty(str);
        if (TextUtils.isEmpty(property)) {
            short s2 = this.A03;
            if (s2 == 32766) {
                s = Short.MAX_VALUE;
            } else {
                short s3 = (short) (s2 + 1);
                this.A03 = s3;
                this.A02.setProperty(str, Short.toString(s3));
                Handler handler = this.A00;
                if (handler != null) {
                    handler.post(new RunnableC20820qa(this));
                }
                s = this.A03;
            }
        } else {
            s = Short.parseShort(property);
        }
        return s;
    }

    public static void A00(C20830qb c20830qb) {
        String str;
        String str2;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(AnonymousClass001.A0F(c20830qb.A01, "strdict.txt"));
            try {
                synchronized (c20830qb) {
                    c20830qb.A02.store(fileOutputStream, (String) null);
                }
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
            AbstractC23000uN.A00().C3q("StrEncoderSaveMapSync", e, null);
            str = "StringEncoder";
            str2 = "Error saving string map";
            C18960nH.A0H(str, str2, e);
        } catch (AssertionError e2) {
            e = e2;
            AbstractC23000uN.A00().C3q("StrEncoderSaveMapSync", e, null);
            str = "StringEncoder";
            str2 = "Error storing properties";
            C18960nH.A0H(str, str2, e);
        }
    }
}
