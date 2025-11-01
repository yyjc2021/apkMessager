package p000X;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class R6F implements InterfaceC55910RsC, InterfaceC56016RuM {
    public QjH A00;
    public R6I A01;
    public InterfaceC55864RrI A02;
    public C53541QNg A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final QYK A07;
    public final File A08;
    public final int A09;
    public volatile InterfaceC55992Rtt A0A;

    public R6F(QYK qyk, File file, Integer num, Integer num2, Integer num3, int i) {
        AnonymousClass066.A00(num3);
        int iIntValue = num3.intValue();
        AnonymousClass066.A00(num);
        int iIntValue2 = num.intValue();
        AnonymousClass066.A00(num2);
        int iIntValue3 = num2.intValue();
        AnonymousClass066.A00(qyk);
        this.A06 = iIntValue;
        this.A04 = iIntValue2;
        this.A05 = iIntValue3;
        this.A07 = qyk;
        this.A08 = file;
        this.A09 = i;
    }

    private void A00() {
        R6I r6i;
        if (this.A0A == null || (r6i = this.A01) == null) {
            return;
        }
        this.A00.A04(r6i);
        this.A01 = null;
    }

    public void A01(final InterfaceC55864RrI interfaceC55864RrI) {
        if (this.A0A == null) {
            interfaceC55864RrI.C3K(AnonymousClass001.A0P("GlContext is null during takePhoto()"));
        } else {
            this.A00.A00.post(new Runnable() { // from class: X.RQp
                public static final String __redex_internal_original_name = "GlPhotoOutput$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A02(interfaceC55864RrI);
                }
            });
        }
    }

    public void A02(InterfaceC55864RrI interfaceC55864RrI) {
        if (this.A0A == null) {
            interfaceC55864RrI.C3K(AnonymousClass001.A0P("GlContext is null during takePhotoSync()"));
            return;
        }
        if (this.A02 != null) {
            interfaceC55864RrI.C3K(AnonymousClass001.A0P("Capture already in progress"));
            return;
        }
        this.A02 = interfaceC55864RrI;
        if (this.A0A == null || this.A01 != null) {
            return;
        }
        R6I r6i = new R6I(this.A07, new C51793P2y(), new C51788P2t());
        this.A01 = r6i;
        r6i.A02(this.A06, this.A04, this.A05);
        R6I r6i2 = this.A01;
        r6i2.A02 = true;
        this.A00.A03(r6i2);
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        this.A0A = interfaceC55992Rtt;
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        A00();
        this.A02 = null;
        this.A0A = null;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ int Af8() {
        return 0;
    }

    @Override // p000X.InterfaceC56016RuM
    public Object Awo() {
        return this;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ int B3k() {
        return 0;
    }

    @Override // p000X.InterfaceC56016RuM
    public int B3q() {
        return this.A09;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        this.A00 = qjH;
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean BWu(InterfaceC55999Ru2 interfaceC55999Ru2) {
        return this.A01 != null;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ boolean BZi() {
        return false;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ boolean Bc8() {
        return false;
    }

    @Override // p000X.InterfaceC56016RuM
    public Exception Bi2() {
        R6I r6i = this.A01;
        if (r6i != null) {
            return r6i.Bi2();
        }
        return null;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ void CxS(int i) {
    }

    @Override // p000X.InterfaceC56016RuM
    public void D21(C53541QNg c53541QNg) {
        this.A03 = c53541QNg;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ void D5D(int i) {
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DId(InterfaceC55999Ru2 interfaceC55999Ru2) {
        R6I r6i = this.A01;
        if (r6i != null) {
            return r6i.DIe(interfaceC55999Ru2, r6i.A01);
        }
        throw AnonymousClass001.A0P("FrameBuffer is null");
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DIe(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj) {
        R6I r6i = this.A01;
        if (r6i != null) {
            return r6i.DIe(interfaceC55999Ru2, abstractC54072Qnj);
        }
        throw AnonymousClass001.A0P("FrameBuffer is null");
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ C53554QNu DIf(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj, Long l) {
        return DId(interfaceC55999Ru2);
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean contains(Object obj) {
        return this == obj;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC56016RuM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void swapBuffers() throws Throwable {
        R6I r6i;
        BufferedOutputStream bufferedOutputStream;
        R6I r6i2 = this.A01;
        if (r6i2 != null) {
            C53541QNg c53541QNg = this.A03;
            if (c53541QNg != null) {
                InterfaceC55974Rta interfaceC55974Rta = r6i2.A00;
                AnonymousClass066.A00(interfaceC55974Rta);
                int width = interfaceC55974Rta.getWidth();
                InterfaceC55974Rta interfaceC55974Rta2 = this.A01.A00;
                AnonymousClass066.A00(interfaceC55974Rta2);
                c53541QNg.A00(width, interfaceC55974Rta2.getHeight());
            }
            this.A01.swapBuffers();
            if (this.A0A == null || (r6i = this.A01) == null || this.A02 == null) {
                throw new RuntimeException();
            }
            C53554QNu c53554QNu = r6i.A0A.A05;
            AnonymousClass066.A00(c53554QNu);
            Exception excBi2 = this.A01.Bi2();
            FileOutputStream fileOutputStream = null;
            if (excBi2 != null) {
                this.A02.C3K(excBi2);
            } else {
                int i = c53554QNu.A01;
                int i2 = c53554QNu.A00;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * 4 * i2);
                OutputStream outputStream = null;
                FileOutputStream fileOutputStreamA0b = null;
                GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, byteBufferAllocateDirect);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                AbstractC83773um.A00(bitmapCreateBitmap, "Cannot create bitmap");
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                long j = this.A01.A0A.A03;
                this.A02.Bry(bitmapCreateBitmap, j);
                File file = this.A08;
                try {
                    if (file != null) {
                        try {
                            fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
                            try {
                                bufferedOutputStream = new BufferedOutputStream(fileOutputStreamA0b);
                            } catch (IOException e) {
                                e = e;
                                bufferedOutputStream = null;
                            } catch (Throwable th) {
                                th = th;
                                outputStream = null;
                                fileOutputStream = fileOutputStreamA0b;
                                A00();
                                if (fileOutputStream != null) {
                                }
                                if (outputStream != null) {
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStreamA0b = null;
                            bufferedOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = null;
                            A00();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (outputStream != null) {
                                throw th;
                            }
                            try {
                                outputStream.close();
                                throw th;
                            } catch (IOException unused2) {
                                throw th;
                            }
                        }
                        try {
                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 95, bufferedOutputStream);
                            bufferedOutputStream.flush();
                            A00();
                            try {
                                fileOutputStreamA0b.close();
                            } catch (IOException unused3) {
                            }
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused4) {
                            }
                            this.A02.CJs(file, j);
                        } catch (IOException e3) {
                            e = e3;
                            this.A02.C3K(e);
                            this.A02 = null;
                            A00();
                            if (fileOutputStreamA0b != null) {
                                try {
                                    fileOutputStreamA0b.close();
                                } catch (IOException unused5) {
                                }
                            }
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                    return;
                                } catch (IOException unused6) {
                                    return;
                                }
                            }
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            this.A02 = null;
        }
    }
}
