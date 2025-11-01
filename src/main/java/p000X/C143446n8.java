package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: X.6n8 */
/* loaded from: classes4.dex */
public final class C143446n8 implements CallerContextable {
    public static final String __redex_internal_original_name = "StickerAssetDownloader";
    public final C273418w A00 = C273518x.A00(65727);
    public final C273418w A01 = C273518x.A00(32972);
    public final C273418w A02 = C273518x.A00(65750);
    public final C273418w A03 = C273318u.A00(131144);
    public final C273418w A04 = C273518x.A00(66701);
    public final C273418w A05 = C273518x.A00(101080);
    public final C273418w A06 = C273518x.A00(131280);
    public final C143456n9 A07;

    /* JADX WARN: Type inference failed for: r0v17, types: [X.6n9] */
    public C143446n8() {
        C4MP c4mp = (C4MP) AbstractC272018e.A05(66690);
        final Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        AbstractC272018e.A0F(c4mp);
        try {
            ?? r0 = new C60262oM(contextA00) { // from class: X.6n9
                public final C2DT A00;
                public final C273418w A01;
                public final Context A02;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    C24750yX.A0G(contextA00, 1);
                    C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
                    C60212oG c60212oG = (C60212oG) C272118f.A01(16901);
                    C273418w c273418wA00 = C273518x.A00(49259);
                    super(contextA00, c60212oG, (OZF) C272118f.A01(65870), c60192oE, (C60222oI) C272118f.A01(16903), c273418wA00, "sticker");
                    this.A02 = contextA00;
                    this.A01 = C273318u.A01(contextA00, 65552);
                    this.A00 = (C2DT) C272118f.A01(32785);
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
                @Override // p000X.C60262oM
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object A02(C112425Or c112425Or) throws Throwable {
                    boolean z;
                    FbUserSession fbUserSession = C19p.A07;
                    AbstractC93754aD.A1E(this.A01);
                    EnumC112435Os enumC112435Os = c112425Or.A04;
                    if (enumC112435Os != EnumC112435Os.CONTENT) {
                        z = enumC112435Os != EnumC112435Os.FILE;
                    }
                    if (!z) {
                        return super.A02(c112425Or);
                    }
                    C2CD c2cdA00 = C2CD.A00(c112425Or.A00);
                    C54342bY c54342bY = null;
                    if (c2cdA00 == null) {
                        return null;
                    }
                    C4AG c4agA0A = this.A00.A0A(c2cdA00, c112425Or.A01);
                    try {
                        try {
                            C2D2 c2d2 = (C2D2) C1FZ.A00(C39337InK.A00(c4agA0A));
                            if (c2d2 == null) {
                                throw AnonymousClass001.A0P(C18M.A00(732));
                            }
                            C54342bY c54342bY2 = new C54342bY((InterfaceC76753fy) c2d2.A09());
                            try {
                                c112425Or.A03.BQp(c54342bY2, C0RG.A0j, -1L);
                                c4agA0A.AGF();
                                c54342bY2.close();
                                return null;
                            } catch (Exception e) {
                                e = e;
                                throw new IOException(e);
                            } catch (Throwable th) {
                                th = th;
                                c54342bY = c54342bY2;
                                c4agA0A.AGF();
                                if (c54342bY != null) {
                                    c54342bY.close();
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            };
            AbstractC272018e.A0D();
            this.A07 = r0;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    private final boolean A00() {
        ImmutableList immutableListBuild;
        String[] list;
        C0M4 c0m4 = this.A04.A00;
        ImmutableList immutableListA00 = C143116mb.A00((C143116mb) c0m4.get());
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableListA00);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                immutableListBuild = builderA0x.build();
                break;
            }
            File[] fileArrListFiles = ((File) c4ggA0e.next()).listFiles(new FileFilter() { // from class: X.7eh
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return file.isDirectory();
                }
            });
            if (fileArrListFiles == null) {
                immutableListBuild = ImmutableList.m410of();
                break;
            }
            C09U c09u = new C09U(fileArrListFiles);
            while (c09u.hasNext()) {
                builderA0x.add(c09u.next());
            }
        }
        C24750yX.A0C(immutableListBuild);
        C4GG c4ggA0e2 = C18N.A0e(immutableListBuild);
        File file = null;
        while (c4ggA0e2.hasNext()) {
            File file2 = (File) c4ggA0e2.next();
            if (file == null || file2.lastModified() < file.lastModified()) {
                file = file2;
            }
        }
        if (file != null) {
            C0PT.A02(file);
        }
        ImmutableList immutableListA002 = C143116mb.A00((C143116mb) c0m4.get());
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C4GG c4ggA0e3 = C18N.A0e(immutableListA002);
        while (c4ggA0e3.hasNext()) {
            File file3 = (File) c4ggA0e3.next();
            if (!file3.isDirectory() || ((list = file3.list()) != null && list.length == 0)) {
                builderA0x2.add((Object) file3);
            }
        }
        C4GG c4ggA0e4 = C18N.A0e(C1C4.A01(builderA0x2));
        while (c4ggA0e4.hasNext()) {
            C0PT.A02((File) c4ggA0e4.next());
        }
        File fileA02 = ((C143116mb) c0m4.get()).A02();
        if (fileA02 == null || C5PK.A00(fileA02) <= 500000) {
            return true;
        }
        return A00();
    }

    /* JADX WARN: Type inference failed for: r3v15, types: [X.3Tx] */
    public final File A01(final Uri uri, FbUserSession fbUserSession, CallerContext callerContext, EnumC142866mB enumC142866mB, String str, String str2) throws Exception {
        String str3;
        int iA07;
        AbstractC93764aE.A13(fbUserSession, str, str2);
        C24750yX.A0G(uri, 4);
        Class<?> cls = getClass();
        File file = null;
        if (callerContext != null) {
            str3 = callerContext.A04;
            if (str3 == null) {
                str3 = XplatRemoteAsset.UNKNOWN;
            }
        } else {
            str3 = null;
        }
        final CallerContext callerContextA0A = CallerContext.A0A(cls, "sticker_storage_download", str3);
        long jA01 = C273418w.A01(this.A02);
        try {
            C0M4 c0m4 = this.A04.A00;
            C143116mb c143116mb = (C143116mb) c0m4.get();
            String lastPathSegment = uri.getLastPathSegment();
            String strA18 = (lastPathSegment == null || (iA07 = AbstractC18130li.A07(lastPathSegment, ".", lastPathSegment.length() + (-1))) == -1) ? "" : AbstractC93734aB.A18(lastPathSegment, iA07);
            File fileA0F = AnonymousClass001.A0F(AnonymousClass001.A0F(C143116mb.A01(c143116mb), str), str2);
            fileA0F.mkdirs();
            if (!fileA0F.exists()) {
                throw new FileNotFoundException(AnonymousClass001.A0Z(fileA0F, "couldn't create ", AnonymousClass001.A0k()));
            }
            File fileA01 = AbstractC10760Rg.A01(enumC142866mB.dbName, strA18, fileA0F);
            final File fileA08 = ((L9S) C273418w.A0D(this.A06)).A08(C0RG.A00, "sticker", ".tmp");
            if (fileA08 == null) {
                throw AnonymousClass001.A0T("tempFile cannot be created and is null.");
            }
            final ?? r3 = new InterfaceC162827jS() { // from class: X.3Tx
                @Override // p000X.InterfaceC162827jS
                public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws Throwable {
                    try {
                        C143446n8 c143446n8 = this.A00;
                        C24750yX.A0F(inputStream);
                        File file2 = fileA08;
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                        ((C3OH) C273418w.A0D(c143446n8.A01)).A01(bufferedInputStream, file2, C0RG.A00);
                        bufferedInputStream.close();
                        return null;
                    } catch (IOException e) {
                        C273418w.A06(this.A00.A00).softReport(C143446n8.__redex_internal_original_name, "webptranscode failed", e);
                        return null;
                    }
                }
            };
            A02(new C112425Or(uri, callerContextA0A, r3) { // from class: X.35o
                @Override // p000X.C112425Or
                public HttpUriRequest A00() {
                    HttpUriRequest httpUriRequestA00 = super.A00();
                    String strAZO = ((C0L4) C273418w.A0D(this.A03)).AZO();
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) "sticker_pack_download");
                    Preconditions.checkNotNull(immutableListM411of);
                    Preconditions.checkArgument(!immutableListM411of.isEmpty());
                    Preconditions.checkNotNull(strAZO);
                    Uri.Builder builderAuthority = new Uri.Builder().scheme("fbapp").authority(strAZO);
                    C4GG it = immutableListM411of.iterator();
                    while (it.hasNext()) {
                        builderAuthority.appendPath(AnonymousClass001.A0h(it));
                    }
                    httpUriRequestA00.addHeader("Referer", builderAuthority.build().toString());
                    return httpUriRequestA00;
                }
            });
            C5P2.A01(fileA08, fileA01);
            C34329GIl c34329GIl = (C34329GIl) C273418w.A0D(this.A05);
            C2R7 c2r7A00 = C34329GIl.A00(c34329GIl, enumC142866mB, str2, jA01);
            c2r7A00.A0E("download_status", "success");
            C193309Ag.A00((C35291fi) C273418w.A0D(c34329GIl.A03)).A02(c2r7A00);
            File fileA02 = ((C143116mb) c0m4.get()).A02();
            if (fileA02 == null || C5PK.A00(fileA02) <= 500000) {
                return fileA01;
            }
            A00();
            return fileA01;
        } catch (Exception e) {
            C18960nH.A08(C143446n8.class, "Failed to download sticker asset for sticker %s, asset type: %s.", e, str2, enumC142866mB);
            C34329GIl c34329GIl2 = (C34329GIl) C273418w.A0D(this.A05);
            C2R7 c2r7A002 = C34329GIl.A00(c34329GIl2, enumC142866mB, str2, jA01);
            c2r7A002.A0E("download_status", "failure");
            c2r7A002.A0E("exception_type", AnonymousClass001.A0Y(e));
            C193309Ag.A00((C35291fi) C273418w.A0D(c34329GIl2.A03)).A02(c2r7A002);
            if (0 != 0) {
                file.delete();
            }
            if (e instanceof IOException) {
                throw e;
            }
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }
}
