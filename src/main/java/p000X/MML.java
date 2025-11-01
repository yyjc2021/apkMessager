package p000X;

/* loaded from: classes9.dex */
public final class MML extends IllegalStateException {
    public long mAvailableBytes;
    public boolean mIsTemporaryFile;
    public MXG mMediaDataToUpload;
    public MXG mOriginalMediaData;

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("data:");
        sbA0k.append(this.mMediaDataToUpload);
        MXG mxg = this.mOriginalMediaData;
        if (mxg != null) {
            sbA0k.append(",original:");
            sbA0k.append(mxg);
        }
        sbA0k.append(",space:");
        sbA0k.append(AbstractC26438CdT.A00(this.mAvailableBytes));
        sbA0k.append(",temp:");
        sbA0k.append(this.mIsTemporaryFile);
        return AbstractC10760Rg.A0k("The file is not present! (", sbA0k.toString(), ")");
    }
}
