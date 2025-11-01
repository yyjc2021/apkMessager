package p000X;

import com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

/* renamed from: X.JcX */
/* loaded from: classes8.dex */
public final class C41122JcX {
    public static final ComponentQueryDiskCacheRecord A00(byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            Object object = new ObjectInputStream(byteArrayInputStream).readObject();
            C24750yX.A0K(object, "null cannot be cast to non-null type com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord");
            ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord = (ComponentQueryDiskCacheRecord) object;
            byteArrayInputStream.close();
            return componentQueryDiskCacheRecord;
        } finally {
        }
    }
}
