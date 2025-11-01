package p000X;

import java.io.Serializable;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H9G implements Serializable {
    public String mAttachmentCaption;
    public String mNamespace;
    public boolean mSendMessageByServer;
    public MFN mUploadType;
    public String mExpectedResponseDataKey = "media_id";
    public boolean mUploadOriginalMedia = false;
    public Map mApiParams = AnonymousClass001.A0w();

    public H9G(MFN mfn, String str, String str2, boolean z) {
        this.mUploadType = mfn;
        this.mNamespace = str;
        this.mSendMessageByServer = z;
        this.mAttachmentCaption = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
