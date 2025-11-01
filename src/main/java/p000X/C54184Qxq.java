package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.util.SparseArray;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qxq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54184Qxq implements InterfaceC55594RlG {
    public Context A00;
    public QOA A01;
    public AbstractC52804Ptf A02;
    public C52898PvM A03;
    public Object A04;
    public Executor A05;
    public ThreadPoolExecutor A06;

    public static void A00(C54184Qxq c54184Qxq) {
        synchronized (c54184Qxq.A04) {
            c54184Qxq.A02 = null;
            ThreadPoolExecutor threadPoolExecutor = c54184Qxq.A06;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            c54184Qxq.A05 = null;
            c54184Qxq.A06 = null;
        }
    }

    @Override // p000X.InterfaceC55594RlG
    public void Bdt(AbstractC52804Ptf abstractC52804Ptf) {
        C06D.A03(abstractC52804Ptf, "LoaderCallback cannot be null");
        synchronized (this.A04) {
            this.A02 = abstractC52804Ptf;
        }
        synchronized (this.A04) {
            if (this.A02 != null) {
                Executor executor = this.A05;
                Executor executor2 = executor;
                if (executor == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC51037Oiw("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.A06 = threadPoolExecutor;
                    this.A05 = threadPoolExecutor;
                    executor2 = threadPoolExecutor;
                }
                executor2.execute(new Runnable() { // from class: X.RLC
                    public static final String __redex_internal_original_name = "FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0";

                    /* JADX WARN: Removed duplicated region for block: B:61:0x0194  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        boolean z;
                        C54184Qxq c54184Qxq = this.A00;
                        Object obj = c54184Qxq.A04;
                        synchronized (obj) {
                            if (c54184Qxq.A02 == null) {
                                return;
                            }
                            try {
                                try {
                                    C52420Pn1 c52420Pn1A00 = AbstractC53622QTs.A00(c54184Qxq.A00, c54184Qxq.A01);
                                    int i = c52420Pn1A00.A00;
                                    if (i != 0) {
                                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0i("fetchFonts failed (", ")", i));
                                    }
                                    C52630Pqc[] c52630PqcArr = c52420Pn1A00.A01;
                                    if (c52630PqcArr == null || c52630PqcArr.length == 0) {
                                        throw AnonymousClass001.A0T("fetchFonts failed (empty result)");
                                    }
                                    C52630Pqc c52630Pqc = c52630PqcArr[0];
                                    int i2 = c52630Pqc.A00;
                                    if (i2 == 2) {
                                        synchronized (obj) {
                                            try {
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    } else if (i2 == 0) {
                                        try {
                                            AbstractC11170Te.A02("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface", 1507662813);
                                            Context context = c54184Qxq.A00;
                                            Typeface typefaceA03 = AbstractC51271Op5.A00.A03(context, new C52630Pqc[]{c52630Pqc}, 0);
                                            MappedByteBuffer mappedByteBufferA01 = AbstractC53789QbI.A01(context, c52630Pqc.A03);
                                            if (mappedByteBufferA01 == null || typefaceA03 == null) {
                                                throw AnonymousClass001.A0T("Unable to open file.");
                                            }
                                            try {
                                                AbstractC11170Te.A02("EmojiCompat.MetadataRepo.create", -1072887060);
                                                ByteBuffer byteBufferDuplicate = mappedByteBufferA01.duplicate();
                                                byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
                                                byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
                                                int i3 = byteBufferDuplicate.getShort() & 65535;
                                                if (i3 > 100) {
                                                    throw AnonymousClass001.A0H("Cannot read metadata.");
                                                }
                                                byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 >= i3) {
                                                        break;
                                                    }
                                                    int i5 = byteBufferDuplicate.getInt();
                                                    byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
                                                    long j = byteBufferDuplicate.getInt() & KeyPairVersion.UINT32MAX;
                                                    byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
                                                    if (1835365473 == i5) {
                                                        AbstractC50864Ofz.A1U(byteBufferDuplicate, (int) (j - byteBufferDuplicate.position()));
                                                        byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
                                                        long j2 = byteBufferDuplicate.getInt() & KeyPairVersion.UINT32MAX;
                                                        for (int i6 = 0; i6 < j2; i6++) {
                                                            int i7 = byteBufferDuplicate.getInt();
                                                            long j3 = byteBufferDuplicate.getInt() & KeyPairVersion.UINT32MAX;
                                                            byteBufferDuplicate.getInt();
                                                            if (1164798569 == i7 || 1701669481 == i7) {
                                                                byteBufferDuplicate.position((int) (j3 + j));
                                                                C51405Osc c51405Osc = new C51405Osc();
                                                                byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                                                                int i8 = byteBufferDuplicate.getInt(byteBufferDuplicate.position()) + byteBufferDuplicate.position();
                                                                c51405Osc.A04 = byteBufferDuplicate;
                                                                c51405Osc.A00 = i8;
                                                                int i9 = i8 - byteBufferDuplicate.getInt(i8);
                                                                c51405Osc.A02 = i9;
                                                                c51405Osc.A01 = c51405Osc.A04.getShort(i9);
                                                                C52573Ppg c52573Ppg = new C52573Ppg();
                                                                c52573Ppg.A00 = typefaceA03;
                                                                c52573Ppg.A02 = c51405Osc;
                                                                QN6 qn6 = new QN6();
                                                                qn6.A00 = new SparseArray(1024);
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c52573Ppg.A01 = qn6;
                                                                int iA02 = c51405Osc.A02(6);
                                                                c52573Ppg.A03 = new char[(iA02 != 0 ? AbstractC53895QiB.A00(c51405Osc, iA02) : 0) * 2];
                                                                int iA022 = c51405Osc.A02(6);
                                                                if (iA022 != 0) {
                                                                    int iA00 = AbstractC53895QiB.A00(c51405Osc, iA022);
                                                                    for (int i10 = 0; i10 < iA00; i10++) {
                                                                        C53700QYb c53700QYb = new C53700QYb();
                                                                        c53700QYb.A02 = 0;
                                                                        c53700QYb.A01 = c52573Ppg;
                                                                        c53700QYb.A00 = i10;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        C51404Osb c51404OsbA00 = C53700QYb.A00(c53700QYb);
                                                                        int iA023 = c51404OsbA00.A02(4);
                                                                        Character.toChars(iA023 != 0 ? c51404OsbA00.A04.getInt(iA023 + c51404OsbA00.A00) : 0, c52573Ppg.A03, i10 * 2);
                                                                        C51404Osb c51404OsbA002 = C53700QYb.A00(c53700QYb);
                                                                        int iA024 = c51404OsbA002.A02(16);
                                                                        if (iA024 != 0) {
                                                                            z = AbstractC53895QiB.A00(c51404OsbA002, iA024) > 0;
                                                                        }
                                                                        C06D.A05(z, "invalid metadata codepoint length");
                                                                        QN6 qn62 = c52573Ppg.A01;
                                                                        C51404Osb c51404OsbA003 = C53700QYb.A00(c53700QYb);
                                                                        int iA025 = c51404OsbA003.A02(16);
                                                                        qn62.A00(c53700QYb, 0, (iA025 != 0 ? AbstractC53895QiB.A00(c51404OsbA003, iA025) : 0) - 1);
                                                                    }
                                                                }
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                AbstractC11170Te.A00(-1809553841);
                                                                AbstractC11170Te.A00(-802500232);
                                                                synchronized (obj) {
                                                                    try {
                                                                        AbstractC52804Ptf abstractC52804Ptf2 = c54184Qxq.A02;
                                                                        if (abstractC52804Ptf2 != null) {
                                                                            abstractC52804Ptf2.A02(c52573Ppg);
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        throw th2;
                                                                    }
                                                                }
                                                                C54184Qxq.A00(c54184Qxq);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        i4++;
                                                    }
                                                }
                                                throw AnonymousClass001.A0H("Cannot read metadata.");
                                            } catch (Throwable th3) {
                                                AbstractC11170Te.A00(-1498751279);
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            AbstractC11170Te.A00(849995101);
                                            throw th4;
                                        }
                                    }
                                    throw AnonymousClass001.A0T(AbstractC10760Rg.A0i("fetchFonts result is not OK. (", ")", i2));
                                } catch (Throwable th5) {
                                    synchronized (obj) {
                                        AbstractC52804Ptf abstractC52804Ptf3 = c54184Qxq.A02;
                                        if (abstractC52804Ptf3 != null) {
                                            abstractC52804Ptf3.A01(th5);
                                        }
                                        C54184Qxq.A00(c54184Qxq);
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException e) {
                            }
                        }
                    }
                });
            }
        }
    }
}
