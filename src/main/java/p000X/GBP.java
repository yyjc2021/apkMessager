package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class GBP {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;

    public static final byte[] A00(String str) throws IOException {
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            throw AnonymousClass001.A0O();
        }
        InputStream inputStreamOpenStream = new URL(uriA04.toString()).openStream();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpenStream.read(bArr, 0, 1024);
                if (i <= 0) {
                    byteArrayOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C24750yX.A0C(byteArray);
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } finally {
        }
    }

    public final void A01(Message message, C51R c51r) {
        String str;
        User userA0Y = C18P.A0Y();
        ArrayList arrayListA0v = AnonymousClass001.A0v(AbstractC22360AkL.A0u(AbstractC22358AkJ.A0B(userA0Y)));
        GroupedMessageForwardMetadata groupedMessageForwardMetadata = message.A0q;
        String str2 = groupedMessageForwardMetadata != null ? groupedMessageForwardMetadata.A00 : null;
        if (ThreadKey.A0Y(message.A0V)) {
            str = message.A1f;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            str = message.A1b;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        ((C37771kB) C273418w.A0D(this.A06)).A06(new GxI(message, c51r, this, str, str2, 4), arrayListA0v, AnonymousClass001.A0v(C24750yX.A07(AbstractC22353AkE.A0z(userA0Y))));
    }
}
