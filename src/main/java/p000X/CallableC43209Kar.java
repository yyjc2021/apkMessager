package p000X;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;

/* renamed from: X.Kar, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CallableC43209Kar implements Callable {
    public final FbUserSession A00;
    public final MediaResource A01;
    public final /* synthetic */ C40728JPx A02;

    public CallableC43209Kar(FbUserSession fbUserSession, C40728JPx c40728JPx, MediaResource mediaResource) {
        this.A02 = c40728JPx;
        this.A00 = fbUserSession;
        this.A01 = mediaResource;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ba, code lost:
    
        if (r1.outHeight > 0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        Uri uri;
        EnumC39795Iv2 enumC39795Iv2;
        EnumC39795Iv2 enumC39795Iv22;
        L9Q l9qA02;
        File file;
        C40728JPx c40728JPx = this.A02;
        MediaResource mediaResource = this.A01;
        try {
            L9O l9o = (L9O) c40728JPx.A00.get();
            uri = mediaResource.A0G;
            l9qA02 = l9o.A02(uri, C0RG.A00);
            try {
                file = l9qA02.A00;
            } catch (IOException unused) {
            } catch (Throwable th) {
                l9qA02.A00();
                throw th;
            }
        } catch (IOException unused2) {
        }
        if (!file.exists() || file.length() <= 0) {
            if (file.exists() && file.length() <= 0) {
                enumC39795Iv2 = EnumC39795Iv2.A02;
            }
            l9qA02.A00();
            synchronized (C0RC.class) {
            }
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            uri = mediaResource.A0G;
            String path = uri.getPath();
            if (path == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0F(absolutePath);
            C24750yX.A0G(absolutePath, 1);
            boolean zStartsWith = path.startsWith(absolutePath);
            String externalStorageState = Environment.getExternalStorageState();
            if (!"mounted".equals(externalStorageState)) {
                boolean z = "mounted_ro".equals(externalStorageState);
                enumC39795Iv2 = (!zStartsWith || z) ? EnumC39795Iv2.A04 : EnumC39795Iv2.A03;
            }
            enumC39795Iv22 = EnumC39795Iv2.A05;
            if (enumC39795Iv2 == enumC39795Iv22) {
                return enumC39795Iv2;
            }
            if (mediaResource.A0R == C5VO.A0G && (mediaResource.A04 <= 0 || mediaResource.A00 <= 0)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                try {
                    BitmapFactory.decodeFile(uri.getPath(), options);
                    if (options.outWidth > 0) {
                    }
                } catch (IllegalArgumentException e) {
                    if (!"Width (0) and height (0) cannot be <= 0".equals(e.getMessage())) {
                        throw e;
                    }
                }
                return EnumC39795Iv2.A02;
            }
            return enumC39795Iv22;
        }
        enumC39795Iv2 = EnumC39795Iv2.A05;
        l9qA02.A00();
        enumC39795Iv22 = EnumC39795Iv2.A05;
        if (enumC39795Iv2 == enumC39795Iv22) {
        }
    }
}
