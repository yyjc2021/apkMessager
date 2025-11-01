package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

/* renamed from: X.0a5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12460a5 {
    public final Handler A01;
    public final File A02;
    public final Properties A03 = new Properties();
    public char A00 = '!';

    public synchronized char A00(String str) {
        char cCharAt;
        Properties properties = this.A03;
        String property = properties.getProperty(str);
        if (TextUtils.isEmpty(property)) {
            char c = this.A00;
            if (c == '~') {
                cCharAt = '!';
            } else {
                char c2 = (char) (c + 1);
                this.A00 = c2;
                properties.setProperty(str, Character.toString(c2));
                this.A01.post(new Runnable() { // from class: X.07q
                    public static final String __redex_internal_original_name = "ForegroundEntityMapper$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        String str2;
                        String str3;
                        C12460a5 c12460a5 = this.A00;
                        StringBuilder sb = new StringBuilder();
                        sb.append(c12460a5.A02);
                        sb.append("_entity");
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(sb.toString()));
                            try {
                                Properties properties2 = new Properties();
                                synchronized (c12460a5) {
                                    properties2.putAll(c12460a5.A03);
                                }
                                properties2.store(fileOutputStream, (String) null);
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
                            str2 = "ForegroundEntityMapper";
                            str3 = "Error saving entity map";
                            C18960nH.A0H(str2, str3, e);
                        } catch (AssertionError e2) {
                            e = e2;
                            str2 = "ForegroundEntityMapper";
                            str3 = "Error storing properties";
                            C18960nH.A0H(str2, str3, e);
                        }
                    }
                });
                cCharAt = this.A00;
            }
        } else {
            cCharAt = property.charAt(0);
        }
        return cCharAt;
    }

    public C12460a5(File file) {
        this.A02 = file;
        HandlerThread handlerThread = new HandlerThread("ForegroundEntityMapper");
        AbstractC11190Tg.A00(handlerThread);
        this.A01 = AnonymousClass001.A0A(handlerThread);
    }
}
