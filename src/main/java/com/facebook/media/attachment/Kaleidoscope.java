package com.facebook.media.attachment;

import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC44811L6q;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C52281Pjo;
import p000X.C53006Pxj;
import p000X.C55275Rea;
import p000X.InterfaceC55537Rk4;
import p000X.InterfaceC56067RvH;

/* loaded from: classes10.dex */
public final class Kaleidoscope implements Closeable, InterfaceC56067RvH {
    public static final int DANGEROUS_THREAT_SCORE = 90;
    public static final int KS_CLASSIFY_ALLOW_STREAMING = 1073741824;
    public static final int KS_CLASSIFY_ENFORCE_EXTENSION_MATCH = 131072;
    public static final int KS_CLASSIFY_ENFORCE_MIMETYPE_MATCH = 65536;
    public static final int KS_CLASSIFY_FLAG_DETECT_ONLY = Integer.MIN_VALUE;
    public static final int KS_CLASSIFY_FLAG_NONE = 0;
    public static final int KS_CLASSIFY_MIMETYPE_CATEGORY_ONLY = 1;
    public static final int KS_CLASSIFY_MIMETYPE_FUZZY = 4;
    public static final int KS_CLASSIFY_MIMETYPE_IGNORE_PARAMETERS = 2;
    public static final int KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION = 536870912;
    public static final int SUSPICIOUS_THREAT_SCORE = 80;
    public static long nativeObject;
    public final C0K4 nativeObject$delegate;
    public static final Companion Companion = new Companion();
    public static final Object nativeObjectLock = AnonymousClass001.A0S();

    @NeverInline
    public Kaleidoscope() {
        C20050pB.loadLibrary("kaleidoscope");
        this.nativeObject$delegate = AnonymousClass016.A00(C0RG.A00, C55275Rea.A00);
    }

    public static final native KaleidoscopeCheckResult check(long j, String str);

    public static final native KaleidoscopeCheckResult classify(long j, String str, String str2, String str3, int i);

    public static final native KaleidoscopeCheckResult classify_buf_with(long j, ByteBuffer byteBuffer, KaleidoscopeMatcher kaleidoscopeMatcher);

    public static final native KaleidoscopeCheckResult classify_with(long j, String str, KaleidoscopeMatcher kaleidoscopeMatcher);

    public static final native int destroy(long j);

    private final long getNativeObject() {
        return AnonymousClass001.A07(this.nativeObject$delegate.getValue());
    }

    private final long getNativeObjectInstance() {
        return getNativeObject();
    }

    public static final native long init(int i);

    public static final native KaleidoscopeCheckResult lite_check(String str, List list);

    public static final native KaleidoscopeCheckResult lite_check_buf(ByteBuffer byteBuffer, List list);

    public static final native boolean match_any(long j, String str, List list, List list2);

    public KaleidoscopeCheckResult check(String str) throws FileNotFoundException {
        C24750yX.A0G(str, 0);
        KaleidoscopeCheckResult kaleidoscopeCheckResultCheck = check(getNativeObject(), str);
        if (kaleidoscopeCheckResultCheck != null) {
            return kaleidoscopeCheckResultCheck;
        }
        throw new FileNotFoundException(str);
    }

    public final KaleidoscopeCheckResult classifyBuf(ByteBuffer byteBuffer, String str, int i) throws C52281Pjo, FileNotFoundException {
        C24750yX.A0G(byteBuffer, 0);
        List listEmptyList = Collections.emptyList();
        C24750yX.A0C(listEmptyList);
        KaleidoscopeCheckResult kaleidoscopeCheckResultClassifyBufWith = classifyBufWith(byteBuffer, new KaleidoscopeMatcher(listEmptyList, AbstractC16250gj.A1F(str), i));
        if (kaleidoscopeCheckResultClassifyBufWith.score >= 0) {
            return kaleidoscopeCheckResultClassifyBufWith;
        }
        throw new C52281Pjo(kaleidoscopeCheckResultClassifyBufWith.errorMsg);
    }

    public final KaleidoscopeCheckResult classifyBufWith(ByteBuffer byteBuffer, KaleidoscopeMatcher kaleidoscopeMatcher) throws C52281Pjo, FileNotFoundException {
        C24750yX.A0I(byteBuffer, kaleidoscopeMatcher);
        KaleidoscopeCheckResult kaleidoscopeCheckResultClassify_buf_with = classify_buf_with(getNativeObject(), byteBuffer, kaleidoscopeMatcher);
        if (kaleidoscopeCheckResultClassify_buf_with == null) {
            throw new FileNotFoundException();
        }
        if (kaleidoscopeCheckResultClassify_buf_with.score >= 0) {
            return kaleidoscopeCheckResultClassify_buf_with;
        }
        throw new C52281Pjo(kaleidoscopeCheckResultClassify_buf_with.errorMsg);
    }

