package p000X;

import android.media.MediaCodec;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.PkX */
/* loaded from: classes10.dex */
public abstract class AbstractC52316PkX extends Exception {
    public int mErrorCode;
    public Map mExtras;

    public AbstractC52316PkX(int i, Throwable th) {
        super(th.getMessage(), th);
        this.mErrorCode = i;
        if (th instanceof AbstractC52316PkX) {
            A05(((AbstractC52316PkX) th).mExtras);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A03(AbstractC52316PkX abstractC52316PkX, Object obj) {
        MediaCodec.CodecException codecException = (MediaCodec.CodecException) obj;
        abstractC52316PkX.A04("codec_error_code", String.valueOf(codecException.getErrorCode()));
        abstractC52316PkX.A04("isRecoverable", String.valueOf(codecException.isRecoverable()));
        abstractC52316PkX.A04("isTransient", String.valueOf(codecException.isTransient()));
    }

    public final void A04(String str, String str2) {
        Map map = this.mExtras;
        if (map == null) {
            map = new HashMap(1);
            this.mExtras = map;
        }
        map.put(str, str2);
    }

    public final void A05(Map map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        Map map2 = this.mExtras;
        if (map2 == null) {
            map2 = new HashMap(map.size());
            this.mExtras = map2;
        }
        map2.putAll(map);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage() != null ? super.getMessage() : String.format(null, "[ErrorCode=%d]", AnonymousClass001.A1Z(this.mErrorCode));
    }

    public AbstractC52316PkX(String str, Throwable th, int i) {
        super(str, th);
        this.mErrorCode = i;
        if (th instanceof AbstractC52316PkX) {
            A05(((AbstractC52316PkX) th).mExtras);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public AbstractC52316PkX(int i, String str) {
        super(str);
        this.mErrorCode = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
