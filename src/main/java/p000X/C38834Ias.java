package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.attachments.generic.views.PlatformGenericAttachmentItemView;
import java.util.ArrayList;

/* renamed from: X.Ias, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38834Ias extends AEU {
    public Context A00;
    public C30851Pw A01;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A02(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, JO0 jo0) {
        Uri uriA04;
        PlatformGenericAttachmentItem platformGenericAttachmentItem;
        HT4 ht4A0J;
        String strA0n;
        PlatformGenericAttachmentItemView platformGenericAttachmentItemView = (PlatformGenericAttachmentItemView) jo0.A00;
        String strA03 = this.A01.A03();
        I8V i8vBHs = interfaceC22305AjS.BHs();
        if (i8vBHs == null) {
            platformGenericAttachmentItem = null;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0m = ECI.A0m(i8vBHs.AdN());
            while (c4ggA0m.hasNext()) {
                AbstractC36441HSw.A0l(arrayListA0t, c4ggA0m);
            }
            Uri uriA042 = null;
            String strA0m = i8vBHs.A0m();
            String strA0t = i8vBHs.A0t(-1110335448);
            String strA0t2 = i8vBHs.A0t(1582230244);
            String strA0t3 = i8vBHs.A0t(179637073);
            String strA0t4 = i8vBHs.A0t(-84827089);
            String strA0t5 = i8vBHs.A0t(-877823861);
            if (strA0t5 == null || strA0t5.length() == 0) {
                uriA04 = null;
            } else {
                try {
                    uriA04 = C0C4.A04(strA0t5);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
            }
            float doubleValue = (float) i8vBHs.getDoubleValue(804991432);
            String strA0l = i8vBHs.A0l();
            EnumC39964Ixl enumC39964Ixl = (EnumC39964Ixl) i8vBHs.A0h(EnumC39964Ixl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -867919397);
            HT4 ht4A0J2 = C18N.A0J(i8vBHs, C58462jc.class, 1554253136, 774234602);
            if (ht4A0J2 != null && (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, -667550521, 1583864102)) != null && (strA0n = ht4A0J.A0n()) != null && strA0n.length() != 0) {
                try {
                    uriA042 = C0C4.A04(strA0n);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
            }
            C121885oW c121885oW = (C121885oW) i8vBHs.A0L(1624984052, C121885oW.class, 423528630);
            platformGenericAttachmentItem = new PlatformGenericAttachmentItem(uriA042, uriA04, enumC39964Ixl, c121885oW != null ? AbstractC121895oX.A00(c121885oW) : null, null, strA03, null, strA0m, strA0t, strA0t2, strA0t3, strA0t4, strA0l, arrayListA0t, doubleValue, 0);
        }
        platformGenericAttachmentItemView.A0H(null, platformGenericAttachmentItem, null);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        return new C38826Iak(new PlatformGenericAttachmentItemView(this.A00, null));
    }
}
