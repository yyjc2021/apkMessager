package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.9xE */
/* loaded from: classes5.dex */
public final class C209259xE {
    public final C273418w A00 = C273318u.A00(100604);

    public final void A00(FOX fox, FbUserSession fbUserSession, ThreadKey threadKey, int i) {
        AbstractC93754aD.A1L(threadKey, fbUserSession);
        EnumC32520FNw enumC32520FNw = threadKey.A17() ? EnumC32520FNw.CMSG : EnumC32520FNw.DEFAULT;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1889));
        if (c62112rgA0A.isSampled()) {
            AbstractC165637oT.A19(c62112rgA0A, threadKey);
            c62112rgA0A.A5q(fox, "entry_point");
            c62112rgA0A.A5q(((GBl) C273418w.A0D(this.A00)).A01(fbUserSession, threadKey).A00(), Property.SYMBOL_Z_ORDER_SOURCE);
            c62112rgA0A.A5q(enumC32520FNw, AbstractC76793hO.A00(1));
            if (i != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA0A, "message_type", i);
            } else {
                c62112rgA0A.A7f("message_type", null);
            }
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FOX fox, FbUserSession fbUserSession, ThreadKey threadKey, MediaResource mediaResource) {
        C5VO c5vo;
        AbstractC93754aD.A1L(threadKey, fbUserSession);
        int i = Integer.MIN_VALUE;
        if ((mediaResource != null ? mediaResource.A0y : null) != null) {
            String str = mediaResource.A0y;
            if (C24750yX.areEqual(str, EnumC118355hZ.A02.value) || C24750yX.areEqual(str, EnumC118355hZ.A08.value)) {
                i = 3;
            } else if (C24750yX.areEqual(str, EnumC118355hZ.A03.value) || C24750yX.areEqual(str, EnumC118355hZ.A05.value)) {
                i = 9;
            } else if (C24750yX.areEqual(str, EnumC118355hZ.A07.value) || C24750yX.areEqual(str, EnumC118355hZ.A04.value)) {
                i = 19;
            } else if (C24750yX.areEqual(str, EnumC118355hZ.A06.value)) {
                i = 8;
            }
        } else if (mediaResource != null && (c5vo = mediaResource.A0R) != null) {
            switch (c5vo.ordinal()) {
                case -1:
                    break;
                case 0:
                case 5:
                case 8:
                case 11:
                case 14:
                    break;
                case 1:
                case 7:
                case 9:
                case 12:
                case 15:
                    break;
                case 2:
                case 6:
                    i = 1;
                    break;
                case 3:
                case 4:
                    break;
                case 10:
                    break;
                case 13:
                    i = 15;
                    break;
                default:
                    throw C18N.A16();
            }
        }
        A00(fox, fbUserSession, threadKey, i);
    }
}