    public final KaleidoscopeCheckResult classifyWith(String str, KaleidoscopeMatcher kaleidoscopeMatcher) throws C52281Pjo, FileNotFoundException {
        C24750yX.A0I(str, kaleidoscopeMatcher);
        KaleidoscopeCheckResult kaleidoscopeCheckResultClassify_with = classify_with(getNativeObject(), str, kaleidoscopeMatcher);
        if (kaleidoscopeCheckResultClassify_with == null) {
            throw new FileNotFoundException(str);
        }
        if (kaleidoscopeCheckResultClassify_with.score >= 0) {
            return kaleidoscopeCheckResultClassify_with;
        }
        throw new C52281Pjo(kaleidoscopeCheckResultClassify_with.errorMsg);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (Companion) {
            if (getNativeObject() != 0) {
                destroy(getNativeObject());
            }
        }
    }

    public boolean matchAny(String str, List list, List list2) {
        C24750yX.A0G(str, 0);
        return match_any(getNativeObject(), str, list, list2);
    }

    public KaleidoscopeCheckResult classify(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        return classify(str, str2, str3, 0);
    }

    @Override // p000X.InterfaceC56067RvH
    public KaleidoscopeCheckResult classify(File file, String str) {
        C24750yX.A0G(file, 0);
        return classify(file, str, 0);
    }

    public KaleidoscopeCheckResult classify(String str, String str2, String str3, int i) throws C52281Pjo, FileNotFoundException {
        C24750yX.A0G(str, 0);
        KaleidoscopeCheckResult kaleidoscopeCheckResultClassify = classify(getNativeObject(), str, str2, str3, i);
        if (kaleidoscopeCheckResultClassify != null) {
            if (kaleidoscopeCheckResultClassify.score >= 0) {
                return kaleidoscopeCheckResultClassify;
            }
            throw new C52281Pjo(kaleidoscopeCheckResultClassify.errorMsg);
        }
        throw new FileNotFoundException(str);
    }

    public KaleidoscopeCheckResult classify(File file, String str, int i) throws IOException {
        String strSubstring;
        C24750yX.A0G(file, 0);
        String canonicalPath = file.getCanonicalPath();
        if (canonicalPath == null) {
            strSubstring = null;
        } else {
            int iLastIndexOf = canonicalPath.lastIndexOf(46);
            if (iLastIndexOf >= 0) {
                strSubstring = canonicalPath.substring(iLastIndexOf);
            } else {
                strSubstring = "";
            }
        }
        C24750yX.A0F(canonicalPath);
        return classify(canonicalPath, strSubstring, str, i);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private final KaleidoscopeCheckResult check(long j, String str) {
            return Kaleidoscope.check(j, str);
        }

        private final KaleidoscopeCheckResult classify(long j, String str, String str2, String str3, int i) {
            return Kaleidoscope.classify(j, str, str2, str3, i);
        }

        private final KaleidoscopeCheckResult classify_buf_with(long j, ByteBuffer byteBuffer, KaleidoscopeMatcher kaleidoscopeMatcher) {
            return Kaleidoscope.classify_buf_with(j, byteBuffer, kaleidoscopeMatcher);
        }

        private final KaleidoscopeCheckResult classify_with(long j, String str, KaleidoscopeMatcher kaleidoscopeMatcher) {
            return Kaleidoscope.classify_with(j, str, kaleidoscopeMatcher);
        }

        private final long createNativeObject(int i) {
            return Kaleidoscope.init(i);
        }

        private final int destroy(long j) {
            return Kaleidoscope.destroy(j);
        }

        private final long getNativeObjectInstance() {
            long jInit;
            long j = Kaleidoscope.nativeObject;
            if (j != 0) {
                return j;
            }
            synchronized (Kaleidoscope.nativeObjectLock) {
                jInit = Kaleidoscope.nativeObject;
                if (jInit == 0) {
                    jInit = Kaleidoscope.init(0);
                    Kaleidoscope.nativeObject = jInit;
                }
            }
            return jInit;
        }

        private final long init(int i) {
            return Kaleidoscope.init(i);
        }

        private final KaleidoscopeCheckResult lite_check(String str, List list) {
            return Kaleidoscope.lite_check(str, list);
        }

        private final KaleidoscopeCheckResult lite_check_buf(ByteBuffer byteBuffer, List list) {
            return Kaleidoscope.lite_check_buf(byteBuffer, list);
        }

        private final boolean match_any(long j, String str, List list, List list2) {
            return Kaleidoscope.match_any(j, str, list, list2);
        }

        public final C53006Pxj classifyWith() {
            return new C53006Pxj();
        }

        public final KaleidoscopeCheckResult liteCheck(String str, List list) throws C52281Pjo, FileNotFoundException {
            C24750yX.A0G(str, 0);
            KaleidoscopeCheckResult kaleidoscopeCheckResultLite_check = Kaleidoscope.lite_check(str, list);
            if (kaleidoscopeCheckResultLite_check == null) {
                throw new FileNotFoundException(str);
            }
            if (kaleidoscopeCheckResultLite_check.score >= 0) {
                return kaleidoscopeCheckResultLite_check;
            }
            throw new C52281Pjo(kaleidoscopeCheckResultLite_check.errorMsg);
        }

        public final KaleidoscopeCheckResult liteCheckBuf(ByteBuffer byteBuffer, List list) throws C52281Pjo, IOException {
            C24750yX.A0G(byteBuffer, 0);
            KaleidoscopeCheckResult kaleidoscopeCheckResultLite_check_buf = Kaleidoscope.lite_check_buf(byteBuffer, list);
            if (kaleidoscopeCheckResultLite_check_buf == null) {
                throw AnonymousClass001.A0H("Failed to check buffer");
            }
            if (kaleidoscopeCheckResultLite_check_buf.score >= 0) {
                return kaleidoscopeCheckResultLite_check_buf;
            }
            throw new C52281Pjo(kaleidoscopeCheckResultLite_check_buf.errorMsg);
        }

        public Companion() {
        }

        public final KaleidoscopeCheckResult liteCheck(File file, List list) {
            C24750yX.A0G(file, 0);
            return liteCheck(AbstractC44811L6q.A0e(file), list);
        }
    }

