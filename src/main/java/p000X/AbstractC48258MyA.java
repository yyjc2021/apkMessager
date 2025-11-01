package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.imagetovideo.model.VideoConversionConfiguration;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* renamed from: X.MyA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48258MyA {
    public Future A00 = null;

    public File A00(MediaResource mediaResource, String str) throws C52309PkO {
        L9Q l9qA02;
        File fileA01;
        try {
            if (this instanceof C46233LuR) {
                C46233LuR c46233LuR = (C46233LuR) this;
                Uri uri = mediaResource.A0G;
                Preconditions.checkNotNull(uri);
                C49334NmJ c49334NmJ = c46233LuR.A02;
                l9qA02 = ((L9O) c49334NmJ.A03.get()).A02(uri, C0RG.A00);
                try {
                    File file = l9qA02.A00;
                    fileA01 = c49334NmJ.A02.A01("media_upload", C5VT.A0U == mediaResource.A0P ? ".3gp" : C49334NmJ.A01(((QNJ) c49334NmJ.A0D.get()).A00(file)));
                    ImmutableList immutableListA00 = C49334NmJ.A00(c49334NmJ, mediaResource);
                    C5fG c5fG = (C5fG) c49334NmJ.A08.get();
                    FbUserSession fbUserSession = c49334NmJ.A01;
                    AbstractC50878OgF abstractC50878OgFA01 = c5fG.A01(fbUserSession, mediaResource);
                    new RectF(0.0f, 0.0f, 1.0f, 1.0f);
                    C24750yX.A0C(ImmutableList.m410of());
                    C24750yX.A0G(abstractC50878OgFA01, 0);
                    RectF rectF = mediaResource.A0C;
                    if (rectF == null) {
                        rectF = MediaResource.A1G;
                    }
                    int i = mediaResource.A02;
                    int i2 = mediaResource.A01;
                    N0D n0d = new N0D(c49334NmJ, mediaResource);
                    Op0 op0 = mediaResource.A17 ? Op0.A02 : Op0.A03;
                    boolean z = mediaResource.A18;
                    C24750yX.A0G(immutableListA00, 0);
                    ListenableFuture listenableFutureA00 = ((C53519QMg) c49334NmJ.A0E.get()).A00(fbUserSession, new QL5(rectF, null, n0d, abstractC50878OgFA01, op0, immutableListA00, file, fileA01, 0.0f, i2, 0, i, false, c46233LuR.A00, c46233LuR.A01, z));
                    ((AbstractC48258MyA) c46233LuR).A00 = listenableFutureA00;
                    N1V n1v = c49334NmJ.A0G;
                    n1v.A01(str, listenableFutureA00);
                    while (true) {
                        try {
                            try {
                                ((AbstractC48258MyA) c46233LuR).A00.get(50L, TimeUnit.MILLISECONDS);
                                break;
                            } catch (InterruptedException e) {
                                AnonymousClass001.A16();
                                throw new C52309PkO(e);
                            } catch (TimeoutException unused) {
                                n1v.A00(str);
                            }
                        } catch (ExecutionException e2) {
                            e = e2;
                            Throwable cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            throw new C52309PkO(e);
                        }
                    }
                    C18N.A14(c49334NmJ.A0A).execute(new ODZ(Uri.fromFile(fileA01), c49334NmJ, mediaResource));
                    l9qA02.A00();
                    return fileA01;
                } catch (Throwable th) {
                    th = th;
                    Throwables.propagateIfPossible(th, Exception.class);
                    ((C117295fK) c49334NmJ.A07.get()).A0G(mediaResource, th, 1, false);
                    Throwables.propagate(th);
                    throw C0RU.createAndThrow();
                }
            }
            if (this instanceof C46232LuQ) {
                C46232LuQ c46232LuQ = (C46232LuQ) this;
                Uri uri2 = mediaResource.A0G;
                Preconditions.checkNotNull(uri2);
                C49334NmJ c49334NmJ2 = c46232LuQ.A00;
                l9qA02 = ((L9O) c49334NmJ2.A03.get()).A02(uri2, C0RG.A00);
                try {
                    File file2 = l9qA02.A00;
                    fileA01 = c49334NmJ2.A02.A01("media_upload", C49334NmJ.A01(((QNJ) c49334NmJ2.A0D.get()).A00(file2)));
                    int i3 = mediaResource.A02;
                    int i4 = mediaResource.A01;
                    N0D n0d2 = new N0D(c49334NmJ2, mediaResource);
                    boolean z2 = mediaResource.A18;
                    MVH mvh = new MVH();
                    if (i3 != -1 && i3 < 0) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    if (i4 != -2 && i4 < 0) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    mvh.A03 = file2;
                    mvh.A04 = fileA01;
                    mvh.A01 = i3;
                    mvh.A00 = i4;
                    mvh.A02 = n0d2;
                    mvh.A05 = z2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c49334NmJ2.A0F.get();
                    FbUserSession fbUserSession2 = c49334NmJ2.A01;
                    C24750yX.A0G(fbUserSession2, 0);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    new Thread(new RU1(fbUserSession2, mvh, settableFutureA0f), "Video Trimmer").start();
                    ((AbstractC48258MyA) c46232LuQ).A00 = settableFutureA0f;
                    N1V n1v2 = c49334NmJ2.A0G;
                    n1v2.A01(str, settableFutureA0f);
                    while (true) {
                        try {
                            try {
                                try {
                                    ((AbstractC48258MyA) c46232LuQ).A00.get(50L, TimeUnit.MILLISECONDS);
                                    break;
                                } catch (ExecutionException e3) {
                                    e = e3;
                                    Throwable cause2 = e.getCause();
                                    if (cause2 != null) {
                                        e = cause2;
                                    }
                                    throw new C52309PkO(e);
                                }
                            } catch (TimeoutException unused2) {
                                n1v2.A00(str);
                            }
                        } catch (InterruptedException e4) {
                            AnonymousClass001.A16();
                            throw new C52309PkO(e4);
                        }
                    }
                    l9qA02.A00();
                    return fileA01;
                } catch (Throwable th2) {
                    th = th2;
                    Throwables.propagateIfPossible(th, Exception.class);
                    Throwables.propagate(th);
                    throw C0RU.createAndThrow();
                }
            }
            C46231LuP c46231LuP = (C46231LuP) this;
            AnimatedMediaPreprocessData animatedMediaPreprocessData = mediaResource.A0N;
            if (animatedMediaPreprocessData == null) {
                throw AnonymousClass001.A0P("Animated media preprocess data is required but was null");
            }
            String str2 = animatedMediaPreprocessData.A06;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Input local media URI is required but was null");
            }
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused3) {
            }
            Preconditions.checkNotNull(uriA04);
            C49334NmJ c49334NmJ3 = c46231LuP.A00;
            l9qA02 = ((L9O) c49334NmJ3.A03.get()).A02(uriA04, C0RG.A00);
            try {
                File file3 = l9qA02.A00;
                fileA01 = c49334NmJ3.A02.A01("media_upload", c49334NmJ3.A0H.booleanValue() ? ".mp4" : "mp4");
                N0D n0d3 = new N0D(c49334NmJ3, mediaResource);
                ImmutableList immutableListA002 = C49334NmJ.A00(c49334NmJ3, mediaResource);
                VideoConversionConfiguration videoConversionConfiguration = null;
                RectF rectF2 = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
                C24750yX.A0C(ImmutableList.m410of());
                C0M4 c0m4 = c49334NmJ3.A09;
                C47761Mnl c47761Mnl = (C47761Mnl) c0m4.get();
                FbUserSession fbUserSession3 = c49334NmJ3.A01;
                RectF rectF3 = AbstractC50878OgF.A01;
                C0M4 c0m42 = c47761Mnl.A00;
                C44837L7u c44837L7u = new C44837L7u(C18N.A08(AbstractC36438HSt.A0l(c0m42), 36593529385125454L), C18N.A08(AbstractC36438HSt.A0l(c0m42), 36593529384994380L) * 1024, C18N.A08(AbstractC36438HSt.A0l(c0m42), 36593529385059917L), 10);
                Op0 op02 = mediaResource.A17 ? Op0.A02 : Op0.A03;
                C24750yX.A0G(immutableListA002, 0);
                if (C5VN.A05(mediaResource)) {
                    int iA08 = C18N.A08(AbstractC36438HSt.A0l(((C47761Mnl) c0m4.get()).A00), 36593529385059917L);
                    c0m4.get();
                    videoConversionConfiguration = new VideoConversionConfiguration(0, 7000, iA08, 1280, null);
                }
                ListenableFuture listenableFutureA002 = ((C53519QMg) c49334NmJ3.A0E.get()).A00(fbUserSession3, new QL5(rectF2, videoConversionConfiguration, n0d3, c44837L7u, op02, immutableListA002, file3, fileA01, 0.0f, -2, 0, -1, false, false, false, true));
                ((AbstractC48258MyA) c46231LuP).A00 = listenableFutureA002;
                N1V n1v3 = c49334NmJ3.A0G;
                n1v3.A01(str, listenableFutureA002);
                while (true) {
                    try {
                        ((AbstractC48258MyA) c46231LuP).A00.get(50L, TimeUnit.MILLISECONDS);
                        break;
                    } catch (InterruptedException e5) {
                        AnonymousClass001.A16();
                        throw new C52309PkO(e5);
                    } catch (ExecutionException e6) {
                        e = e6;
                        Throwable cause3 = e.getCause();
                        if (cause3 != null) {
                            e = cause3;
                        }
                        throw new C52309PkO(e);
                    } catch (TimeoutException unused4) {
                        n1v3.A00(str);
                    }
                }
                l9qA02.A00();
                return fileA01;
            } catch (Throwable th3) {
                th = th3;
                Throwables.propagateIfPossible(th, Exception.class);
                ((C117295fK) c49334NmJ3.A07.get()).A0G(mediaResource, th, 1, false);
                Throwables.propagate(th);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th4) {
            l9qA02.A00();
            throw th4;
        }
    }
}
