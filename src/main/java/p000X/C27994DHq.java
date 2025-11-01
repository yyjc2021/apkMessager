package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativemessagingapp.NativeMessagingAppHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.qrcode.QRCodeHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoinstagram.ShareToInstagramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetowhatsapp.ShareToWhatsAppHscrollButtonImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHq */
/* loaded from: classes6.dex */
public final class C27994DHq implements E9E {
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
    public CopyLinkHscrollButtonImplementation A0A;
    public NativeMessagingAppHscrollButtonImplementation A0B;
    public NativeShareSheetHscrollButtonImplementation A0C;
    public QRCodeHscrollButtonImplementation A0D;
    public ShareToInstagramHscrollButtonImplementation A0E;
    public ShareToLineHscrollButtonImplementation A0F;
    public ShareToTelegramHscrollButtonImplementation A0G;
    public ShareToWhatsAppHscrollButtonImplementation A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public String[] A0Q;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040 A[Catch: Exception -> 0x0045, all -> 0x004b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0045, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0040, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        if (threadSummary == null || str == null) {
                            this.A0I = C1Y5.A03;
                        } else {
                            this.A0A = AbstractC26336Cbn.A00(this.A03, threadSummary, this.A07, str, this.A09);
                            this.A0I = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:46:0x002f, B:47:0x0051, B:41:0x0021), top: B:59:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.nativemessagingapp.NativeMessagingAppHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        if (threadSummary == null || str == null) {
                            this.A0J = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A09;
                            FbUserSession fbUserSession = this.A03;
                            C18O.A1N(migColorScheme, 1, fbUserSession);
                            NativeMessagingAppHscrollButtonImplementation nativeMessagingAppHscrollButtonImplementation = new NativeMessagingAppHscrollButtonImplementation();
                            nativeMessagingAppHscrollButtonImplementation.A02 = migColorScheme;
                            nativeMessagingAppHscrollButtonImplementation.A01 = threadSummary;
                            nativeMessagingAppHscrollButtonImplementation.A03 = str;
                            nativeMessagingAppHscrollButtonImplementation.A04 = str2;
                            nativeMessagingAppHscrollButtonImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0B = nativeMessagingAppHscrollButtonImplementation;
                            this.A0J = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040 A[Catch: Exception -> 0x0045, all -> 0x004b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0045, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0040, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        if (threadSummary == null || str == null) {
                            this.A0K = C1Y5.A03;
                        } else {
                            this.A0C = AbstractC26337Cbo.A00(this.A03, threadSummary, this.A07, str, this.A09);
                            this.A0K = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0055 A[Catch: Exception -> 0x005a, all -> 0x0060, TRY_LEAVE, TryCatch #1 {Exception -> 0x005a, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x0031, B:46:0x0055, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.qrcode.QRCodeHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        FbUserSession fbUserSession = this.A03;
                        if (threadSummary == null || str == null) {
                            this.A0L = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            C0X0 c0x0 = this.A01;
                            String str2 = this.A09;
                            C18O.A1O(migColorScheme, 1, fbUserSession);
                            QRCodeHscrollButtonImplementation qRCodeHscrollButtonImplementation = new QRCodeHscrollButtonImplementation();
                            qRCodeHscrollButtonImplementation.A03 = migColorScheme;
                            qRCodeHscrollButtonImplementation.A00 = c0x0;
                            qRCodeHscrollButtonImplementation.A04 = str;
                            qRCodeHscrollButtonImplementation.A02 = threadSummary;
                            qRCodeHscrollButtonImplementation.A05 = str2;
                            qRCodeHscrollButtonImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0D = qRCodeHscrollButtonImplementation;
                            this.A0L = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:46:0x002f, B:47:0x0051, B:41:0x0021), top: B:59:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetoinstagram.ShareToInstagramHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        if (threadSummary == null || str == null) {
                            this.A0M = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A09;
                            FbUserSession fbUserSession = this.A03;
                            C18O.A1N(migColorScheme, 1, fbUserSession);
                            ShareToInstagramHscrollButtonImplementation shareToInstagramHscrollButtonImplementation = new ShareToInstagramHscrollButtonImplementation();
                            shareToInstagramHscrollButtonImplementation.A02 = migColorScheme;
                            shareToInstagramHscrollButtonImplementation.A01 = threadSummary;
                            shareToInstagramHscrollButtonImplementation.A03 = str;
                            shareToInstagramHscrollButtonImplementation.A04 = str2;
                            shareToInstagramHscrollButtonImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0E = shareToInstagramHscrollButtonImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TRY_LEAVE, TryCatch #1 {Exception -> 0x005d, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0058, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        if (threadSummary == null || str == null) {
                            this.A0N = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A09;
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
                            this.A0F = shareToLineHscrollButtonImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TRY_LEAVE, TryCatch #1 {Exception -> 0x005d, blocks: (B:35:0x0012, B:37:0x0016, B:39:0x001c, B:42:0x0027, B:45:0x002f, B:46:0x0058, B:40:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        if (threadSummary == null || str == null) {
                            this.A0O = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A09;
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
                            this.A0G = shareToTelegramHscrollButtonImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:46:0x002f, B:47:0x0051, B:41:0x0021), top: B:59:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.communitymessaging.externalsharehscrollbuttons.sharetowhatsapp.ShareToWhatsAppHscrollButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.CommunitymessagingExternalsharehscrollbuttonsKillSwitch")) == null) ? AbstractC26680Cho.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A05;
                        String str = this.A08;
                        if (threadSummary == null || str == null) {
                            this.A0P = C1Y5.A03;
                        } else {
                            MigColorScheme migColorScheme = this.A07;
                            String str2 = this.A09;
                            FbUserSession fbUserSession = this.A03;
                            C18O.A1N(migColorScheme, 1, fbUserSession);
                            ShareToWhatsAppHscrollButtonImplementation shareToWhatsAppHscrollButtonImplementation = new ShareToWhatsAppHscrollButtonImplementation();
                            shareToWhatsAppHscrollButtonImplementation.A02 = migColorScheme;
                            shareToWhatsAppHscrollButtonImplementation.A01 = threadSummary;
                            shareToWhatsAppHscrollButtonImplementation.A03 = str;
                            shareToWhatsAppHscrollButtonImplementation.A04 = str2;
                            shareToWhatsAppHscrollButtonImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = shareToWhatsAppHscrollButtonImplementation;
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
                        c79053ltA00 = this.A0A.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("QR_CODE") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.qrcode.QRCodeHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0D.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_INSTAGRAM") && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetoinstagram.ShareToInstagramHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0E.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_WHATSAPP") && A07()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetowhatsapp.ShareToWhatsAppHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0H.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("NATIVE_MESSAGING_APP") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.nativemessagingapp.NativeMessagingAppHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0B.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("NATIVE_SHARE_SHEET") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0C.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("SHARE_TO_LINE") && A05()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0F.A00(c41681s6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("SHARE_TO_TELEGRAM") || !A06()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation", "getButton");
                        c79053ltA00 = this.A0G.A00(c41681s6);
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

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // p000X.E9E
    public String[] B1f() {
        String[] strArr = this.A0Q;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
            int i3 = A1N;
            if (A03()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A04()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A07()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A01()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A02()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A05()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A06()) {
                i9 = i8 + 1;
            }
            this.A00 = i9;
            i2 = i9;
        }
        String[] strArr2 = new String[i2];
        int i10 = 0;
        if (A00()) {
            strArr2[0] = "COPY_LINK";
            i10 = 1;
        }
        if (A03()) {
            strArr2[i10] = "QR_CODE";
            i10++;
        }
        if (A04()) {
            strArr2[i10] = "SHARE_TO_INSTAGRAM";
            i10++;
        }
        if (A07()) {
            strArr2[i10] = "SHARE_TO_WHATSAPP";
            i10++;
        }
        if (A01()) {
            strArr2[i10] = "NATIVE_MESSAGING_APP";
            i10++;
        }
        if (A02()) {
            strArr2[i10] = "NATIVE_SHARE_SHEET";
            i10++;
        }
        if (A05()) {
            strArr2[i10] = "SHARE_TO_LINE";
            i10++;
        }
        if (A06()) {
            strArr2[i10] = "SHARE_TO_TELEGRAM";
        }
        this.A0Q = strArr2;
        return strArr2;
    }
}
