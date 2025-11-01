package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.resources.compat.RedexResourcesCompat;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pbi extends RH9 {
    public Context A00;
    public long A01;
    public AssetFileDescriptor A02;
    public C53717QYy A03;
    public InputStream A04;
    public boolean A05;

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        C53717QYy c53717QYy = this.A03;
        if (c53717QYy != null) {
            return c53717QYy.A05;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0162  */
    @Override // p000X.InterfaceC56105Rw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long CfB(C53717QYy c53717QYy) throws Resources.NotFoundException, PackageManager.NameNotFoundException, Pd1, NumberFormatException {
        String path;
        Resources resourcesForApplication;
        int identifier;
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd;
        long size;
        this.A03 = c53717QYy;
        Context context = this.A00;
        Uri uriNormalizeScheme = c53717QYy.A05.normalizeScheme();
        try {
            try {
                if (!TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
                    if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                        throw new Pbr(AbstractC10760Rg.A12("Unsupported URI scheme (", uriNormalizeScheme.getScheme(), "). Only ", "android.resource", " is supported."), null, 1004);
                    }
                    path = uriNormalizeScheme.getPath();
                    AbstractC116205dI.A01(path);
                    if (path.startsWith("/")) {
                        path = path.substring(1);
                    }
                    String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
                    if (packageName.equals(context.getPackageName())) {
                        resourcesForApplication = context.getResources();
                    } else {
                        try {
                            resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                        } catch (PackageManager.NameNotFoundException e) {
                            throw new Pbr("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
                        }
                    }
                    if (!path.matches("\\d+")) {
                        identifier = RedexResourcesCompat.getIdentifier(resourcesForApplication, AbstractC10760Rg.A0k(packageName, ":", path), "raw", null);
                        if (identifier == 0) {
                            throw new Pbr("Resource not found.", null, 2005);
                        }
                    }
                    assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
                    if (assetFileDescriptorOpenRawResourceFd != null) {
                        throw new Pbr(AnonymousClass001.A0Z(uriNormalizeScheme, "Resource is compressed: ", AnonymousClass001.A0k()), null, 2000);
                    }
                    this.A02 = assetFileDescriptorOpenRawResourceFd;
                    long length = assetFileDescriptorOpenRawResourceFd.getLength();
                    FileInputStream fileInputStream = new FileInputStream(this.A02.getFileDescriptor());
                    this.A04 = fileInputStream;
                    if (length != -1) {
                        try {
                            if (c53717QYy.A03 > length) {
                                throw new Pbr(null, null, 2008);
                            }
                        } catch (Pbr e2) {
                            throw e2;
                        } catch (IOException e3) {
                            throw new Pbr(null, e3, 2000);
                        }
                    }
                    long startOffset = this.A02.getStartOffset();
                    long j = c53717QYy.A03;
                    long jSkip = fileInputStream.skip(j + startOffset) - startOffset;
                    if (jSkip != j) {
                        throw new Pbr(null, null, 2008);
                    }
                    if (length == -1) {
                        FileChannel channel = fileInputStream.getChannel();
                        if (channel.size() == 0) {
                            this.A01 = -1L;
                            size = -1;
                        } else {
                            size = channel.size() - channel.position();
                            this.A01 = size;
                            if (size < 0) {
                                throw new Pbr(null, null, 2008);
                            }
                        }
                    } else {
                        size = length - jSkip;
                        this.A01 = size;
                        if (size < 0) {
                            Pd1 pd1 = new Pd1();
                            pd1.reason = 2008;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            throw pd1;
                        }
                    }
                    long jMin = c53717QYy.A02;
                    if (jMin != -1) {
                        if (size != -1) {
                            jMin = Math.min(size, jMin);
                        }
                        this.A01 = jMin;
                        size = jMin;
                    }
                    this.A05 = true;
                    super.A00 = c53717QYy;
                    return jMin != -1 ? jMin : size;
                }
                resourcesForApplication = context.getResources();
                List<String> pathSegments = uriNormalizeScheme.getPathSegments();
                if (pathSegments.size() != 1) {
                    Pbr pbr = new Pbr(AbstractC10760Rg.A0V("rawresource:// URI must have exactly one path element, found ", pathSegments.size()), null);
                    pbr.reason = 2000;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw pbr;
                }
                path = (String) C18N.A0p(pathSegments);
                assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
                if (assetFileDescriptorOpenRawResourceFd != null) {
                }
            } catch (Resources.NotFoundException e4) {
                throw new Pbr(null, e4, 2005);
            }
            identifier = Integer.parseInt(path);
        } catch (NumberFormatException unused) {
            throw new Pbr("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() throws Throwable {
        boolean z;
        this.A03 = null;
        try {
            try {
                InputStream inputStream = this.A04;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.A04 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.A02;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        if (z) {
                            this.A05 = false;
                            super.A00 = null;
                        }
                    } finally {
                        th = th;
                        this.A02 = null;
                        if (!this.A05) {
                        }
                        this.A05 = false;
                        super.A00 = null;
                        throw th;
                    }
                } catch (IOException e) {
                    throw new Pbr(null, e, 2000);
                }
            } catch (Throwable th) {
                th = th;
                this.A04 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.A02;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.A02 = null;
                        if (!this.A05) {
                            throw th;
                        }
                    } catch (IOException e2) {
                        throw new Pbr(null, e2, 2000);
                    }
                } finally {
                    th = th;
                    this.A02 = null;
                    if (!this.A05) {
                    }
                    this.A05 = false;
                    super.A00 = null;
                    throw th;
                }
            }
        } catch (IOException e3) {
            throw new Pbr(null, e3, 2000);
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.A01;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = AbstractC50863Ofy.A09(j, i2);
            } catch (IOException e) {
                throw new Pbr(null, e, 2000);
            }
        }
        int i3 = this.A04.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.A01 != -1) {
                throw new Pbr("End of stream reached having not read sufficient data.", AbstractC50863Ofy.A0c(), 2000);
            }
            return -1;
        }
        long j2 = this.A01;
        if (j2 != -1) {
            this.A01 = j2 - i3;
        }
        return i3;
    }
}
