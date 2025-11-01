package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.io.File;
import java.io.IOException;

@Deprecated(since = "Use SecureFile insteadhttps://www.internalfb.com/intern/wiki/Mobile-secure-framework/strict-file/")
/* renamed from: X.0Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08220Ee extends File {
    public final AbstractC16980jR mLocationScope;

    public boolean A00(boolean z) {
        if (z) {
            String str = this.mLocationScope.A00;
            File file = new File(str);
            if (!file.exists()) {
                throw AnonymousClass001.A0V(StringFormatUtil.formatStrLocaleSafe("FileLocationScope's path \n%s\n does not exist.", str));
            }
            if (!file.isDirectory()) {
                throw AnonymousClass001.A0V(StringFormatUtil.formatStrLocaleSafe("FileLocationScope should contain a directory path but its path \n%s\n is not.", str));
            }
        }
        try {
            return getCanonicalPath().startsWith(this.mLocationScope.A00);
        } catch (IOException unused) {
            return false;
        }
    }

    public C08220Ee(AbstractC16980jR abstractC16980jR, File file, boolean z) {
        try {
            super(file.getPath().isEmpty() ? file.getPath() : file.getCanonicalPath());
            this.mLocationScope = abstractC16980jR;
            if (!A00(z)) {
                throw AnonymousClass001.A0V(StringFormatUtil.formatStrLocaleSafe("You are operating the StrictFile with the absolute path: \n%s\nHowever, the path does not locate inside the defined location scope: \n%s\n", file.getAbsolutePath(), abstractC16980jR.A00));
            }
        } catch (IOException unused) {
            throw AnonymousClass001.A0V(StringFormatUtil.formatStrLocaleSafe("StrictFile cannot resolve the file's canonical path. Please make sure the path is legit. The file's absolute path is: \n%s\n", file.getAbsolutePath()));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C08220Ee(AbstractC16980jR abstractC16980jR, String str) throws IOException {
        String canonicalPath;
        File fileA0G = AnonymousClass001.A0G(str);
        try {
            if (fileA0G.getPath().isEmpty()) {
                canonicalPath = fileA0G.getPath();
            } else {
                canonicalPath = fileA0G.getCanonicalPath();
            }
            super(canonicalPath);
            this.mLocationScope = abstractC16980jR;
            if (A00(true)) {
            } else {
                throw AnonymousClass001.A0V(StringFormatUtil.formatStrLocaleSafe("You are operating the StrictFile with the absolute path: \n%s\nHowever, the path does not locate inside the defined location scope: \n%s\n", fileA0G.getAbsolutePath(), abstractC16980jR.A00));
            }
        } catch (IOException unused) {
            throw AnonymousClass001.A0V(StringFormatUtil.formatStrLocaleSafe("StrictFile cannot resolve the file's canonical path. Please make sure the path is legit. The file's absolute path is: \n%s\n", fileA0G.getAbsolutePath()));
        }
    }
}
