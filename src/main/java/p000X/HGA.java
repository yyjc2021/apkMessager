package p000X;

import com.facebook.ipc.media.data.MimeType;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGA implements Callable {
    public final LocalMediaLoaderParams A00;
    public final /* synthetic */ C34698Gdq A01;

    public HGA(C34698Gdq c34698Gdq, LocalMediaLoaderParams localMediaLoaderParams) {
        this.A01 = c34698Gdq;
        this.A00 = localMediaLoaderParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[LOOP:3: B:33:0x0091->B:101:?, LOOP_START, PHI: r4
      0x0091: PHI (r4v7 com.facebook.ui.media.attachments.model.MediaResource) = 
      (r4v2 com.facebook.ui.media.attachments.model.MediaResource)
      (r4v9 com.facebook.ui.media.attachments.model.MediaResource)
     binds: [B:32:0x008f, B:101:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x003f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        C40631JLz c40631JLz;
        C34698Gdq c34698Gdq = this.A01;
        LocalMediaLoaderParams localMediaLoaderParams = this.A00;
        InterfaceC76673fl interfaceC76673fl = c34698Gdq.A05;
        FdF fdF = (FdF) AbstractC272018e.A09(interfaceC76673fl, 100937);
        FdF fdF2 = (FdF) AbstractC272018e.A09(interfaceC76673fl, 100938);
        Iterator itA00 = fdF.A00(localMediaLoaderParams);
        Iterator itA002 = fdF2.A00(localMediaLoaderParams);
        ImmutableList.Builder builder = ImmutableList.builder();
        long jA0D = C18P.A0D(c34698Gdq.A01);
        MediaResource mediaResourceA0q = null;
        MediaResource mediaResource = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        loop0: while (true) {
            if (itA00.hasNext() || itA002.hasNext()) {
                while (i < localMediaLoaderParams.A00) {
                    while (mediaResourceA0q == null && itA00.hasNext()) {
                        mediaResourceA0q = AbstractC93734aB.A0q(itA00);
                        if (mediaResourceA0q != null) {
                            if ((localMediaLoaderParams.A05 || MimeType.A03.toString().equals(mediaResourceA0q.A0y)) && (localMediaLoaderParams.A04 || !MimeType.A03.toString().equals(mediaResourceA0q.A0y))) {
                                long j = localMediaLoaderParams.A01;
                                if (j != -1) {
                                    long j2 = mediaResourceA0q.A06;
                                    if (j2 == -1 || jA0D - j2 > j) {
                                        mediaResourceA0q = null;
                                        z = true;
                                    }
                                }
                                if (mediaResource == null) {
                                    while (true) {
                                        if (!itA002.hasNext()) {
                                            break;
                                        }
                                        mediaResource = (MediaResource) itA002.next();
                                        if (mediaResource != null) {
                                            long j3 = localMediaLoaderParams.A01;
                                            if (j3 != -1) {
                                                long j4 = mediaResource.A06;
                                                if (j4 == -1 || jA0D - j4 > j3) {
                                                    mediaResource = null;
                                                    z2 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (z || !z2) {
                                    long j5 = mediaResourceA0q != null ? 0L : mediaResourceA0q.A06;
                                    long j6 = mediaResource != null ? mediaResource.A06 : 0L;
                                    if (mediaResourceA0q != null || j5 < j6) {
                                        if (mediaResource != null && j6 >= j5) {
                                            i++;
                                            builder.add((Object) mediaResource);
                                            mediaResource = null;
                                        }
                                        if (mediaResourceA0q != null || mediaResource != null) {
                                        }
                                    } else {
                                        i++;
                                        builder.add((Object) mediaResourceA0q);
                                        mediaResourceA0q = null;
                                    }
                                    c40631JLz = c34698Gdq.A06;
                                    if (c40631JLz != null && Arrays.binarySearch(c40631JLz.A00, i) >= 0) {
                                        C18N.A14(c34698Gdq.A03).execute(new RunnableC36085HEb(ECI.A0F(interfaceC76673fl), c34698Gdq, localMediaLoaderParams, builder.build()));
                                    }
                                    if (mediaResourceA0q != null) {
                                    }
                                }
                            } else {
                                mediaResourceA0q = null;
                            }
                        }
                    }
                    if (mediaResource == null) {
                    }
                    if (z) {
                    }
                    if (mediaResourceA0q != null) {
                    }
                    if (mediaResource != null) {
                    }
                    if (mediaResourceA0q != null) {
                        if (mediaResource != null) {
                            i++;
                            builder.add((Object) mediaResource);
                            mediaResource = null;
                            c40631JLz = c34698Gdq.A06;
                            if (c40631JLz != null) {
                                C18N.A14(c34698Gdq.A03).execute(new RunnableC36085HEb(ECI.A0F(interfaceC76673fl), c34698Gdq, localMediaLoaderParams, builder.build()));
                            }
                        }
                    }
                    if (mediaResourceA0q != null) {
                    }
                }
            }
            try {
                if (itA00 instanceof Closeable) {
                    ((Closeable) itA00).close();
                }
            } catch (Exception e) {
                C18960nH.A0H("DirectLocalMediaLoader", "Failed to close iterator.", e);
            }
            try {
                if (itA002 instanceof Closeable) {
                    ((Closeable) itA002).close();
                }
            } catch (Exception e2) {
                C18960nH.A0H("DirectLocalMediaLoader", "Failed to close iterator.", e2);
            }
            return builder.build();
        }
    }
}
