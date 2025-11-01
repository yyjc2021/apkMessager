package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* renamed from: X.5MS */
/* loaded from: classes4.dex */
public final class C5MS {
    public static final Logger A00 = Logger.getLogger(C5MS.class.getName());

    public static C55124Raf A00(Socket socket) throws IOException {
        if (socket == null) {
            throw AnonymousClass001.A0L("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw AnonymousClass001.A0H("socket's output stream == null");
        }
        C55493Rin c55493Rin = new C55493Rin(socket);
        OutputStream outputStream = socket.getOutputStream();
        if (outputStream != null) {
            return new C55124Raf(c55493Rin, new C55125Rag(outputStream, c55493Rin));
        }
        throw AnonymousClass001.A0L("out == null");
    }

    public static C55131Ram A01(Socket socket) throws IOException {
        if (socket == null) {
            throw AnonymousClass001.A0L("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw AnonymousClass001.A0H("socket's input stream == null");
        }
        C55493Rin c55493Rin = new C55493Rin(socket);
        InputStream inputStream = socket.getInputStream();
        if (inputStream != null) {
            return new C55131Ram(c55493Rin, new C5MV(inputStream, c55493Rin));
        }
        throw AnonymousClass001.A0L("in == null");
    }

    public static C5MV A02(InputStream inputStream) {
        C5MT c5mt = new C5MT();
        if (inputStream != null) {
            return new C5MV(inputStream, c5mt);
        }
        throw AnonymousClass001.A0L("in == null");
    }
}
