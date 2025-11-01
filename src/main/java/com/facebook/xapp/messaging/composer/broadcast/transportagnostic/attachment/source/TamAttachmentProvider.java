package com.facebook.xapp.messaging.composer.broadcast.transportagnostic.attachment.source;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import com.google.common.base.Preconditions;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0C4;
import p000X.C0LV;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C0Z3;
import p000X.C111785Lv;
import p000X.C123075qq;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C26163CVa;
import p000X.C272118f;
import p000X.C37781kC;
import p000X.C40691qE;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;
import p000X.TMp;

/* loaded from: classes.dex */
public final class TamAttachmentProvider extends C0Z3 {
    public static final String[] A00 = {"path"};

    public final class Impl extends SameKeyContentProviderDelegate {
        public final C0M4 A00;
        public final C0M4 A01;
        public final C0M4 A02;

        /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private TMp A02(FbUserSession fbUserSession, String str, int i, long j) {
            boolean z;
            String str2;
            TMp tMpA00;
            C02M.A05("TamAttachmentProvider.getFilePathForContentTokenAndPk", -1838743609);
            InterfaceC90164Io interfaceC90164IoA07 = C1CO.A07();
            if (((C40691qE) this.A00.get()).A03()) {
                z = ((MobileConfigUnsafeContext) interfaceC90164IoA07).Ac4(36310632783152101L) ? false : true;
            }
            try {
                C37781kC c37781kC = (C37781kC) C1C7.A04(fbUserSession, 65700);
                C18960nH.A0F("TamAttachmentProvider", "Begin resolve content token resolution for content token");
                C26163CVa c26163CVa = (C26163CVa) c37781kC.A08(str, i, j, z).get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                A04(j, str, c26163CVa.A03.intValue());
                String str3 = c26163CVa.A04;
                if (str3 != null && !AnonymousClass001.A1V(str3)) {
                    A05(true, null, Integer.valueOf(i), "Can't locate file when resolving content token", null);
                }
                C02M.A00(401289277);
                tMpA00 = TMp.A01(A03(c26163CVa));
            } catch (InterruptedException | CancellationException | ExecutionException unused) {
                str2 = "Exception when resolving content token";
                tMpA00 = TMp.A00(str2);
                return tMpA00;
            } catch (TimeoutException unused2) {
                str2 = "Timeout when resolving content token";
                tMpA00 = TMp.A00(str2);
                return tMpA00;
            }
            return tMpA00;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            try {
                TMp tMpA01 = A01(uri, C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(((C0LV) this).A00.getContext(), 65552)));
                if (!tMpA01.A04()) {
                    return null;
                }
                MatrixCursor matrixCursor = new MatrixCursor(TamAttachmentProvider.A00);
                matrixCursor.addRow(Arrays.asList((String) tMpA01.A02()));
                return matrixCursor;
            } catch (FileNotFoundException e) {
                A05(null, e, null, "File not found for file path", null);
                return null;
            }
        }