    public final class KaleidoscopeCheckResult implements InterfaceC55537Rk4 {
        public int errorCode;
        public String errorMsg;
        public List extensions;
        public String mimeType;
        public long reason;
        public int score;

        public KaleidoscopeCheckResult(String str) {
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            this.extensions = listEmptyList;
            this.mimeType = "application/octet-stream";
            this.errorMsg = str;
        }

        public String error() {
            return this.errorMsg;
        }

        public final int errorCode() {
            return this.errorCode;
        }

        public final List getExtensions() {
            return this.extensions;
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public long getReason() {
            return this.reason;
        }

        public int getScore() {
            return this.score;
        }

        public boolean matchExtension(String str) {
            C24750yX.A0G(str, 0);
            return this.extensions.contains(str);
        }

        public boolean matchMimeType(String str) {
            C24750yX.A0G(str, 0);
            return C24750yX.areEqual(this.mimeType, str);
        }

        public KaleidoscopeCheckResult(String str, String str2, int i, long j) {
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            this.extensions = listEmptyList;
            this.mimeType = "application/octet-stream";
            if (str != null) {
                this.extensions = AbstractC12100Xa.A0m(C18O.A0w(str, "/", 0));
                if (str2 != null) {
                    this.mimeType = str2;
                }
                this.score = i;
                this.reason = j;
            }
        }

        public KaleidoscopeCheckResult(int i, String str) {
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            this.extensions = listEmptyList;
            this.mimeType = "application/octet-stream";
            this.errorCode = i;
            this.errorMsg = str;
        }
    }

    public final class KaleidoscopeMatcher {
        public final List extensions;
        public final int flags;
        public final List mimetypes;

        public KaleidoscopeMatcher(List list, List list2, int i) {
            C18P.A1I(list, list2);
            this.extensions = list;
            this.mimetypes = list2;
            this.flags = i;
        }

        public final List extensions() {
            return this.extensions;
        }

        public final int flags() {
            return this.flags;
        }

        public final List mimetypes() {
            return this.mimetypes;
        }

        public /* synthetic */ KaleidoscopeMatcher(List list, List list2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Collections.emptyList() : list, (i2 & 2) != 0 ? Collections.emptyList() : list2, (i2 & 4) != 0 ? 0 : i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public KaleidoscopeMatcher() {
            byte b = 0 == true ? 1 : 0;
            this(null, b, 0, 7, 0 == true ? 1 : 0);
        }
    }

    public final KaleidoscopeCheckResult classifyWith(File file, KaleidoscopeMatcher kaleidoscopeMatcher) throws IOException {
        C24750yX.A0I(file, kaleidoscopeMatcher);
        String canonicalPath = file.getCanonicalPath();
        C24750yX.A0F(canonicalPath);
        return classifyWith(canonicalPath, kaleidoscopeMatcher);
    }
}
