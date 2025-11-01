package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C4MV;
import p000X.EnumC39391nP;

/* loaded from: classes2.dex */
public class NioPathDeserializer extends StdScalarDeserializer {
    public static final boolean A00;
    public static final long serialVersionUID = 1;

    static {
        File[] fileArrListRoots = File.listRoots();
        int length = fileArrListRoots.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String path = fileArrListRoots[i].getPath();
            if (path.length() >= 2 && Character.isLetter(path.charAt(0)) && path.charAt(1) == ':') {
                z = true;
                break;
            }
            i++;
        }
        A00 = z;
    }

    public NioPathDeserializer() {
        super(Path.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Path A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        if (!abstractC78133k5.A1b(EnumC39391nP.A0C)) {
            c4mv.A0Y(abstractC78133k5, Path.class);
            throw C0RU.createAndThrow();
        }
        String strA24 = abstractC78133k5.A24();
        if (strA24.indexOf(58) < 0 || (A00 && strA24.length() >= 2 && Character.isLetter(strA24.charAt(0)) && strA24.charAt(1) == ':')) {
            return Paths.get(strA24, new String[0]);
        }
        try {
            URI uri = new URI(strA24);
            try {
                return Paths.get(uri);
            } catch (FileSystemNotFoundException e) {
                try {
                    String scheme = uri.getScheme();
                    Iterator it = ServiceLoader.load(FileSystemProvider.class).iterator();
                    while (it.hasNext()) {
                        FileSystemProvider fileSystemProvider = (FileSystemProvider) it.next();
                        if (fileSystemProvider.getScheme().equalsIgnoreCase(scheme)) {
                            return fileSystemProvider.getPath(uri);
                        }
                    }
                    c4mv.A0o(A0Y(), e);
                    throw C0RU.createAndThrow();
                } catch (ServiceConfigurationError e2) {
                    e = e2;
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e);
                    c4mv.A0o(A0Y(), e);
                    throw C0RU.createAndThrow();
                }
            }
        } catch (URISyntaxException | Exception e3) {
            e = e3;
        }
    }
}
