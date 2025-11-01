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

/* renamed from: X.Ot6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51423Ot6 extends AbstractC50940OhM {
    public Context A00;
    public long A01;
    public AssetFileDescriptor A02;
    public C6OB A03;
    public InputStream A04;
    public boolean A05;

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        C6OB c6ob = this.A03;
        if (c6ob != null) {
            return c6ob.A06;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015d  */
    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cf9(C6OB c6ob) throws Resources.NotFoundException, OlK, PackageManager.NameNotFoundException, NumberFormatException {
        String path;
        Resources resourcesForApplication;
        int identifier;
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd;
        long size;
        this.A03 = c6ob;
        A04(c6ob);
        Context context = this.A00;
        Uri uriNormalizeScheme = c6ob.A06.normalizeScheme();
        try {
            try {
                if (!TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
                    if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                        throw new C51430OtD(AbstractC10760Rg.A12("Unsupported URI scheme (", uriNormalizeScheme.getScheme(), "). Only ", "android.resource", " is supported."), null, 1004);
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
                            throw new C51430OtD("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
                        }
                    }
                    if (!path.matches("\\d+")) {
                        identifier = RedexResourcesCompat.getIdentifier(resourcesForApplication, AbstractC10760Rg.A0k(packageName, ":", path), "raw", null);
                        if (identifier == 0) {
                            throw new C51430OtD("Resource not found.", null, 2005);
                        }
                    }
                    assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
                    if (assetFileDescriptorOpenRawResourceFd != null) {
                        throw new C51430OtD(AnonymousClass001.A0Z(uriNormalizeScheme, "Resource is compressed: ", AnonymousClass001.A0k()), null, 2000);
                    }
                    this.A02 = assetFileDescriptorOpenRawResourceFd;
                    long length = assetFileDescriptorOpenRawResourceFd.getLength();
                    FileInputStream fileInputStream = new FileInputStream(this.A02.getFileDescriptor());
                    this.A04 = fileInputStream;
                    if (length != -1) {
                        try {
                            if (c6ob.A04 > length) {
                                throw new C51430OtD(null, null, 2008);
                            }
                        } catch (C51430OtD e2) {
                            throw e2;
                        } catch (IOException e3) {
                            throw new C51430OtD(null, e3, 2000);
                        }
                    }
                    long startOffset = this.A02.getStartOffset();
                    long j = c6ob.A04;
                    long jSkip = fileInputStream.skip(j + startOffset) - startOffset;
                    if (jSkip != j) {
                        throw new C51430OtD(null, null, 2008);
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
                                throw new C51430OtD(null, null, 2008);
                            }
                        }
                    } else {
                        size = length - jSkip;
                        this.A01 = size;
                        if (size < 0) {
                            throw new OlK();
                        }
                    }
                    long jMin = c6ob.A03;
                    if (jMin != -1) {
                        if (size != -1) {
                            jMin = Math.min(size, jMin);
                        }
                        this.A01 = jMin;
                    }
                    this.A05 = true;
                    A05(c6ob);
                    return jMin != -1 ? jMin : this.A01;
                }
                resourcesForApplication = context.getResources();
                List<String> pathSegments = uriNormalizeScheme.getPathSegments();
                if (pathSegments.size() != 1) {
                    throw new C51430OtD(AbstractC10760Rg.A0V("rawresource:// URI must have exactly one path element, found ", pathSegments.size()), null, 2000);
                }
                path = (String) C18N.A0p(pathSegments);
                assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
                if (assetFileDescriptorOpenRawResourceFd != null) {
                }
            } catch (Resources.NotFoundException e4) {
                throw new C51430OtD(null, e4, 2005);
            }
            identifier = Integer.parseInt(path);
        } catch (NumberFormatException unused) {
            throw new C51430OtD("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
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
                            A02();
                        }
                    } catch (IOException e) {
                        throw new C51430OtD(null, e, 2000);
                    }
                } finally {
                    th = th;
                    this.A02 = null;
                    if (!this.A05) {
                    }
                    this.A05 = false;
                    A02();
                    throw th;
                }
            } catch (IOException e2) {
                throw new C51430OtD(null, e2, 2000);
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
                } finally {
                    th = th;
                    this.A02 = null;
                    if (!this.A05) {
                    }
                    this.A05 = false;
                    A02();
                    throw th;
                }
            } catch (IOException e3) {
                throw new C51430OtD(null, e3, 2000);
            }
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
                throw new C51430OtD(null, e, 2000);
            }
        }
        int i3 = this.A04.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.A01 != -1) {
                throw new C51430OtD("End of stream reached having not read sufficient data.", AbstractC50863Ofy.A0c(), 2000);
            }
            return -1;
        }
        long j2 = this.A01;
        if (j2 != -1) {
            this.A01 = j2 - i3;
        }
        A03(i3);
        return i3;
    }
}
