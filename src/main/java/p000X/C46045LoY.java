package p000X;

import android.content.ContentResolver;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import com.google.common.p123io.Closeables;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.LoY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46045LoY extends AbstractC90994Mq {
    public ContentResolver A00;
    public MediaResource A01;
    public String A02;

    @Override // p000X.AbstractC90994Mq
    public long A00() {
        MediaResource mediaResource = this.A01;
        if (GGQ.A00(mediaResource.A0G).intValue() != 1) {
            return -1L;
        }
        String path = mediaResource.A0G.getPath();
        Preconditions.checkNotNull(path);
        return AnonymousClass001.A0G(path).length();
    }

    @Override // p000X.AbstractC90994Mq
    public String A01() {
        return null;
    }

    @Override // p000X.AbstractC90994Mq
    public String A02() {
        return this.A02;
    }

    @Override // p000X.AbstractC90994Mq
    public String A03() {
        return "binary";
    }

    @Override // p000X.AbstractC90994Mq
    public void A04(OutputStream outputStream) throws FileNotFoundException {
        MediaResource mediaResource = this.A01;
        int iIntValue = GGQ.A00(mediaResource.A0G).intValue();
        if (iIntValue == 1) {
            String path = mediaResource.A0G.getPath();
            Preconditions.checkNotNull(path);
            new C101564oY(AnonymousClass001.A0G(path)).A01(outputStream);
        } else {
            if (iIntValue != 0) {
                throw AnonymousClass001.A0L("Unsupported scheme");
            }
            InputStream inputStreamOpenInputStream = this.A00.openInputStream(mediaResource.A0G);
            try {
                Preconditions.checkNotNull(inputStreamOpenInputStream);
                AbstractC112445Ot.A00(inputStreamOpenInputStream, outputStream);
            } finally {
                Closeables.A01(inputStreamOpenInputStream);
            }
        }
    }
}
