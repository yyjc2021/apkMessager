package p000X;

import android.content.Context;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;

/* renamed from: X.Jby, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41089Jby {
    public static File A00(Context context, ThreadKey threadKey, String str) {
        Preconditions.checkNotNull(threadKey);
        Preconditions.checkNotNull(str);
        try {
            Preconditions.checkNotNull(context);
            Preconditions.checkNotNull(threadKey);
            Preconditions.checkNotNull(context);
            File fileAZT = AbstractC28831Gk.A00(context).AZT(null, 1923603434);
            if (!fileAZT.exists() && !fileAZT.mkdir()) {
                throw AnonymousClass001.A0H(StringFormatUtil.formatStrLocaleSafe("Failed to create ROOT attachment directory for encrypted attachments (%s).", fileAZT.getAbsolutePath()));
            }
            File file = new File(fileAZT, threadKey.A0z());
            if (file.exists() || file.mkdir()) {
                return new File(file, str);
            }
            throw AnonymousClass001.A0H(StringFormatUtil.formatStrLocaleSafe("Failed to create encrypted attachment directory %s for thread %s.", file.getAbsolutePath(), threadKey.toString()));
        } catch (IOException e) {
            C18960nH.A05(C41089Jby.class, "File exception: ", e);
            return null;
        }
    }
}
