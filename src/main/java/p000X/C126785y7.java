package p000X;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.5y7 */
/* loaded from: classes4.dex */
public final class C126785y7 {
    public final C273418w A01 = C273518x.A00(32879);
    public final C273418w A04 = C273518x.A00(100921);
    public final C273418w A02 = C273518x.A00(65727);
    public final C273418w A03 = C273518x.A00(98494);
    public final C273418w A00 = AbstractC93734aB.A0W();

    private final String A00(FbUserSession fbUserSession, Message message) {
        Uri uri;
        String str = message.A1w;
        if (str != null) {
            SettableFuture settableFutureA01 = ((C143066mV) C273418w.A0D(this.A03)).A01(fbUserSession, str);
            C273418w.A07(this.A00).A00();
            Sticker sticker = (Sticker) AbstractC85763z2.A00(settableFutureA01);
            if (sticker != null && (uri = sticker.A06) != null) {
                return uri.toString();
            }
        }
        return null;
    }

    public static String A01(CharMatcher charMatcher, String str) {
        Preconditions.checkArgument(charMatcher.matchesAllOf(str));
        Preconditions.checkArgument(!str.isEmpty());
        return Ascii.toLowerCase(str);
    }

    public final Uri A02(FbUserSession fbUserSession, Message message) {
        ImageAttachmentData imageAttachmentData;
        ImmutableList immutableListA0E = ((C83343tv) C273418w.A0D(this.A01)).A0E(message);
        C24750yX.A0C(immutableListA0E);
        if (!immutableListA0E.isEmpty() && (imageAttachmentData = (ImageAttachmentData) C18N.A0p(immutableListA0E)) != null) {
            return imageAttachmentData.A06.A02;
        }
        String strA00 = message.A1o;
        if (message.A0C == C5Yc.STICKER) {
            strA00 = A00(fbUserSession, message);
        }
        if (strA00 != null) {
            return C0C4.A01(new C83953vD(C273418w.A06(this.A02), "MessagePreviewDataFinder"), strA00);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C63T A03(FbUserSession fbUserSession, Message message) {
        String strA01;
        boolean z;
        String strA00;
        ImageAttachmentData imageAttachmentData;
        ImmutableList immutableListA0E = ((C83343tv) C273418w.A0D(this.A01)).A0E(message);
        C24750yX.A0C(immutableListA0E);
        if (immutableListA0E.isEmpty() || (imageAttachmentData = (ImageAttachmentData) C18N.A0p(immutableListA0E)) == null || (strA01 = imageAttachmentData.A0D) == null) {
            String strA002 = message.A1o;
            if (message.A0C == C5Yc.STICKER) {
                strA002 = A00(fbUserSession, message);
            }
            if (strA002 == null) {
                return null;
            }
            strA01 = ((GCP) C273418w.A0D(this.A04)).A01(MimeTypeMap.getFileExtensionFromUrl(strA002));
            if (strA01 == null) {
                return null;
            }
        }
        C63T c63t = C63T.A0A;
        C7TO c7to = new C7TO();
        c7to.A00 = 0;
        c7to.A01 = strA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            CharMatcher charMatcher = C63T.A08;
            String strA003 = c7to.A00(charMatcher);
            Preconditions.checkState(AbstractC93754aD.A1U(c7to.A00, 0));
            CharMatcher charMatcher2 = C63T.A06;
            c7to.A00(charMatcher2);
            c7to.A01('/');
            c7to.A00(charMatcher2);
            int i = c7to.A00;
            String strA004 = c7to.A00(charMatcher);
            Preconditions.checkState(AbstractC93754aD.A1U(c7to.A00, i));
            C63V c63vA01 = ImmutableListMultimap.A01();
            while (c7to.A02()) {
                c7to.A00(charMatcher2);
                c7to.A01(';');
                c7to.A00(charMatcher2);
                int i2 = c7to.A00;
                String strA005 = c7to.A00(charMatcher);
                Preconditions.checkState(AbstractC93754aD.A1U(c7to.A00, i2));
                c7to.A00(charMatcher2);
                c7to.A01('=');
                c7to.A00(charMatcher2);
                Preconditions.checkState(c7to.A02());
                if ('\"' == c7to.A01.charAt(c7to.A00)) {
                    c7to.A01('\"');
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    while (true) {
                        Preconditions.checkState(c7to.A02());
                        if ('\"' == c7to.A01.charAt(c7to.A00)) {
                            break;
                        }
                        Preconditions.checkState(c7to.A02());
                        if ('\\' == c7to.A01.charAt(c7to.A00)) {
                            c7to.A01('\\');
                            CharMatcher charMatcher3 = CharMatcher.Ascii.INSTANCE;
                            boolean zA02 = c7to.A02();
                            Preconditions.checkState(zA02);
                            Preconditions.checkState(zA02);
                            char cCharAt = c7to.A01.charAt(c7to.A00);
                            Preconditions.checkState(charMatcher3.matches(cCharAt));
                            c7to.A00++;
                            sbA0k.append(cCharAt);
                        } else {
                            CharMatcher charMatcher4 = C63T.A07;
                            int i3 = c7to.A00;
                            String strA006 = c7to.A00(charMatcher4);
                            Preconditions.checkState(AbstractC93754aD.A1U(c7to.A00, i3));
                            sbA0k.append(strA006);
                        }
                    }
                    strA00 = sbA0k.toString();
                    c7to.A01('\"');
                } else {
                    int i4 = c7to.A00;
                    strA00 = c7to.A00(charMatcher);
                    Preconditions.checkState(AbstractC93754aD.A1U(c7to.A00, i4));
                }
                c63vA01.A04(strA005, strA00);
            }
            ImmutableListMultimap immutableListMultimapA03 = c63vA01.A03();
            Preconditions.checkNotNull(strA003);
            Preconditions.checkNotNull(strA004);
            Preconditions.checkNotNull(immutableListMultimapA03);
            String strA012 = A01(charMatcher, strA003);
            String strA013 = A01(charMatcher, strA004);
            if ("*".equals(strA012)) {
                z = "*".equals(strA013);
            }
            Preconditions.checkArgument(z, "A wildcard type cannot be used with a non-wildcard subtype");
            C63V c63vA012 = ImmutableListMultimap.A01();
            Iterator it = immutableListMultimapA03.AS3().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                String strA014 = A01(charMatcher, AnonymousClass001.A0j(entryA13));
                String strA0i = AnonymousClass001.A0i(entryA13);
                Preconditions.checkNotNull(strA0i);
                Preconditions.checkArgument(CharMatcher.Ascii.INSTANCE.matchesAllOf(strA0i), "parameter values must be ASCII: %s", strA0i);
                if ("charset".equals(strA014)) {
                    strA0i = Ascii.toLowerCase(strA0i);
                }
                c63vA012.A04(strA014, strA0i);
            }
            ImmutableListMultimap immutableListMultimapA032 = c63vA012.A03();
            C63T c63t2 = new C63T();
            c63t2.A02 = strA012;
            c63t2.A01 = strA013;
            c63t2.A00 = immutableListMultimapA032;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object obj = C63T.A23.get(c63t2);
            if (obj == null) {
                obj = c63t2;
            }
            return (C63T) obj;
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0k("Could not parse '", strA01, "'"), e);
        }
    }
}
