package com.google.common.p123io;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000X.C18M;

/* loaded from: classes4.dex */
public final class Closeables {
    public static final Logger A00 = Logger.getLogger(Closeables.class.getName());

    public static void A00(Closeable closeable, boolean swallowIOException) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                if (!swallowIOException) {
                    throw e;
                }
                A00.log(Level.WARNING, C18M.A00(135), (Throwable) e);
            }
        }
    }

    public static void A01(InputStream inputStream) {
        try {
            A00(inputStream, true);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
