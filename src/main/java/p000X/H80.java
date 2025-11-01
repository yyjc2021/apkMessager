package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.facebook.assistant.stella.ipc.common.model.StellaMediaItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes7.dex */
public final class H80 implements InterfaceC878647k {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C32185F4k A03;
    public final /* synthetic */ GSJ A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public H80(Context context, FbUserSession fbUserSession, C32185F4k c32185F4k, GSJ gsj, String str, String str2, List list, int i) {
        this.A03 = c32185F4k;
        this.A01 = context;
        this.A06 = str;
        this.A07 = list;
        this.A02 = fbUserSession;
        this.A04 = gsj;
        this.A00 = i;
        this.A05 = str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011f A[Catch: IOException | SecurityException -> 0x017d, IOException | SecurityException -> 0x017d, TryCatch #0 {IOException | SecurityException -> 0x017d, blocks: (B:26:0x00b5, B:28:0x00bd, B:29:0x00bf, B:29:0x00bf, B:31:0x00c5, B:31:0x00c5, B:33:0x00e0, B:33:0x00e0, B:34:0x00e2, B:34:0x00e2, B:38:0x00eb, B:38:0x00eb, B:39:0x00fb, B:39:0x00fb, B:41:0x0108, B:41:0x0108, B:43:0x0112, B:43:0x0112, B:44:0x011c, B:44:0x011c, B:45:0x011f, B:45:0x011f, B:46:0x0121, B:46:0x0121, B:47:0x0144, B:47:0x0144, B:49:0x014c, B:49:0x014c, B:50:0x014f, B:50:0x014f, B:52:0x0157, B:52:0x0157, B:53:0x015a, B:53:0x015a, B:55:0x0162, B:55:0x0162, B:57:0x016c, B:57:0x016c, B:58:0x0173, B:58:0x0173, B:59:0x0174, B:59:0x0174), top: B:68:0x00b5 }] */
    @Override // p000X.InterfaceC878647k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) throws IOException {
        Message messageA0I;
        Uri uriA04;
        Uri uriFromFile;
        String mimeTypeFromExtension;
        C5VO c5vo;
        Uri uriA042;
        FN3 fn3;
        ThreadKey threadKey = (ThreadKey) obj;
        if (threadKey == null) {
            C18960nH.A0E("SendMessageRequestHandler", "ThreadKey was not found");
            fn3 = FN3.A0T;
        } else {
            C32185F4k c32185F4k = this.A03;
            Context context = this.A01;
            String str = this.A06;
            List<StellaMediaItem> list = this.A07;
            FbUserSession fbUserSession = this.A02;
            GSJ gsj = this.A04;
            int i = this.A00;
            String str2 = this.A05;
            threadKey.A0z();
            if (!ThreadKey.A0k(threadKey)) {
                String strA03 = ((C40991qj) C1C7.A04(fbUserSession, 16694)).A03();
                A6P a6p = (A6P) C28231Dh.A01(context, 69572);
                if (list.isEmpty()) {
                    C5QF c5qfA0L = ECH.A0L(fbUserSession, threadKey, a6p, strA03);
                    C5QF.A00(c5qfA0L, str);
                    if (!str2.isEmpty() || i > 0) {
                        c5qfA0L.A0x = new WearablesAttributionMessageMetadata(i, str2, true);
                    }
                    messageA0I = AbstractC93734aB.A0g(c5qfA0L);
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (StellaMediaItem stellaMediaItem : list) {
                        try {
                        } catch (IOException | SecurityException e) {
                            C18960nH.A0Q("InboxMessageUtils", e, "Unexpected IO Exception when receiving Media");
                        }
                        if (!TextUtils.isEmpty(stellaMediaItem.uri)) {
                            try {
                                uriA04 = C0C4.A04(stellaMediaItem.uri);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            if (uriA04 != null) {
                                C0MD c0md = new C0MD();
                                c0md.A0B(context, uriA04);
                                C09370Kj c09370KjA0A = c0md.A0A();
                                Uri uriFromFile2 = Uri.fromFile(c09370KjA0A);
                                uriFromFile2.toString();
                                if (!TextUtils.isEmpty(stellaMediaItem.thumbnailUri)) {
                                    try {
                                        uriA042 = C0C4.A04(stellaMediaItem.thumbnailUri);
                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                    }
                                    if (uriA042 != null) {
                                        C0MD c0md2 = new C0MD();
                                        c0md2.A0B(context, uriA042);
                                        uriFromFile = Uri.fromFile(c0md2.A0A());
                                    } else {
                                        uriFromFile = uriFromFile2;
                                    }
                                    uriFromFile.toString();
                                    String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uriFromFile2.toString());
                                    if (fileExtensionFromUrl == null || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl)) == null) {
                                        throw new IOException("Unable to get mime type of media");
                                    }
                                    String strSubstring = mimeTypeFromExtension.substring(0, 5);
                                    switch (strSubstring.hashCode()) {
                                        case 93166550:
                                            if (strSubstring.equals("audio")) {
                                                c5vo = C5VO.A04;
                                                break;
                                            } else {
                                                c5vo = C5VO.A0F;
                                                break;
                                            }
                                        case 100313435:
                                            if (strSubstring.equals("image")) {
                                                c5vo = C5VO.A0G;
                                                break;
                                            }
                                            break;
                                        case 112202875:
                                            if (strSubstring.equals("video")) {
                                                c5vo = C5VO.A0I;
                                                break;
                                            }
                                            break;
                                    }
                                    C5VS c5vsA00 = C5VS.A00();
                                    c5vsA00.A0G = uriFromFile2;
                                    c5vsA00.A07 = c09370KjA0A.length();
                                    c5vsA00.A00 = stellaMediaItem.height;
                                    c5vsA00.A04 = stellaMediaItem.width;
                                    c5vsA00.A0F = uriFromFile;
                                    c5vsA00.A0R = c5vo;
                                    c5vsA00.A0x = mimeTypeFromExtension;
                                    c5vsA00.A08 = stellaMediaItem.mediaDurationMs;
                                    arrayListA0t.add(AbstractC93734aB.A0p(c5vsA00));
                                }
                            }
                        }
                        C18960nH.A0F("InboxMessageUtils", "mediaUri is null");
                    }
                    A6P a6p2 = (A6P) C28231Dh.A01(context, 69572);
                    if (arrayListA0t.isEmpty()) {
                        C18960nH.A0F("InboxMessageUtils", "No media resources were created. Cannot make a media message. Sending text only");
                        messageA0I = a6p2.A0K(fbUserSession, threadKey, strA03, str);
                    } else {
                        messageA0I = a6p2.A0I(fbUserSession, threadKey, ImmutableList.copyOf((Collection) arrayListA0t), str, strA03, str2, i, true);
                    }
                }
                C40991qj c40991qj = (C40991qj) C1C7.A04(fbUserSession, 16694);
                String str3 = messageA0I.A1q;
                gsj.A04();
                if (str3 == null) {
                    str3 = "";
                }
                gsj.A07(str3);
                return ECI.A0o(c32185F4k.A00, ECW.A00(c32185F4k, 57), c40991qj.A02(C5QV.A1Q, messageA0I, NavigationTrigger.A03("stella"), false, true));
            }
            fn3 = FN3.A0H;
        }
        return C1E6.A09(GSH.error(fn3));
    }
}
