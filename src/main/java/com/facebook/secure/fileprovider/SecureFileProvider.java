package com.facebook.secure.fileprovider;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ConditionVariable;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12480a8;
import p000X.AbstractC25100zr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass119;
import p000X.AnonymousClass154;
import p000X.C0LV;
import p000X.C0Z3;
import p000X.C0zv;
import p000X.C12190Xj;
import p000X.C263314s;

/* loaded from: classes.dex */
public class SecureFileProvider extends C0Z3 {
    public C12190Xj A00;
    public final ConditionVariable A01 = new ConditionVariable();

    public class Impl extends C0LV {
        public static final AnonymousClass119 A01 = new AnonymousClass154();
        public static final String[] A02 = {"_display_name", "_size"};
        public final SecureFileProvider A00;

        @Override // p000X.C0LV
        public int A0C(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            throw AnonymousClass001.A0q("No external updates");
        }

        @Override // p000X.C0LV
        public Uri A0J(Uri uri, ContentValues contentValues) {
            throw AnonymousClass001.A0q("No external inserts");
        }

        public Impl(C0Z3 c0z3) {
            super(c0z3);
            this.A00 = (SecureFileProvider) c0z3;
        }

        @Override // p000X.C0LV
        public int A0D(Uri uri, String str, String[] strArr) throws NumberFormatException {
            AbstractC12480a8 abstractC12480a8A00 = AbstractC12480a8.A00(uri);
            C0Z3 c0z3 = super.A00;
            if (!abstractC12480a8A00.A02(c0z3.getContext()).booleanValue()) {
                throw AnonymousClass001.A0V("Access denied");
            }
            try {
                File fileA00 = C0LV.A00(c0z3, uri, abstractC12480a8A00);
                SecureFileProvider secureFileProvider = this.A00;
                secureFileProvider.A01.block();
                if (C12190Xj.A04(secureFileProvider.A00, fileA00) != null) {
                    if (fileA00.delete()) {
                        return 1;
                    }
                }
            } catch (IOException unused) {
            }
            return 0;
        }

        @Override // p000X.C0LV
        public Cursor A0I(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws NumberFormatException {
            int i;
            Object objValueOf;
            AbstractC12480a8 abstractC12480a8A00 = AbstractC12480a8.A00(uri);
            C0Z3 c0z3 = super.A00;
            if (!abstractC12480a8A00.A02(c0z3.getContext()).booleanValue()) {
                throw AnonymousClass001.A0V("Access denied");
            }
            if (strArr == null) {
                strArr = A02;
            }
            try {
                File fileA00 = C0LV.A00(c0z3, uri, abstractC12480a8A00);
                int length = strArr.length;
                String[] strArr3 = new String[length];
                Object[] objArr = new Object[length];
                int i2 = 0;
                for (String str3 : strArr) {
                    if ("_display_name".equals(str3)) {
                        strArr3[i2] = "_display_name";
                        i = i2 + 1;
                        objValueOf = fileA00.getName();
                    } else if ("_size".equals(str3)) {
                        strArr3[i2] = "_size";
                        i = i2 + 1;
                        objValueOf = Long.valueOf(fileA00.length());
                    }
                    objArr[i2] = objValueOf;
                    i2 = i;
                }
                String[] strArr4 = (String[]) Arrays.copyOf(strArr3, i2);
                Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
                MatrixCursor matrixCursor = new MatrixCursor(strArr4, 0);
                if (i2 > 0) {
                    matrixCursor.addRow(objArrCopyOf);
                }
                return matrixCursor;
            } catch (IOException e) {
                A01.CqP("SecureFileProvider.Impl", "Query incurred an IOException", e);
                return new MatrixCursor(new String[strArr.length], 0);
            }
        }

        @Override // p000X.C0LV
        public ParcelFileDescriptor A0L(Uri uri, String str) throws NumberFormatException, FileNotFoundException {
            int i;
            AbstractC12480a8 abstractC12480a8A00 = AbstractC12480a8.A00(uri);
            C0Z3 c0z3 = super.A00;
            if (!abstractC12480a8A00.A02(c0z3.getContext()).booleanValue()) {
                throw AnonymousClass001.A0V("Access denied");
            }
            try {
                File fileA00 = C0LV.A00(c0z3, uri, abstractC12480a8A00);
                if ("r".equals(str)) {
                    i = 268435456;
                } else if ("w".equals(str) || "wt".equals(str)) {
                    i = 738197504;
                } else if ("wa".equals(str)) {
                    i = 704643072;
                } else if ("rw".equals(str)) {
                    i = 939524096;
                } else {
                    if (!"rwt".equals(str)) {
                        throw AbstractC10760Rg.A04("Invalid mode: ", str);
                    }
                    i = 1006632960;
                }
                return ParcelFileDescriptor.open(fileA00, i);
            } catch (FileNotFoundException e) {
                throw e;
            } catch (IOException e2) {
                A01.CqP("SecureFileProvider.Impl", "IOException during file opening.", e2);
                throw new FileNotFoundException("Could not open file");
            }
        }

        @Override // p000X.C0LV
        public String A0M(Uri uri) throws NumberFormatException {
            AbstractC12480a8 abstractC12480a8A00 = AbstractC12480a8.A00(uri);
            C0Z3 c0z3 = super.A00;
            if (!abstractC12480a8A00.A02(c0z3.getContext()).booleanValue()) {
                throw AnonymousClass001.A0V("Access denied");
            }
            try {
                File fileA00 = C0LV.A00(c0z3, uri, abstractC12480a8A00);
                int iLastIndexOf = fileA00.getName().lastIndexOf(46);
                String strA0W = iLastIndexOf == -1 ? "" : AnonymousClass001.A0W(iLastIndexOf, fileA00.getName());
                if (strA0W.length() <= 0) {
                    return "application/octet-stream";
                }
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strA0W);
                return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
            } catch (IOException e) {
                A01.CqP("SecureFileProvider.Impl", "Could not resolve file type.", e);
                return "";
            }
        }
    }

    public static boolean A01(Context context, Uri uri) {
        C12190Xj c12190XjA01 = C12190Xj.A01(context);
        try {
            if (!c12190XjA01.A02.equals(uri.getAuthority()) || !uri.getScheme().equals("content")) {
                return false;
            }
            c12190XjA01.A07(uri, false);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p000X.C0Z3
    public void A0B(Context context, ProviderInfo providerInfo) {
        C263314s.A00();
        C0zv c0zv = AbstractC25100zr.A00;
        c0zv.markerStart(115417244);
        if (((ComponentInfo) providerInfo).exported) {
            C263314s.A00();
            c0zv.markerEnd(115417244, (short) 3);
            throw AnonymousClass001.A0V("Provider must not be exported.");
        }
        HashMap map = C12190Xj.A06;
        this.A00 = C12190Xj.A02(context, providerInfo, new AnonymousClass154(), 115417244, 0);
        this.A01.open();
        C263314s.A00();
        c0zv.markerEnd(115417244, (short) 2);
    }
}
