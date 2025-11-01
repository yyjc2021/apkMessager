package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativemessagingapp.NativeMessagingAppHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.qrcode.QRCodeHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoinstagram.ShareToInstagramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetopage.ShareToPageHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetostory.ShareToStoryHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetowhatsapp.ShareToWhatsAppHscrollButtonImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHr */
/* loaded from: classes6.dex */
public final class C27995DHr implements E9E {
    public int A00;
    public C0X0 A01;
    public Pj8 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadSummary A05;
    public C1YE A06;
    public MigColorScheme A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public CopyLinkHscrollButtonImplementation A0C;
    public NativeMessagingAppHscrollButtonImplementation A0D;
    public NativeShareSheetHscrollButtonImplementation A0E;
    public QRCodeHscrollButtonImplementation A0F;
    public ShareToInstagramHscrollButtonImplementation A0G;
    public ShareToLineHscrollButtonImplementation A0H;
    public ShareToPageHscrollButtonImplementation A0I;
    public ShareToStoryHscrollButtonImplementation A0J;
    public ShareToTelegramHscrollButtonImplementation A0K;
    public ShareToWhatsAppHscrollButtonImplementation A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public String[] A0W;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040 A[Catch: Exception -> 0x0045, all -> 0x004b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0045, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0040, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        if (threadSummary == null || str == null) {
                            this.A0M = C1Y5.A03;
                        } else {
                            this.A0C = AbstractC26336Cbn.A00(this.A03, threadSummary, this.A07, str, this.A0B);
                            this.A0M = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:46:0x002f, B:47:0x0051, B:41:0x0021), top: B:59:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.nativemessagingapp.NativeMessagingAppHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        if (threadSummary == null || str == null) {
                            this.A0N = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A0B;
                            FbUserSession fbUserSession = this.A03;
                            C18O.A1N(migColorScheme, 1, fbUserSession);
                            NativeMessagingAppHscrollButtonImplementation nativeMessagingAppHscrollButtonImplementation = new NativeMessagingAppHscrollButtonImplementation();
                            nativeMessagingAppHscrollButtonImplementation.A02 = migColorScheme;
                            nativeMessagingAppHscrollButtonImplementation.A01 = threadSummary;
                            nativeMessagingAppHscrollButtonImplementation.A03 = str;
                            nativeMessagingAppHscrollButtonImplementation.A04 = str2;
                            nativeMessagingAppHscrollButtonImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0D = nativeMessagingAppHscrollButtonImplementation;
                            this.A0N = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040 A[Catch: Exception -> 0x0045, all -> 0x004b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0045, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0040, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        if (threadSummary == null || str == null) {
                            this.A0O = C1Y5.A03;
                        } else {
                            this.A0E = AbstractC26337Cbo.A00(this.A03, threadSummary, this.A07, str, this.A0B);
                            this.A0O = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0055 A[Catch: Exception -> 0x005a, all -> 0x0060, TRY_LEAVE, TryCatch #1 {Exception -> 0x005a, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x0031, B:46:0x0055, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.qrcode.QRCodeHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        FbUserSession fbUserSession = this.A03;
                        if (threadSummary == null || str == null) {
                            this.A0P = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            C0X0 c0x0 = this.A01;
                            String str2 = this.A0B;
                            C18O.A1O(migColorScheme, 1, fbUserSession);
                            QRCodeHscrollButtonImplementation qRCodeHscrollButtonImplementation = new QRCodeHscrollButtonImplementation();
                            qRCodeHscrollButtonImplementation.A03 = migColorScheme;
                            qRCodeHscrollButtonImplementation.A00 = c0x0;
                            qRCodeHscrollButtonImplementation.A04 = str;
                            qRCodeHscrollButtonImplementation.A02 = threadSummary;
                            qRCodeHscrollButtonImplementation.A05 = str2;
                            qRCodeHscrollButtonImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0F = qRCodeHscrollButtonImplementation;
                            this.A0P = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:46:0x002f, B:47:0x0051, B:41:0x0021), top: B:59:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetoinstagram.ShareToInstagramHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        if (threadSummary == null || str == null) {
                            this.A0Q = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A0B;
                            FbUserSession fbUserSession = this.A03;
                            C18O.A1N(migColorScheme, 1, fbUserSession);
                            ShareToInstagramHscrollButtonImplementation shareToInstagramHscrollButtonImplementation = new ShareToInstagramHscrollButtonImplementation();
                            shareToInstagramHscrollButtonImplementation.A02 = migColorScheme;
                            shareToInstagramHscrollButtonImplementation.A01 = threadSummary;
                            shareToInstagramHscrollButtonImplementation.A03 = str;
                            shareToInstagramHscrollButtonImplementation.A04 = str2;
                            shareToInstagramHscrollButtonImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = shareToInstagramHscrollButtonImplementation;
                            this.A0Q = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TRY_LEAVE, TryCatch #1 {Exception -> 0x005d, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0058, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        if (threadSummary == null || str == null) {
                            this.A0R = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A0B;
                            Pj8 pj8 = this.A02;
                            FbUserSession fbUserSession = this.A03;
                            C24750yX.A0G(migColorScheme, 1);
                            AbstractC93754aD.A1M(pj8, fbUserSession);
                            ShareToLineHscrollButtonImplementation shareToLineHscrollButtonImplementation = new ShareToLineHscrollButtonImplementation();
                            shareToLineHscrollButtonImplementation.A03 = migColorScheme;
                            shareToLineHscrollButtonImplementation.A02 = threadSummary;
                            shareToLineHscrollButtonImplementation.A04 = str;
                            shareToLineHscrollButtonImplementation.A05 = str2;
                            shareToLineHscrollButtonImplementation.A00 = pj8;
                            shareToLineHscrollButtonImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = shareToLineHscrollButtonImplementation;
                            this.A0R = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x006c A[Catch: Exception -> 0x0071, all -> 0x0077, TRY_LEAVE, TryCatch #2 {Exception -> 0x0071, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:49:0x0027, B:53:0x003b, B:55:0x004a, B:57:0x006b, B:58:0x006c, B:47:0x0021), top: B:70:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetopage.ShareToPageHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 2);
                        if (threadSummary == null || str == null) {
                            this.A0S = C1Y5.A03;
                        } else {
                            C272118f.A01(82554);
                            if (C18N.A1X(C1CO.A08(), 36320283567603885L)) {
                                MigColorScheme migColorScheme = this.A07;
                                String str2 = this.A0B;
                                C24750yX.A0G(migColorScheme, 1);
                                ShareToPageHscrollButtonImplementation shareToPageHscrollButtonImplementation = new ShareToPageHscrollButtonImplementation();
                                shareToPageHscrollButtonImplementation.A02 = migColorScheme;
                                shareToPageHscrollButtonImplementation.A01 = threadSummary;
                                shareToPageHscrollButtonImplementation.A03 = str;
                                shareToPageHscrollButtonImplementation.A04 = str2;
                                shareToPageHscrollButtonImplementation.A00 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = shareToPageHscrollButtonImplementation;
                                this.A0S = C1Y5.A02;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x009b A[Catch: Exception -> 0x00a0, all -> 0x00a6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a0, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:50:0x0027, B:52:0x0039, B:54:0x004b, B:56:0x0053, B:58:0x005d, B:60:0x0070, B:61:0x009b, B:48:0x0021), top: B:73:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetostory.ShareToStoryHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        FbUserSession fbUserSession = this.A03;
                        String str = this.A09;
                        C24750yX.A0G(fbUserSession, 1);
                        C271818c c271818cA00 = C271818c.A00(82554);
                        if (threadSummary != null) {
                            c271818cA00.get();
                            if (!C18N.A1X(C1CO.A08(), 36320283567407274L)) {
                                C124505tc c124505tc = (C124505tc) c271818cA00.get();
                                if (str != null) {
                                    long j = Long.parseLong(str);
                                    if (Long.valueOf(j) == null || !AbstractC22360AkL.A0g(c124505tc.A00.A00, j).Ac4(108367878919028747L)) {
                                    }
                                }
                                this.A0T = C1Y5.A03;
                            }
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A08;
                            String str3 = this.A0B;
                            C24750yX.A0G(migColorScheme, 1);
                            ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation = new ShareToStoryHscrollButtonImplementation();
                            shareToStoryHscrollButtonImplementation.A03 = migColorScheme;
                            shareToStoryHscrollButtonImplementation.A02 = threadSummary;
                            shareToStoryHscrollButtonImplementation.A04 = str2;
                            shareToStoryHscrollButtonImplementation.A00 = fbUserSession;
                            shareToStoryHscrollButtonImplementation.A05 = str3;
                            shareToStoryHscrollButtonImplementation.A01 = C273518x.A00(83071);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = shareToStoryHscrollButtonImplementation;
                            this.A0T = C1Y5.A02;
                        } else {
                            this.A0T = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TRY_LEAVE, TryCatch #1 {Exception -> 0x005d, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0058, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        if (threadSummary == null || str == null) {
                            this.A0U = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A0B;
                            Pj8 pj8 = this.A02;
                            FbUserSession fbUserSession = this.A03;
                            C24750yX.A0G(migColorScheme, 1);
                            AbstractC93754aD.A1M(pj8, fbUserSession);
                            ShareToTelegramHscrollButtonImplementation shareToTelegramHscrollButtonImplementation = new ShareToTelegramHscrollButtonImplementation();
                            shareToTelegramHscrollButtonImplementation.A03 = migColorScheme;
                            shareToTelegramHscrollButtonImplementation.A02 = threadSummary;
                            shareToTelegramHscrollButtonImplementation.A04 = str;
                            shareToTelegramHscrollButtonImplementation.A05 = str2;
                            shareToTelegramHscrollButtonImplementation.A00 = pj8;
                            shareToTelegramHscrollButtonImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = shareToTelegramHscrollButtonImplementation;
                            this.A0U = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0U != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:46:0x002f, B:47:0x0051, B:41:0x0021), top: B:59:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetowhatsapp.ShareToWhatsAppHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A0A;
                        if (threadSummary == null || str == null) {
                            this.A0V = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A0B;
                            FbUserSession fbUserSession = this.A03;
                            C18O.A1N(migColorScheme, 1, fbUserSession);
                            ShareToWhatsAppHscrollButtonImplementation shareToWhatsAppHscrollButtonImplementation = new ShareToWhatsAppHscrollButtonImplementation();
                            shareToWhatsAppHscrollButtonImplementation.A02 = migColorScheme;
                            shareToWhatsAppHscrollButtonImplementation.A01 = threadSummary;
                            shareToWhatsAppHscrollButtonImplementation.A03 = str;
                            shareToWhatsAppHscrollButtonImplementation.A04 = str2;
                            shareToWhatsAppHscrollButtonImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0L = shareToWhatsAppHscrollButtonImplementation;
                            this.A0V = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0V != C1Y5.A03;
    }

    @Override // p000X.E9E
    public C79053lt Acm(C41681s6 c41681s6, String str) {
        C79053lt c79053ltA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.communitymessaging.externalsharehscrollbutton.ExternalShareHscrollButtonInterfaceSpec", "getButton");
        try {
            try {
                try {
                    if (str.equals("COPY_LINK") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0C.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_PAGE") && A06()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetopage.ShareToPageHscrollButtonImplementation", "getButton");
                        ShareToPageHscrollButtonImplementation shareToPageHscrollButtonImplementation = this.A0I;
                        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
                        c79063luA05.A2R(shareToPageHscrollButtonImplementation.A00);
                        c79063luA05.A2S(EnumC34141dR.A1P);
                        c79063luA05.A2P();
                        c79063luA05.A2Y(shareToPageHscrollButtonImplementation.A02);
                        C41731sB c41731sB = c41681s6.A0E;
                        AbstractC22364AkP.A16(c79063luA05, AbstractC22363AkO.A0n(c41731sB, 2132033013));
                        AbstractC22354AkF.A1T(c79063luA05, c41731sB, 2132033013);
                        C29969E3k.A00(c79063luA05, c41681s6, shareToPageHscrollButtonImplementation, 25);
                        c79053ltA00 = c79063luA05.A2O();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("NATIVE_MESSAGING_APP") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.nativemessagingapp.NativeMessagingAppHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0D.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("NATIVE_SHARE_SHEET") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0E.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("QR_CODE") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.qrcode.QRCodeHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0F.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_INSTAGRAM") && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetoinstagram.ShareToInstagramHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0G.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_LINE") && A05()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0H.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_STORY") && A07()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetostory.ShareToStoryHscrollButtonImplementation", "getButton");
                        ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation = this.A0J;
                        C79063lu c79063luA052 = C79053lt.A05(c41681s6);
                        c79063luA052.A2R(shareToStoryHscrollButtonImplementation.A00);
                        c79063luA052.A2S(EnumC34141dR.A3U);
                        c79063luA052.A2P();
                        c79063luA052.A2Y(shareToStoryHscrollButtonImplementation.A03);
                        AbstractC22364AkP.A16(c79063luA052, c41681s6.A0P(2132033015));
                        c79063luA052.A2L(c41681s6.A0P(2132033014));
                        C29969E3k.A00(c79063luA052, c41681s6, shareToStoryHscrollButtonImplementation, 26);
                        c79053ltA00 = c79063luA052.A2O();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_TELEGRAM") && A08()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0K.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("SHARE_TO_WHATSAPP") || !A09()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetowhatsapp.ShareToWhatsAppHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0L.A00(c41681s6);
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

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    @Override // p000X.E9E
    public String[] B1f() {
        String[] strArr = this.A0W;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
            int i3 = A1N;
            if (A06()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A01()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A03()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A04()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A05()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A07()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A08()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A09()) {
                i11 = i10 + 1;
            }
            this.A00 = i11;
            i2 = i11;
        }
        String[] strArr2 = new String[i2];
        int i12 = 0;
        if (A00()) {
            strArr2[0] = "COPY_LINK";
            i12 = 1;
        }
        if (A06()) {
            strArr2[i12] = "SHARE_TO_PAGE";
            i12++;
        }
        if (A01()) {
            strArr2[i12] = "NATIVE_MESSAGING_APP";
            i12++;
        }
        if (A02()) {
            strArr2[i12] = "NATIVE_SHARE_SHEET";
            i12++;
        }
        if (A03()) {
            strArr2[i12] = "QR_CODE";
            i12++;
        }
        if (A04()) {
            strArr2[i12] = "SHARE_TO_INSTAGRAM";
            i12++;
        }
        if (A05()) {
            strArr2[i12] = "SHARE_TO_LINE";
            i12++;
        }
        if (A07()) {
            strArr2[i12] = "SHARE_TO_STORY";
            i12++;
        }
        if (A08()) {
            strArr2[i12] = "SHARE_TO_TELEGRAM";
            i12++;
        }
        if (A09()) {
            strArr2[i12] = "SHARE_TO_WHATSAPP";
        }
        this.A0W = strArr2;
        return strArr2;
    }
}
