package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.Qjb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53945Qjb {
    public static final void A00(Context context, final Uri uri, Uri uri2, final C66R c66r, InterfaceC55798Rps interfaceC55798Rps, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, C4KV c4kv, File file, String str, long j) {
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint((int) j, "handle_disk_cache_start");
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = C24750yX.A03(uri);
        }
        final File fileA01 = C5KD.A01(file, AbstractC44812L6r.A16(AbstractC44812L6r.A1Z(lastPathSegment)), c1291466p.A0F, c1291466p.A02, true, true);
        if (c66r != null) {
            final C22I c22i = new C22I();
            final C2CD c2cdA04 = C2F8.A01(uri).A04();
            C2DT c2dtA0A = C2CI.A00().A0A();
            C24750yX.A0F(c2cdA04);
            c2dtA0A.A0A(c2cdA04, C66R.A00).DDv(new C4JS() { // from class: X.31F
                @Override // p000X.C4JS
                public void A03(C4AG c4ag) {
                    C24750yX.A0G(c4ag, 0);
                    final C2D2 c2d2 = (C2D2) c4ag.BAr();
                    if (c2d2 == null) {
                        c22i.A05(false);
                        return;
                    }
                    final File file2 = fileA01;
                    final C2CD c2cd = c2cdA04;
                    C24750yX.A0F(c2cd);
                    final C22I c22i2 = c22i;
                    final InterfaceC76753fy interfaceC76753fy = (InterfaceC76753fy) c2d2.A09();
                    C1E5.A01.execute(new Runnable() { // from class: X.3Zw
                        public static final String __redex_internal_original_name = "LegacyAttachmentFrescoDelegator$writeToMediaBankAsync$1";

                        /* JADX WARN: Not initialized variable reg: 2, insn: 0x0071: MOVE (r5 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:21:0x0071 */
                        /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() throws Throwable {
                            FileOutputStream fileOutputStream;
                            OutputStream outputStream;
                            File fileCreateTempFile;
                            OutputStream outputStream2 = null;
                            try {
                                try {
                                    fileCreateTempFile = File.createTempFile("media_temp", ".tmp");
                                    fileCreateTempFile.getCanonicalPath();
                                    fileOutputStream = new FileOutputStream(fileCreateTempFile);
                                } catch (IOException e) {
                                    e = e;
                                    fileOutputStream = null;
                                } catch (Throwable th) {
                                    th = th;
                                    C2D2.A04(c2d2);
                                    if (outputStream2 != null) {
                                    }
                                    throw th;
                                }
                                try {
                                    AbstractC112445Ot.A00(new C54342bY(interfaceC76753fy), fileOutputStream);
                                    if (fileCreateTempFile.renameTo(file2)) {
                                        C2CI.A00().A0A().A0I(c2cd);
                                        c22i2.A05(AnonymousClass001.A0K());
                                    } else {
                                        C18960nH.A0E("[MP] LegacyAttachmentFrescoDelegator", "failed to move to media bank");
                                        c22i2.A05(false);
                                    }
                                    C2D2.A04(c2d2);
                                } catch (IOException e2) {
                                    e = e2;
                                    C18960nH.A0H("[MP] LegacyAttachmentFrescoDelegator", "failed to move disk cache to media bank", e);
                                    c22i2.A05(false);
                                    C2D2.A04(c2d2);
                                    if (fileOutputStream == null) {
                                        return;
                                    }
                                    fileOutputStream.close();
                                }
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th = th2;
                                outputStream2 = outputStream;
                                C2D2.A04(c2d2);
                                if (outputStream2 != null) {
                                    outputStream2.close();
                                }
                                throw th;
                            }
                        }
                    });
                }

                @Override // p000X.C4JS
                public void A04(C4AG c4ag) {
                    C24750yX.A0G(c4ag, 0);
                    C2D2.A04((C2D2) c4ag.BAr());
                    c22i.A05(false);
                }
            }, C1E5.A01);
            c22i.A04(new C54380R3f(context, uri2, interfaceC55798Rps, interfaceC164947n1, c1291466p, c4kv, fileA01, str, j));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, Uri uri, C66R c66r, InterfaceC55798Rps interfaceC55798Rps, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, C4KV c4kv, File file, File file2, String str, long j) {
        Uri uriFromFile;
        String str2 = c1291466p.A0G;
        int i = (int) j;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(i, "maybe_migrate_to_media_bank");
        }
        if (str2 == null) {
            int i2 = c1291466p.A02;
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i, "migrate_attachment");
            }
            Boolean bool = c1291466p.A06;
            String str3 = c1291466p.A0D;
            if (bool == null || !bool.equals(true)) {
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(i, "migrate_tincan_attachment_start");
                }
                C1290766h c1290766h = new C1290766h(c4kv);
                Long lValueOf = Long.valueOf(j);
                boolean z = i2 == AbstractC1291566q.A00(C0RG.A01);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1290766h.mMailboxApiHandleMetaProvider.ARm(2);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C22493AmX(0, c1290766h, mailboxFutureImpl, lValueOf, z))) {
                    mailboxFutureImpl.A08();
                }
                mailboxFutureImpl.addResultCallback(new C58997TgU(i, 0, interfaceC55798Rps, interfaceC164947n1));
                return;
            }
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i, "migrate_legacy_attachment");
            }
            String str4 = c1291466p.A0E;
            Long l = c1291466p.A09;
            if (str4 != null && l != null) {
                long jLongValue = l.longValue();
                if (jLongValue != 0 && System.currentTimeMillis() >= jLongValue) {
                    A02(context, uri, interfaceC55798Rps, interfaceC164947n1, c1291466p, c4kv, file2, str4, str, j);
                    return;
                }
            }
            if (str3 != null) {
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(i, "handle_cdn_uri");
                }
                Uri uriA0F = AbstractC93734aB.A0F(str3);
                if (c1291466p.A00()) {
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint(i, "handle_cdn_uri_for_document");
                    }
                    A00(context, uriA0F, uri, c66r, interfaceC55798Rps, interfaceC164947n1, c1291466p, c4kv, file2, str, j);
                    return;
                } else {
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint(i, "handle_cdn_uri_for_image_start");
                    }
                    if (c66r != null) {
                        c66r.A00(uriA0F, C66S.A05, interfaceC55798Rps).A04(new C54384R3j(context, file2, uri, c66r, interfaceC55798Rps, c4kv, interfaceC164947n1, c1291466p, uriA0F, str, 0, j));
                        return;
                    }
                    return;
                }
            }
            C18960nH.A0E("[MP] LegacyAttachmentHandler", "No valid CDN URI for legacy attachment");
            uriFromFile = null;
        } else {
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i, "maybe_move_to_new_media_bank_path");
            }
            File fileA0G = str2.startsWith(AbstractC44811L6q.A0e(file)) ? AnonymousClass001.A0G(str2) : new File(file.getCanonicalPath(), str2);
            String name = fileA0G.getName();
            C24750yX.A0C(name);
            String strA16 = AbstractC44812L6r.A16(AbstractC44812L6r.A1Z(name));
            int i3 = c1291466p.A02;
            File fileA01 = C5KD.A01(file2, strA16, c1291466p.A0F, i3, true, true);
            if (!C24750yX.areEqual(fileA0G.getParent(), fileA01.getParent())) {
                if (!fileA0G.renameTo(fileA01)) {
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint(i, "rename_path_fail");
                    }
                    if (!fileA0G.exists() && fileA01.exists() && fileA01.isFile()) {
                    }
                } else if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(i, "rename_path_success");
                }
                A03(context, uri, interfaceC164947n1, c4kv, fileA01, str, i3, j);
                fileA0G = fileA01;
            } else if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i, "same_parent_path");
            }
            if (fileA0G.exists() && fileA0G.isFile()) {
                uriFromFile = Uri.fromFile(fileA0G);
            }
        }
        interfaceC55798Rps.Ccn(uriFromFile);
    }

    public static final void A02(Context context, Uri uri, InterfaceC55798Rps interfaceC55798Rps, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, C4KV c4kv, File file, String str, String str2, long j) {
        int i = (int) j;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(i, "handle_legacy_fallback_start");
        }
        C1290766h c1290766h = new C1290766h(c4kv);
        int i2 = c1291466p.A02;
        String str3 = c1291466p.A0H;
        C24750yX.A0G(str3, 0);
        File fileA01 = C5KD.A01(file, AbstractC44812L6r.A16(AbstractC44812L6r.A1Z(str3)), c1291466p.A0F, i2, true, true);
        String canonicalPath = fileA01.getCanonicalPath();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1290766h.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C59114TiR(c1290766h, mailboxFutureImpl, str, canonicalPath, 3))) {
            mailboxFutureImpl.A08();
        }
        mailboxFutureImpl.addResultCallback(new R5N(context, uri, interfaceC55798Rps, interfaceC164947n1, c1291466p, c4kv, fileA01, str2, i, j));
    }

    public static final void A03(Context context, Uri uri, InterfaceC164947n1 interfaceC164947n1, C4KV c4kv, File file, String str, int i, long j) {
        String canonicalPath = file.getCanonicalPath();
        int i2 = (int) j;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(i2, "update_tam_path_start");
        }
        C37781kC c37781kC = new C37781kC(c4kv);
        NsM nsM = new NsM(context, uri, interfaceC164947n1, file, str, i2, 1);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamTransportAttachmentUpdatePath", C18M.A00(11));
        c1070751e.A00 = iA00;
        c1070751e.D4A(nsM);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C59038ThD(c1070751e, c37781kC, canonicalPath, iA00, i, j));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }
}
