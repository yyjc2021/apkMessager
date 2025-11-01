package p000X;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* renamed from: X.2w6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64512w6 implements InterfaceC88784By {
    public final C2EG A00;
    public final Executor A01;

    @NeverInline
    public AbstractC64512w6(C2EG c2eg, Executor executor) {
        this.A01 = executor;
        this.A00 = c2eg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00d0: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:32:0x00d5, block:B:30:0x00d0 */
    public C2CF A00(C2CD c2cd) throws Resources.NotFoundException, IOException {
        AssetFileDescriptor assetFileDescriptor;
        InputStream inputStreamOpen;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        int length;
        C32Z c32z;
        if (this instanceof C32X) {
            C24750yX.A0G(c2cd, 0);
            return A01(new FileInputStream(c2cd.A02().toString()), (int) c2cd.A02().length());
        }
        if (this instanceof C64602wH) {
            C64602wH c64602wH = (C64602wH) this;
            C24750yX.A0G(c2cd, 0);
            InputStream inputStreamOpenInputStream = c64602wH.A00.openInputStream(c2cd.A05);
            if (inputStreamOpenInputStream != null) {
                return c64602wH.A01(inputStreamOpenInputStream, -1);
            }
            throw AnonymousClass001.A0P("ContentResolver returned null InputStream");
        }
        try {
            if (this instanceof C32Z) {
                c32z = (C32Z) this;
                C24750yX.A0G(c2cd, 0);
                Resources resources = c32z.A00;
                Uri uri = c2cd.A05;
                String path = uri.getPath();
                if (path == null) {
                    throw AnonymousClass001.A0O();
                }
                String strSubstring = path.substring(1);
                C24750yX.A0C(strSubstring);
                inputStreamOpen = resources.openRawResource(Integer.parseInt(strSubstring));
                AssetFileDescriptor assetFileDescriptor2 = null;
                try {
                    Resources resources2 = c32z.A00;
                    String path2 = uri.getPath();
                    if (path2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String strSubstring2 = path2.substring(1);
                    C24750yX.A0C(strSubstring2);
                    assetFileDescriptorOpenFd = resources2.openRawResourceFd(Integer.parseInt(strSubstring2));
                    length = (int) assetFileDescriptorOpenFd.getLength();
                    c32z = c32z;
                } catch (Resources.NotFoundException | IOException unused) {
                    if (0 != 0) {
                        try {
                            assetFileDescriptor2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    length = -1;
                }
            } else {
                C32Y c32y = (C32Y) this;
                C24750yX.A0G(c2cd, 0);
                AssetManager assetManager = c32y.A00;
                Uri uri2 = c2cd.A05;
                String path3 = uri2.getPath();
                C24750yX.A0F(path3);
                String strSubstring3 = path3.substring(1);
                C24750yX.A0C(strSubstring3);
                inputStreamOpen = assetManager.open(strSubstring3, 2);
                AssetManager assetManager2 = c32y.A00;
                String path4 = uri2.getPath();
                C24750yX.A0F(path4);
                String strSubstring4 = path4.substring(1);
                C24750yX.A0C(strSubstring4);
                assetFileDescriptorOpenFd = assetManager2.openFd(strSubstring4);
                length = (int) assetFileDescriptorOpenFd.getLength();
                c32z = c32y;
            }
            try {
                assetFileDescriptorOpenFd.close();
            } catch (IOException unused3) {
            }
            return c32z.A01(inputStreamOpen, length);
        } catch (Throwable th) {
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    public C2CF A01(InputStream inputStream, int i) throws IOException {
        C2D2 c2d2A03;
        try {
            if (i <= 0) {
                C2EG c2eg = this.A00;
                C24750yX.A0G(inputStream, 0);
                C4GQ c4gq = c2eg.A01;
                C54172bG c54172bG = new C54172bG(c4gq, c4gq.A00[0]);
                try {
                    c2eg.A00.A00(inputStream, c54172bG);
                    C54292bT c54292bTA00 = c54172bG.A00();
                    c54172bG.close();
                    c2d2A03 = C2D2.A03(c54292bTA00);
                } catch (Throwable th) {
                    c54172bG.close();
                    throw th;
                }
            } else {
                c2d2A03 = C2D2.A03(this.A00.A00(inputStream, i));
            }
            C2CF c2cf = new C2CF(c2d2A03);
            C4FW.A00(inputStream);
            C2D2.A04(c2d2A03);
            return c2cf;
        } catch (Throwable th2) {
            C4FW.A00(inputStream);
            C2D2.A04(null);
            throw th2;
        }
    }

    public String A02() {
        return this instanceof C32X ? "LocalFileFetchProducer" : this instanceof C64602wH ? "QualifiedResourceFetchProducer" : this instanceof C32Z ? "LocalResourceFetchProducer" : "LocalAssetFetchProducer";
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        final InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        final C2CD c2cd = c46j.A07;
        c4Hb.CkD("local", "fetch");
        final String strA02 = A02();
        C46w c46w = new C46w(interfaceC877346o, c4Hb, interfaceC90394Jt, strA02) { // from class: X.54r
            public static final String __redex_internal_original_name = "LocalFetchProducer$1";

            @Override // p000X.C44O
            public /* bridge */ /* synthetic */ Object A05() throws Resources.NotFoundException, IOException {
                AbstractC64512w6 abstractC64512w6 = this;
                C2CF c2cfA00 = abstractC64512w6.A00(c2cd);
                if (c2cfA00 == null) {
                    InterfaceC90394Jt interfaceC90394Jt2 = interfaceC90394Jt;
                    C4Hb c4Hb2 = c4Hb;
                    interfaceC90394Jt2.Cbu(c4Hb2, abstractC64512w6.A02(), false);
                    c4Hb2.CkD("local", "fetch");
                    return null;
                }
                c2cfA00.A07();
                InterfaceC90394Jt interfaceC90394Jt3 = interfaceC90394Jt;
                C4Hb c4Hb3 = c4Hb;
                interfaceC90394Jt3.Cbu(c4Hb3, abstractC64512w6.A02(), true);
                c4Hb3.CkD("local", "fetch");
                C2CF.A03(c2cfA00);
                c4Hb3.Ck4("image_color_space", c2cfA00.A06);
                return c2cfA00;
            }

            @Override // p000X.C44O
            public /* bridge */ /* synthetic */ void A06(Object obj) {
                C2CF c2cf = (C2CF) obj;
                if (c2cf != null) {
                    c2cf.close();
                }
            }
        };
        c4Hb.A5V(new C64472w1(this, c46w, 0));
        this.A01.execute(c46w);
    }
}
