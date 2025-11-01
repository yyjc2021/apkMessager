package p000X;

import android.net.Uri;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Jbz */
/* loaded from: classes8.dex */
public abstract class AbstractC41090Jbz {
    /* JADX WARN: Multi-variable type inference failed */
    public static final PlatformGenericAttachmentItem A00(L0U l0u) {
        Uri uriA04;
        HT4 ht4A0J;
        String strA0n;
        if (l0u == 0) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0m = ECI.A0m(l0u.AdN());
        while (c4ggA0m.hasNext()) {
            AbstractC36441HSw.A0l(arrayListA0t, c4ggA0m);
        }
        Uri uriA042 = null;
        HT4 ht4 = (HT4) l0u;
        String strA0m = ht4.A0m();
        String strA0t = ht4.A0t(-1110335448);
        String strA0t2 = ht4.A0t(1582230244);
        String strA0t3 = ht4.A0t(179637073);
        String strA0t4 = ht4.A0t(-84827089);
        String strA0t5 = ht4.A0t(-877823861);
        if (strA0t5 == null || strA0t5.length() == 0) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(strA0t5);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        float doubleValue = (float) ((TreeJNI) l0u).getDoubleValue(804991432);
        String strA0l = ht4.A0l();
        EnumC39964Ixl enumC39964Ixl = (EnumC39964Ixl) ht4.A0h(EnumC39964Ixl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -867919397);
        HT4 ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1554253136, 774234602);
        if (ht4A0J2 != null && (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, -667550521, 1583864102)) != null && (strA0n = ht4A0J.A0n()) != null && strA0n.length() != 0) {
            try {
                uriA042 = C0C4.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
        }
        C121885oW c121885oW = (C121885oW) ht4.A0L(1624984052, C121885oW.class, 423528630);
        return new PlatformGenericAttachmentItem(uriA042, uriA04, enumC39964Ixl, c121885oW != null ? AbstractC121895oX.A00(c121885oW) : null, null, null, null, strA0m, strA0t, strA0t2, strA0t3, strA0t4, strA0l, arrayListA0t, doubleValue, 0);
    }

    public static void A01(AbstractCollection abstractCollection, Iterator it) {
        PlatformGenericAttachmentItem platformGenericAttachmentItemA00 = A00((L0U) it.next());
        if (platformGenericAttachmentItemA00 != null) {
            abstractCollection.add(platformGenericAttachmentItemA00);
        }
    }
}