        private TMp A01(Uri uri, FbUserSession fbUserSession) {
            TMp tMpA00;
            String str;
            String str2;
            long jA00 = C123075qq.A00(uri);
            C24750yX.A0G(uri, 0);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() < 2 || (str = pathSegments.get(1)) == null) {
                tMpA00 = TMp.A00("Uri does not contain primary content token");
            } else {
                String queryParameter = uri.getQueryParameter("rl");
                int i = queryParameter != null ? Integer.parseInt(queryParameter) : 2;
                tMpA00 = A02(fbUserSession, str, i, jA00);
                if (!tMpA00.A04()) {
                    String strA03 = tMpA00.A03();
                    Integer numValueOf = Integer.valueOf(i);
                    A05(true, null, numValueOf, "Resolve attachment from primary content token : failure", strA03);
                    List<String> pathSegments2 = uri.getPathSegments();
                    if (pathSegments2.size() >= 3 && (str2 = pathSegments2.get(2)) != null) {
                        TMp tMpA02 = A02(fbUserSession, str2, i, jA00);
                        A05(true, null, numValueOf, AbstractC10760Rg.A0Z("Resolve attachment from secondary content token : ", tMpA02.A04() ? "success" : "failure"), strA03);
                        return tMpA02;
                    }
                }
            }
            return tMpA00;
        }

        public static String A03(C26163CVa c26163CVa) throws FileNotFoundException {
            if (!c26163CVa.A05) {
                String str = String.format("TAM failure: resolutionCode = %1s, errorCode = %2s, reason = RCT result is failure", c26163CVa.A03, c26163CVa.A02);
                C18960nH.A0F("TamAttachmentProvider", AbstractC10760Rg.A0Z("Failed to get file path - ", str));
                throw new FileNotFoundException(str);
            }
            String str2 = c26163CVa.A04;
            if (str2 != null) {
                C18960nH.A0F("TamAttachmentProvider", "Resolve content token succeeded");
                return str2;
            }
            String str3 = String.format("TAM failure: resolutionCode = %1s, errorCode = %2s, reason = file path is null", c26163CVa.A03, c26163CVa.A02);
            C18960nH.A0F("TamAttachmentProvider", "Failed to get file path: File path is null");
            throw new FileNotFoundException(str3);
        }

        private void A04(long j, String str, int i) {
            ((C111785Lv) this.A01.get()).A00(j, str, i);
        }

        private void A05(Boolean bool, Exception exc, Integer num, String str, String str2) {
            C18960nH.A0F("TamAttachmentProvider", AbstractC10760Rg.A0x("Failed to resolve content token - ", str, " - ", str2));
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A02.get()).ACl(str, 817898717);
            if (exc != null) {
                interfaceC09250JqACl.CxF(exc);
            }
            if (str2 != null) {
                interfaceC09250JqACl.A8c("errorMessage", str2);
            }
            if (num != null) {
                interfaceC09250JqACl.A8a("requestLevel", num.intValue());
            }
            if (bool != null) {
                interfaceC09250JqACl.A8d("hasRetryFix", bool.booleanValue());
            }
            interfaceC09250JqACl.report();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public AssetFileDescriptor A0W(Uri uri, String str, Bundle bundle) throws FileNotFoundException {
            AssetFileDescriptor assetFileDescriptor;
            C02M.A05("TamAttachmentProvider.doOpenTypedAssetFile", -249698432);
            try {
                C0Z3 c0z3 = ((C0LV) this).A00;
                TMp tMpA01 = A01(uri, C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(c0z3.getContext(), 65552)));
                if (!tMpA01.A04()) {
                    String strA03 = tMpA01.A03();
                    Preconditions.checkNotNull(strA03);
                    throw new FileNotFoundException(strA03);
                }
                Context context = c0z3.getContext();
                String path = (String) tMpA01.A02();
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(path);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    throw new FileNotFoundException("path is invalid");
                }
                if (!AnonymousClass001.A1Q(uriA04, "content") || context == null) {
                    if (uriA04.getPath() != null) {
                        path = uriA04.getPath();
                    }
                    try {
                        assetFileDescriptor = new AssetFileDescriptor(ParcelFileDescriptor.open(AnonymousClass001.A0G(path), 268435456), 0L, -1L);
                    } catch (FileNotFoundException e) {
                        throw new FileNotFoundException(AbstractC10760Rg.A1C("ParcelFileDescriptor.open : ", e));
                    }
                } else {
                    try {
                        assetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uriA04, "r");
                    } catch (FileNotFoundException e2) {
                        throw new FileNotFoundException(AbstractC10760Rg.A1C("ContentResolver.openAssetFileDescriptor : ", e2));
                    }
                }
                C02M.A00(-1157851688);
                return assetFileDescriptor;
            } catch (Throwable th) {
                C02M.A00(61687502);
                throw th;
            }
        }

        public Impl(C0Z3 c0z3) {
            super(c0z3);
            this.A02 = AbstractC272018e.A02(66216);
            this.A00 = C272118f.A00(16691);
            this.A01 = C272118f.A00(67708);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0V(Uri uri, String str, String[] strArr) {
            return 0;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            return 0;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            return null;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            return null;
        }
    }
}
