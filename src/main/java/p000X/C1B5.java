package p000X;

import android.os.Parcelable;
import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.1B5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1B5 {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public ViewerContext A00() {
        String str = this.A05;
        Parcelable.Creator creator = ViewerContext.CREATOR;
        return (str == null || str.length() == 0) ? ViewerContext.A01 : new ViewerContext(this);
    }

    public void A01(ViewerContext viewerContext) {
        this.A05 = viewerContext.mUserId;
        this.A01 = viewerContext.mAuthToken;
        this.A02 = viewerContext.mSessionCookiesString;
        this.A0A = viewerContext.mIsPageContext;
        this.A0C = viewerContext.mIsTimelineViewAsContext;
        this.A07 = viewerContext.mIsContextualProfileContext;
        this.A09 = viewerContext.mIsPPlusContinuityModeContext;
        this.A08 = viewerContext.mIsGroupsAnonymousVoice;
        this.A04 = viewerContext.mSessionSecret;
        this.A03 = viewerContext.mSessionKey;
        this.A06 = viewerContext.mUsername;
        this.A00 = viewerContext.A00;
        this.A0B = viewerContext.mIsRoomGuestContext;
    }
}
