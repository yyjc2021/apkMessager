package p000X;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes10.dex */
public final class Ot5 extends AbstractC50940OhM {
    public ContentResolver A00;
    public long A01;
    public AssetFileDescriptor A02;
    public Uri A03;
    public FileInputStream A04;
    public boolean A05;

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long jPosition;
        try {
            Uri uriNormalizeScheme = c6ob.A06.normalizeScheme();
            this.A03 = uriNormalizeScheme;
            A04(c6ob);
            if (AbstractC57752iI.A00(uriNormalizeScheme.getScheme(), "content")) {
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.A00.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundleA0G);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.A00.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.A02 = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new C51429OtC(AbstractC50865Og0.A0e(uriNormalizeScheme, "Could not open file descriptor for: ", AnonymousClass001.A0k()), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.A04 = fileInputStream;
            if (length != -1 && c6ob.A04 > length) {
                throw new C51429OtC(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long j = c6ob.A04;
            long jSkip = fileInputStream.skip(j + startOffset) - startOffset;
            if (jSkip != j) {
                throw new C51429OtC(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.A01 = -1L;
                    jPosition = -1;
                } else {
                    jPosition = size - channel.position();
                    this.A01 = jPosition;
                    if (jPosition < 0) {
                        throw new C51429OtC(null, 2008);
                    }
                }
            } else {
                jPosition = length - jSkip;
                this.A01 = jPosition;
                if (jPosition < 0) {
                    throw new C51429OtC(null, 2008);
                }
            }
            long jMin = c6ob.A03;
            if (jMin != -1) {
                if (jPosition != -1) {
                    jMin = Math.min(jPosition, jMin);
                }
                this.A01 = jMin;
            }
            this.A05 = true;
            A05(c6ob);
            return jMin == -1 ? this.A01 : jMin;
        } catch (C51429OtC e) {
            throw e;
        } catch (IOException e2) {
            throw new C51429OtC(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() throws Throwable {
        boolean z;
        this.A03 = null;
        try {
            try {
                FileInputStream fileInputStream = this.A04;
                if (fileInputStream != null) {
                    fileInputStream.close();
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
                        throw new C51429OtC(e, 2000);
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
                throw new C51429OtC(e2, 2000);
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
                throw new C51429OtC(e3, 2000);
            }
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.A01;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = AbstractC50863Ofy.A09(j, i2);
                } catch (IOException e) {
                    throw new C51429OtC(e, 2000);
                }
            }
            int i3 = this.A04.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.A01;
                if (j2 != -1) {
                    this.A01 = j2 - i3;
                }
                A03(i3);
                return i3;
            }
        }
        return -1;
    }
}
