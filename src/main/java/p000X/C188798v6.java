package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.8v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188798v6 {
    public int A00;
    public int A01;
    public EnumC51013OiX A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final int A0E;

    public C188798v6(int i) {
        EnumC51013OiX enumC51013OiX = EnumC51013OiX.A09;
        this.A0E = i;
        this.A01 = 0;
        this.A00 = 0;
        this.A08 = "";
        this.A03 = "";
        this.A07 = "";
        this.A04 = "";
        this.A06 = "";
        this.A02 = enumC51013OiX;
        this.A09 = "";
        this.A0A = "";
    }

    public final void A00(InterfaceC163877lC interfaceC163877lC) {
        interfaceC163877lC.AQ9("VideoMetadata", TraceFieldType.Duration, String.valueOf(this.A0E));
        interfaceC163877lC.AQ9("VideoMetadata", "streamingFormat", this.A08);
        interfaceC163877lC.AQ9("VideoMetadata", "streamType", "");
        interfaceC163877lC.AQ9("VideoMetadata", "mWidth", String.valueOf(this.A01));
        interfaceC163877lC.AQ9("VideoMetadata", "mHeight", String.valueOf(this.A00));
        interfaceC163877lC.AQ9("VideoMetadata", "mUnappliedRotation", String.valueOf(0));
        String str = this.A03;
        if (str != null) {
            interfaceC163877lC.AQ9("VideoMetadata", "mCurrentStreamFormatDescription", str);
        }
        String str2 = this.A07;
        if (str2 != null) {
            interfaceC163877lC.AQ9("VideoMetadata", "mResolutionMos", str2);
        }
        String str3 = this.A04;
        if (str3 != null) {
            interfaceC163877lC.AQ9("VideoMetadata", "mMosConfidence", str3);
        }
        String str4 = this.A06;
        if (str4 != null) {
            interfaceC163877lC.AQ9("VideoMetadata", "mResolutionCsvqm", str4);
        }
        interfaceC163877lC.AQ9("VideoMetadata", "mAudioChannelLayout", this.A02.toString());
        interfaceC163877lC.AQ9("VideoMetadata", "mIsProtectedContent", String.valueOf(this.A0C));
    }
}
