package com.facebook.errorreporting.lacrima.sender.resumable.uploader;

import android.content.Context;
import com.facebook.acra.util.AttachmentUtil;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import java.io.File;
import java.util.HashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC23000uN;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C104034tl;
import p000X.C104054tn;
import p000X.C18960nH;
import p000X.C272118f;
import p000X.C44926LCt;
import p000X.C45U;
import p000X.C51313OqE;
import p000X.C51316OqH;
import p000X.C52312PkR;
import p000X.EnumC44931LCz;
import p000X.InterfaceC55930Rsg;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC90234Iy;
import p000X.OqL;

/* loaded from: classes.dex */
public final class LacrimaReportUploader {
    public InterfaceC76673fl A00;
    public final C104034tl A03 = (C104034tl) C272118f.A01(49403);
    public final Context A01 = FbInjector.A00();
    public final InterfaceC90234Iy A02 = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);

    public static final LacrimaReportUploader A00(C45U c45u) {
        return new LacrimaReportUploader(c45u);
    }

    public static void A01(final LacrimaReportUploader lacrimaReportUploader, File[] fileArr) {
        if (fileArr == null || (fileArr.length) == 0) {
            return;
        }
        C104034tl c104034tl = (C104034tl) C272118f.A01(49403);
        ViewerContext viewerContextBO7 = lacrimaReportUploader.A02.BO7();
        if (viewerContextBO7 == null || viewerContextBO7.A00() == null) {
            C18960nH.A0E("lacrima", "Could not get auth token, aborting");
            return;
        }
        C104054tn c104054tnA00 = c104034tl.A00();
        AttachmentUtil.sortPruneOldFiles(fileArr, 10);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("Authorization", AbstractC10760Rg.A0Z("OAuth ", viewerContextBO7.A00()));
        C51313OqE c51313OqE = new C51313OqE(EnumC44931LCz.A1S);
        c51313OqE.A05(mapA0w);
        c51313OqE.A02(OqL.A00());
        C51316OqH c51316OqHA01 = c51313OqE.A01();
        for (final File file : fileArr) {
            if (file != null) {
                if (AttachmentUtil.validateGzip(file)) {
                    C44926LCt c44926LCt = new C44926LCt(file, "application/gzip");
                    try {
                        file.getName();
                        c104054tnA00.DBu(c51316OqHA01, c44926LCt, new InterfaceC55930Rsg() { // from class: X.0ux
                            @Override // p000X.InterfaceC55930Rsg
                            public void BtI() {
                            }

                            @Override // p000X.InterfaceC55930Rsg
                            public void Bwf(C53928Qj7 c53928Qj7) {
                                File file2 = file;
                                file2.getName();
                                file2.delete();
                            }

                            @Override // p000X.InterfaceC55930Rsg
                            public void C4V(C52312PkR c52312PkR) {
                                C18960nH.A0L("lacrima", "onFailure %s", c52312PkR, file.getName());
                            }

                            @Override // p000X.InterfaceC55930Rsg
                            public void CMr(float f) {
                                file.getName();
                            }

                            @Override // p000X.InterfaceC55930Rsg
                            public void onStart() {
                                file.getName();
                            }
                        });
                    } catch (C52312PkR e) {
                        C18960nH.A0K("lacrima", "Failed to upload %s", e, file.getName());
                        AbstractC23000uN.A00().C3q("ReportUpload", e, null);
                    }
                } else {
                    C18960nH.A0O("lacrima", "Bad gzip file %s", file.getName());
                    file.delete();
                }
            }
        }
    }

    public LacrimaReportUploader(C45U c45u) {
        this.A00 = c45u.BBz();
    }
}
