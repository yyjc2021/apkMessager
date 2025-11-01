package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.externalsharehscrollbuttons.addtostory.AddToStoryHScrollButtonImplementation;
import com.facebook.messaging.publicchats.plugins.externalsharehscrollbuttons.sharetofacebook.ShareToFacebookHScrollButtonImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHp */
/* loaded from: classes6.dex */
public final class C27993DHp implements E9E {
    public int A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4H2 A03;
    public ThreadSummary A04;
    public C1YE A05;
    public MigColorScheme A06;
    public String A07;
    public String A08;
    public CopyLinkHscrollButtonImplementation A09;
    public NativeShareSheetHscrollButtonImplementation A0A;
    public AddToStoryHScrollButtonImplementation A0B;
    public ShareToFacebookHScrollButtonImplementation A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public String[] A0H;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040 A[Catch: Exception -> 0x0045, all -> 0x004b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0045, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0040, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A04;
                        String str = this.A07;
                        if (threadSummary == null || str == null) {
                            this.A0D = C1Y5.A03;
                        } else {
                            this.A09 = AbstractC26336Cbn.A00(this.A02, threadSummary, this.A06, str, this.A08);
                            this.A0D = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040 A[Catch: Exception -> 0x0045, all -> 0x004b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0045, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0040, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A04;
                        String str = this.A07;
                        if (threadSummary == null || str == null) {
                            this.A0E = C1Y5.A03;
                        } else {
                            this.A0A = AbstractC26337Cbo.A00(this.A02, threadSummary, this.A06, str, this.A08);
                            this.A0E = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        ThreadSummary threadSummary;
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.publicchats.externalsharehscrollbuttons.addtostory.AddToStoryHScrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.externalsharehscrollbuttons.PublicchatsExternalsharehscrollbuttonsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26695Ci3.A00 != i || (bool = AbstractC26695Ci3.A01) == null) ? AbstractC26695Ci3.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (!zA00 || (threadSummary = this.A04) == null) {
                        this.A0F = C1Y5.A03;
                    } else {
                        MigColorScheme migColorScheme = this.A06;
                        FbUserSession fbUserSession = this.A02;
                        C18O.A1L(migColorScheme, 1, fbUserSession);
                        AddToStoryHScrollButtonImplementation addToStoryHScrollButtonImplementation = new AddToStoryHScrollButtonImplementation();
                        addToStoryHScrollButtonImplementation.A04 = migColorScheme;
                        addToStoryHScrollButtonImplementation.A03 = threadSummary;
                        addToStoryHScrollButtonImplementation.A00 = fbUserSession;
                        addToStoryHScrollButtonImplementation.A02 = C273518x.A00(69123);
                        addToStoryHScrollButtonImplementation.A01 = AbstractC22354AkF.A0I();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0B = addToStoryHScrollButtonImplementation;
                        this.A0F = C1Y5.A02;
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TRY_LEAVE, TryCatch #1 {Exception -> 0x0061, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:54:0x0036, B:57:0x003e, B:59:0x0055, B:60:0x005c, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:72:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.publicchats.externalsharehscrollbuttons.sharetofacebook.ShareToFacebookHScrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.externalsharehscrollbuttons.PublicchatsExternalsharehscrollbuttonsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26695Ci3.A00 != i || (bool = AbstractC26695Ci3.A01) == null) ? AbstractC26695Ci3.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A04;
                        String str = this.A07;
                        if (threadSummary == null || str == null) {
                            this.A0G = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A02;
                            MigColorScheme migColorScheme = this.A06;
                            C24750yX.A0H(fbUserSession, 1, migColorScheme);
                            ShareToFacebookHScrollButtonImplementation shareToFacebookHScrollButtonImplementation = new ShareToFacebookHScrollButtonImplementation();
                            shareToFacebookHScrollButtonImplementation.A00 = fbUserSession;
                            shareToFacebookHScrollButtonImplementation.A02 = migColorScheme;
                            shareToFacebookHScrollButtonImplementation.A01 = threadSummary;
                            shareToFacebookHScrollButtonImplementation.A03 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0C = shareToFacebookHScrollButtonImplementation;
                            this.A0G = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    @Override // p000X.E9E
    public C79053lt Acm(C41681s6 c41681s6, String str) {
        C79053lt c79053ltA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.communitymessaging.externalsharehscrollbutton.ExternalShareHscrollButtonInterfaceSpec", "getButton");
        try {
            try {
                try {
                    if (str.equals("SHARE_TO_FACEBOOK") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.externalsharehscrollbuttons.sharetofacebook.ShareToFacebookHScrollButtonImplementation", "getButton");
                        ShareToFacebookHScrollButtonImplementation shareToFacebookHScrollButtonImplementation = this.A0C;
                        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
                        c79063luA05.A2R(shareToFacebookHScrollButtonImplementation.A00);
                        c79063luA05.A2S(EnumC34141dR.A0A);
                        c79063luA05.A2P();
                        c79063luA05.A2Y(shareToFacebookHScrollButtonImplementation.A02);
                        Context context = c41681s6.A0C;
                        AbstractC22364AkP.A16(c79063luA05, C18N.A0t(context, 2132033003));
                        c79063luA05.A2L(context.getString(2132033002));
                        AbstractC22356AkH.A1L(c79063luA05, C29974E3p.A00(shareToFacebookHScrollButtonImplementation, c41681s6, 42));
                        c79063luA05.A2A("hscroll_copy_link_button");
                        c79053ltA00 = c79063luA05.A2O();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ADD_TO_STORY") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.externalsharehscrollbuttons.addtostory.AddToStoryHScrollButtonImplementation", "getButton");
                        AddToStoryHScrollButtonImplementation addToStoryHScrollButtonImplementation = this.A0B;
                        C79063lu c79063luA052 = C79053lt.A05(c41681s6);
                        c79063luA052.A2R(addToStoryHScrollButtonImplementation.A00);
                        c79063luA052.A2S(EnumC34141dR.A3T);
                        c79063luA052.A2P();
                        c79063luA052.A2Y(addToStoryHScrollButtonImplementation.A04);
                        Context context2 = c41681s6.A0C;
                        AbstractC22364AkP.A16(c79063luA052, C18N.A0t(context2, 2132018013));
                        c79063luA052.A2L(context2.getString(2132018012));
                        AbstractC22356AkH.A1L(c79063luA052, C29974E3p.A00(addToStoryHScrollButtonImplementation, c41681s6, 41));
                        c79063luA052.A2A("hscroll_add_to_story_button");
                        c79053ltA00 = c79063luA052.A2O();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COPY_LINK") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A09.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("NATIVE_SHARE_SHEET") || !A01()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0A.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c79053ltA00;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // p000X.E9E
    public String[] B1f() {
        String[] strArr = this.A0H;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
            int i3 = A1N;
            if (A02()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A00()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            this.A00 = i5;
            i2 = i5;
        }
        String[] strArr2 = new String[i2];
        int i6 = 0;
        if (A03()) {
            strArr2[0] = "SHARE_TO_FACEBOOK";
            i6 = 1;
        }
        if (A02()) {
            strArr2[i6] = "ADD_TO_STORY";
            i6++;
        }
        if (A00()) {
            strArr2[i6] = "COPY_LINK";
            i6++;
        }
        if (A01()) {
            strArr2[i6] = "NATIVE_SHARE_SHEET";
        }
        this.A0H = strArr2;
        return strArr2;
    }
}
