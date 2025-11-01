package p000X;

import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.stash.core.FileStash;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NFB {
    public FileStash A00;
    public final OL5 A04 = new OL5();
    public final C273418w A01 = AbstractC93734aB.A0W();
    public final C273418w A02 = C273318u.A00(98420);
    public final C273418w A03 = C273518x.A00(67578);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.NFB) */
    public static final synchronized FileStash A00(NFB nfb) {
        FileStash fileStashA00;
        synchronized (nfb) {
            fileStashA00 = nfb.A00;
            if (fileStashA00 == null) {
                fileStashA00 = C45O.A00((C50722Lj) C273418w.A0D(nfb.A03), C45O.A04(null, 2049138619), 2049138619);
                nfb.A00 = fileStashA00;
            }
        }
        return fileStashA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00ad A[Catch: IOException -> 0x00b1, TRY_LEAVE, TryCatch #6 {IOException -> 0x00b1, blocks: (B:106:0x00a8, B:108:0x00ad), top: B:126:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A01(String str) throws Throwable {
        ImmutableList immutableListM410of;
        AutoCloseable autoCloseable;
        Throwable th;
        InputStream inputStream;
        if (str != null && str.length() != 0) {
            synchronized (this) {
                OL5 ol5 = this.A04;
                immutableListM410of = ol5.get(str);
                if (immutableListM410of == null) {
                    C1BN.A09();
                    InputStream inputStream2 = null;
                    FileStash fileStashA00 = A00(this);
                    immutableListM410of = ImmutableList.m410of();
                    try {
                        try {
                            inputStream = fileStashA00.read(str);
                            try {
                            } catch (Exception e) {
                                e = e;
                                autoCloseable = null;
                                inputStream2 = inputStream;
                                try {
                                    C18960nH.A0M("getLyricsDataFromFile", "Exception reading data from lyrics file %s", e, fileStashA00.getFilePath(str).getPath());
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    if (autoCloseable != null) {
                                        autoCloseable.close();
                                    }
                                    if (immutableListM410of != null) {
                                    }
                                    return null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (IOException e2) {
                                            C18960nH.A0M("getLyricsDataFromFile", "Exception closing lyrics file %s", e2, fileStashA00.getFilePath(str).getPath());
                                            throw th;
                                        }
                                    }
                                    if (autoCloseable != null) {
                                        throw th;
                                    }
                                    autoCloseable.close();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                autoCloseable = null;
                                inputStream2 = inputStream;
                                if (inputStream2 != null) {
                                }
                                if (autoCloseable != null) {
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            autoCloseable = null;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (IOException e4) {
                        C18960nH.A0M("getLyricsDataFromFile", "Exception closing lyrics file %s", e4, fileStashA00.getFilePath(str).getPath());
                    }
                    if (inputStream == null) {
                        throw AnonymousClass001.A0H("FileStash.read() failed:");
                    }
                    AbstractC78133k5 abstractC78133k5A0I = ((C37991kY) C273418w.A0D(this.A02)).A09().A0I(inputStream);
                    Iterator itA1H = abstractC78133k5A0I.A1H(MusicLyricsLineModel.class);
                    C1C4 c1c4Builder = ImmutableList.builder();
                    while (itA1H.hasNext()) {
                        c1c4Builder.add(itA1H.next());
                    }
                    immutableListM410of = c1c4Builder.build();
                    inputStream.close();
                    abstractC78133k5A0I.close();
                    if (immutableListM410of != null) {
                        synchronized (this) {
                            ol5.put(str, immutableListM410of);
                            ol5.get(str);
                        }
                    }
                }
            }
            return immutableListM410of;
        }
        return null;
    }
}
