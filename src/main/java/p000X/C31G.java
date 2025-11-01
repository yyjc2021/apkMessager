package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.model.messages.Message;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* renamed from: X.31G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C31G extends C4JS {

    /* renamed from: $t */
    public final int f290$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C31G(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f290$t = i;
        this.A02 = obj6;
        this.A05 = obj5;
        this.A00 = obj;
        this.A03 = obj4;
        this.A01 = obj3;
        this.A04 = obj2;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) throws Throwable {
        C2D2 c2d2A00;
        C2D2 c2d2;
        SettableFuture settableFuture;
        RuntimeException runtimeExceptionA0T;
        C2Da c2DaA00;
        C63T c63t;
        Bitmap.CompressFormat compressFormat;
        String str;
        int i = this.f290$t;
        C24750yX.A0G(c4ag, 0);
        boolean zBXc = c4ag.BXc();
        if (i == 0) {
            if (!zBXc) {
                ((AbstractC62992t9) this.A02).setException(AnonymousClass001.A0T("dataSource was not finished"));
                return;
            }
            c2d2A00 = null;
            try {
                try {
                    C2D2 c2d22 = (C2D2) c4ag.BAr();
                    C4LQ c4lq = c2d22 != null ? (C4LQ) c2d22.A09() : null;
                    if (c4lq instanceof C2D5) {
                        c2d2A00 = ((C2D5) c4lq).A00();
                        SettableFuture settableFuture2 = (SettableFuture) this.A02;
                        C63R c63r = (C63R) this.A05;
                        Context context = (Context) this.A00;
                        Message message = (Message) this.A03;
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        C63T c63t2 = (C63T) this.A04;
                        File fileA02 = C63R.A02(fbUserSession, message, c63r);
                        BTP btp = null;
                        if (fileA02 != null) {
                            if (C24750yX.areEqual(c63t2, C63T.A1S)) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            } else if (C24750yX.areEqual(c63t2, C63T.A0s)) {
                                compressFormat = Bitmap.CompressFormat.JPEG;
                            } else {
                                if (!C24750yX.areEqual(c63t2, C63T.A1t)) {
                                    throw AnonymousClass002.A05(c63t2, "Unexpected MimeType: ", AnonymousClass001.A0k());
                                }
                                compressFormat = Bitmap.CompressFormat.WEBP;
                            }
                            BitmapUtil.A05.A02(compressFormat, c2d2A00, fileA02);
                            if (fileA02.length() <= 0) {
                                str = "unable to save notification attachment file for preview";
                            } else {
                                Uri uriA00 = C63R.A00(context, c63r, fileA02);
                                if (uriA00 == null) {
                                    str = "couldn't retrieve uri for file";
                                } else {
                                    btp = new BTP(uriA00, fileA02);
                                }
                            }
                            C18960nH.A0E("MediaPreviewLoader", str);
                        }
                        settableFuture2.set(btp);
                    } else {
                        ((SettableFuture) this.A02).setException(AnonymousClass001.A0T("image retrieved wasn't CloseableStaticBitmap"));
                    }
                } catch (Exception e) {
                    ((SettableFuture) this.A02).setException(e);
                }
                C2D2.A04((C2D2) c4ag.BAr());
                C2D2.A04(c2d2A00);
            } catch (Throwable th) {
                th = th;
                C2D2.A04((C2D2) c4ag.BAr());
                C2D2.A04(c2d2A00);
                throw th;
            }
        }
        try {
            if (!zBXc) {
                ((AbstractC62992t9) this.A02).setException(AnonymousClass001.A0T("encoded dataSource was not finished"));
                return;
            }
            try {
                c2d2 = (C2D2) c4ag.BAr();
            } catch (Exception e2) {
                ((SettableFuture) this.A02).setException(e2);
            }
            if (c2d2 == null) {
                settableFuture = (SettableFuture) this.A02;
                runtimeExceptionA0T = AnonymousClass001.A0T("Couldn't get encoded image");
            } else {
                C63R c63r2 = (C63R) this.A05;
                try {
                    c2DaA00 = C2E4.A03.A00(new C54342bY((InterfaceC76753fy) c2d2.A09()));
                } catch (Exception e3) {
                    C18960nH.A0H("MediaPreviewLoader", "Error detecting mimetype from encoded image", e3);
                }
                if (C24750yX.areEqual(c2DaA00, C2E0.A07)) {
                    c63t = C63T.A0s;
                } else if (C24750yX.areEqual(c2DaA00, C2E0.A08)) {
                    c63t = C63T.A1S;
                } else {
                    if (C24750yX.areEqual(c2DaA00, C2E0.A0D) || C24750yX.areEqual(c2DaA00, C2E0.A0C) || C24750yX.areEqual(c2DaA00, C2E0.A0A) || C24750yX.areEqual(c2DaA00, C2E0.A0B)) {
                        c63t = C63T.A1t;
                    }
                    settableFuture = (SettableFuture) this.A02;
                    runtimeExceptionA0T = AnonymousClass001.A0T("Unsupported or undetectable mimetype");
                }
                if (c63t != null && C63S.A00.contains(c63t)) {
                    ListenableFuture listenableFutureA01 = C63R.A01((Context) this.A00, (Uri) this.A04, (FbUserSession) this.A01, (Message) this.A03, c63r2, c63t);
                    ExecutorService executorService = (ExecutorService) C273418w.A0D(c63r2.A02);
                    SettableFuture settableFuture3 = (SettableFuture) this.A02;
                    C1E6.A0E(new C90X(settableFuture3, settableFuture3, 4), listenableFutureA01, executorService);
                    c2d2A00 = (C2D2) c4ag.BAr();
                    C2D2.A04(c2d2A00);
                }
                settableFuture = (SettableFuture) this.A02;
                runtimeExceptionA0T = AnonymousClass001.A0T("Unsupported or undetectable mimetype");
            }
            settableFuture.setException(runtimeExceptionA0T);
            c2d2A00 = (C2D2) c4ag.BAr();
            C2D2.A04(c2d2A00);
        } catch (Throwable th2) {
            th = th2;
            c2d2A00 = (C2D2) c4ag.BAr();
            C2D2.A04(c2d2A00);
            throw th;
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        int i = this.f290$t;
        C24750yX.A0G(c4ag, 0);
        AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
        Throwable thAnr = c4ag.Anr();
        if (i != 0) {
            if (thAnr == null) {
                thAnr = AnonymousClass001.A0T("failed to download encoded image");
            }
        } else if (thAnr == null) {
            thAnr = AnonymousClass001.A0T("failed to download image");
        }
        abstractC62992t9.setException(thAnr);
    }
}
