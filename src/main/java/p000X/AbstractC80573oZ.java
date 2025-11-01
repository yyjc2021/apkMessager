package p000X;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.DirectoryIteratorException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;

/* renamed from: X.3oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC80573oZ {
    public static void A00(File file, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(file.toPath());
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
                    if (it == null) {
                        C0OO.A00(it);
                        throw C0RU.createAndThrow();
                    }
                    while (it.hasNext()) {
                        Path next = it.next();
                        if (z) {
                            String string = next.getFileName().toString();
                            if (AbstractC80583oa.A01.matcher(string).matches() || AbstractC80583oa.A00.matcher(string).matches()) {
                            }
                        }
                        next.toFile().delete();
                    }
                    directoryStreamNewDirectoryStream.close();
                } catch (Throwable th) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | DirectoryIteratorException unused) {
        }
    }
}
