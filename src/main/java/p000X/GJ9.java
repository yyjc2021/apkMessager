package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quickpromotion.chatentity.plugins.cta.linkhandling.ChatEntityLinkHandlingWhitelistImplementation;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJ9 {
    public Context A00;
    public Uri A01;
    public FbUserSession A02;
    public C4H2 A03;
    public Message A04;
    public C1YE A05;
    public ChatEntityLinkHandlingWhitelistImplementation A06;
    public Object A07;
    public Object A08;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2 A[Catch: Exception -> 0x00be, all -> 0x00c4, TRY_LEAVE, TryCatch #0 {Exception -> 0x00be, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0057, B:24:0x005d, B:25:0x0066, B:27:0x006c, B:30:0x0076, B:32:0x007c, B:34:0x0088, B:38:0x0097, B:40:0x009d, B:46:0x00ad, B:47:0x00b2, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x004f, B:18:0x0036, B:20:0x004c, B:51:0x00ba, B:52:0x00bd), top: B:65:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(GJ9 gj9) {
        boolean zBooleanValue;
        Boolean bool;
        URI uri;
        String scheme;
        Boolean boolBZU;
        if (gj9.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gj9.A05;
            c1ye.A02("messaging.business.common.calltoaction.linkhandlingwhitelist.messengerkidslinkhandlingwhitelist.MessengerKidsLinkHandlingWhitelist");
            try {
                try {
                    C4H2 c4h2 = gj9.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.common.calltoaction.plugins.linkhandlingwhitelist.LinkHandlingWhitelistKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FR5.A00;
                        if (i2 != i || (bool = FR5.A01) == null) {
                            if (FR5.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.business.common.calltoaction.linkhandlingwhitelist.LinkHandlingWhitelistKillSwitch");
                                try {
                                    try {
                                        C272118f.A01(67424);
                                        FR5.A01 = true;
                                        FR5.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = FR5.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Uri uri2 = gj9.A01;
                        C24750yX.A0G(uri2, 0);
                        try {
                            uri = new URI(uri2.toString());
                            scheme = uri.getScheme();
                        } catch (URISyntaxException unused) {
                        }
                        if (scheme != null) {
                            boolean z = scheme.equals("https");
                            boolean z2 = uri.getHost() != null && (uri.getHost().equals("www.facebook.com") || uri.getHost().equals("web.facebook.com"));
                            String path = uri.getPath();
                            if (path != null) {
                                boolean z3 = C24750yX.A0W("/messenger_kids", 1, path);
                                if (z && z2 && z3) {
                                    gj9.A07 = C1Y5.A02;
                                } else {
                                    gj9.A07 = C1Y5.A03;
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    gj9.A07 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gj9.A07 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008c A[Catch: Exception -> 0x0098, all -> 0x009e, TRY_LEAVE, TryCatch #1 {Exception -> 0x0098, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:27:0x0060, B:29:0x0064, B:30:0x0068, B:32:0x006e, B:34:0x0085, B:35:0x008c, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:39:0x0094, B:40:0x0097), top: B:53:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(GJ9 gj9) {
        boolean zBooleanValue;
        Boolean bool;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (gj9.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gj9.A05;
            c1ye.A02("messaging.quickpromotion.chatentity.cta.linkhandling.ChatEntityLinkHandlingWhitelistImplementation");
            try {
                try {
                    C4H2 c4h2 = gj9.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.quickpromotion.chatentity.plugins.cta.QuickpromotionChatentityCtaKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32621FRt.A00;
                        if (i2 != i || (bool = AbstractC32621FRt.A01) == null) {
                            if (AbstractC32621FRt.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.quickpromotion.chatentity.cta.QuickpromotionChatentityCtaKillSwitch");
                                try {
                                    try {
                                        AbstractC32621FRt.A01 = true;
                                        AbstractC32621FRt.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC32621FRt.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Message message = gj9.A04;
                        Context context = gj9.A00;
                        C272118f.A01(68133);
                        if (C51682Qq.A00((message == null || (threadKey = message.A0V) == null) ? null : C18O.A0g(threadKey))) {
                            FbUserSession fbUserSession = gj9.A02;
                            Uri uri = gj9.A01;
                            AbstractC165637oT.A11(1, context, fbUserSession, uri);
                            ChatEntityLinkHandlingWhitelistImplementation chatEntityLinkHandlingWhitelistImplementation = new ChatEntityLinkHandlingWhitelistImplementation();
                            chatEntityLinkHandlingWhitelistImplementation.A00 = context;
                            chatEntityLinkHandlingWhitelistImplementation.A02 = fbUserSession;
                            chatEntityLinkHandlingWhitelistImplementation.A03 = message;
                            chatEntityLinkHandlingWhitelistImplementation.A01 = uri;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gj9.A06 = chatEntityLinkHandlingWhitelistImplementation;
                            gj9.A08 = C1Y5.A02;
                        } else {
                            gj9.A08 = C1Y5.A03;
                        }
                    }
                } catch (Exception e2) {
                    gj9.A08 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gj9.A08 != C1Y5.A03;
    }
}
