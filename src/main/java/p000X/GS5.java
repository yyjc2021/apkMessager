package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GS5 {
    public Uri A00;
    public boolean A01;
    public final C2L6 A02;
    public final String A03;
    public final Set A04;
    public final Context A05;
    public final C54035Qmg A06;
    public final String A07;
    public final Map A08;
    public final Set A09;

    public GS5(Context context, C54035Qmg c54035Qmg, C2L6 c2l6, String str, String str2) {
        C18P.A1J(c54035Qmg, c2l6);
        this.A06 = c54035Qmg;
        this.A05 = context;
        this.A02 = c2l6;
        this.A03 = str;
        this.A07 = str2;
        this.A08 = AnonymousClass001.A0w();
        this.A04 = AnonymousClass001.A0x();
        this.A09 = AnonymousClass001.A0x();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f A[PHI: r2
      0x000f: PHI (r2v1 boolean) = (r2v0 boolean), (r2v5 boolean) binds: [B:3:0x0003, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AbstractC38141kx A00(AbstractC38141kx abstractC38141kx, String str, boolean z) throws FQB {
        boolean z2;
        boolean z3 = true;
        boolean z4 = true;
        if (str != null) {
            z4 = false;
            z2 = str.equalsIgnoreCase(this.A07);
        }
        if (this.A00 != null || (!z4 && !z2)) {
            z3 = false;
        }
        if (abstractC38141kx.A0U() && z) {
            C77173i9 c77173i9 = (C77173i9) abstractC38141kx;
            C77173i9 c77173i9A0i = ECG.A0i();
            int size = c77173i9._children.size();
            for (int i = 0; i < size; i++) {
                AbstractC38141kx abstractC38141kxA0E = c77173i9.A0E(i);
                if (abstractC38141kxA0E == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC38141kx abstractC38141kxA00 = A00(abstractC38141kxA0E, str, false);
                if (abstractC38141kxA00 == null) {
                    return null;
                }
                c77173i9A0i.A0h(abstractC38141kxA00);
            }
            return c77173i9A0i;
        }
        if (abstractC38141kx.A0Y()) {
            if (!abstractC38141kx.A0d("url")) {
                throw new FQB("Image node does not have 'url' property.");
            }
            if (z3) {
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("url");
                if (abstractC38141kxA0G == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A00 = C0C4.A04(abstractC38141kxA0G.A0L());
            }
        } else {
            if (!abstractC38141kx.A0c()) {
                throw new FQB("Unable to parse image node.");
            }
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            String strA0L = abstractC38141kx.A0L();
            c2l6A0v.A0r("url", strA0L);
            if (z3) {
                this.A00 = C0C4.A04(strA0L);
            }
            abstractC38141kx = c2l6A0v;
        }
        if (!z) {
            return abstractC38141kx;
        }
        C77173i9 c77173i9A0i2 = ECG.A0i();
        c77173i9A0i2.A0h(abstractC38141kx);
        return c77173i9A0i2;
    }

    public static final void A01(Bundle bundle, C2L6 c2l6) {
        C77173i9 c77173i9;
        AbstractC38141kx abstractC38141kxA0G;
        String strA0L;
        if (!c2l6.A0d("image") || (c77173i9 = (C77173i9) c2l6.A0G("image")) == null) {
            return;
        }
        int size = c77173i9._children.size();
        for (int i = 0; i < size; i++) {
            AbstractC38141kx abstractC38141kxA0E = c77173i9.A0E(i);
            C24750yX.A0K(abstractC38141kxA0E, AbstractC93724aA.A00(46));
            C2L6 c2l62 = (C2L6) abstractC38141kxA0E;
            if (c2l62.A0G("url") != null && (abstractC38141kxA0G = c2l62.A0G("url")) != null && (strA0L = abstractC38141kxA0G.A0L()) != null && bundle.containsKey(strA0L)) {
                c2l62.A0r("url", bundle.getString(strA0L));
            }
        }
    }

    public static final void A02(GS5 gs5, C2L6 c2l6) {
        Iterator it = gs5.A04.iterator();
        while (it.hasNext()) {
            C2L6 c2l62 = (C2L6) c2l6.A0G(AnonymousClass001.A0h(it));
            if (c2l62 != null) {
                c2l62._children.remove("fbsdk:create_object");
                c2l62._children.remove("type");
            }
        }
    }

    private final void A03(C77173i9 c77173i9) throws IOException, FQB {
        String strA0L;
        try {
            int size = c77173i9._children.size();
            for (int i = 0; i < size; i++) {
                AbstractC38141kx abstractC38141kxA0E = c77173i9.A0E(i);
                if (abstractC38141kxA0E == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0E.A0G("url");
                if (abstractC38141kxA0G != null && (strA0L = abstractC38141kxA0G.A0L()) != null) {
                    Uri uriA0F = AbstractC93734aB.A0F(strA0L);
                    if (C24750yX.A0W("content:", 1, strA0L) || C24750yX.A0W("file:", 1, strA0L)) {
                        try {
                            Bitmap bitmapA04 = this.A06.A04(this.A05, uriA0F, AppLinksTransportProvider.DATAX_OUTGOING_MTU, AppLinksTransportProvider.DATAX_OUTGOING_MTU, true);
                            if (bitmapA04 == null) {
                                throw new FQB("Error retrieving image attachment.");
                            }
                            this.A08.put(uriA0F, bitmapA04);
                        } catch (C51644Owr unused) {
                            throw new FQB("Error retrieving image attachment.  Check that the NativeAppCallContentProvider in your AndroidManifest.xml contains android:exported=\"true\".");
                        }
                    }
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0E.A0G(AbstractC36434HSp.A00(428));
                    if (abstractC38141kxA0G2 != null && abstractC38141kxA0G2.A0f(false)) {
                        this.A09.add(uriA0F);
                    }
                }
            }
        } catch (Pk3 e) {
            throw new FQB("Error retrieving image attachment.", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04() {
        C77173i9 c77173i9;
        if (this.A01) {
            return;
        }
        C2L6 c2l6 = this.A02;
        Iterator itA0Q = c2l6.A0Q();
        while (itA0Q.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
            C24750yX.A0F(entryA13);
            String strA0j = AnonymousClass001.A0j(entryA13);
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entryA13.getValue();
            if (abstractC38141kx.A0Y() && abstractC38141kx.A0d("fbsdk:create_object") && abstractC38141kx.A0G("fbsdk:create_object") != null) {
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("fbsdk:create_object");
                if (abstractC38141kxA0G == null) {
                    throw AnonymousClass001.A0O();
                }
                if (abstractC38141kxA0G.A0f(false)) {
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("type");
                    if (abstractC38141kxA0G2 == null || !abstractC38141kxA0G2.A0c()) {
                        String strA0Z = AbstractC10760Rg.A0Z("Unable to determine type of Open Graph object: ", strA0j);
                        C24750yX.A0G(strA0Z, 1);
                        throw new FQB(strA0Z);
                    }
                    Set set = this.A04;
                    C24750yX.A0F(strA0j);
                    set.add(strA0j);
                } else {
                    continue;
                }
            }
        }
        AbstractC38141kx abstractC38141kxA0G3 = c2l6.A0G("image");
        if (abstractC38141kxA0G3 != null) {
            C77173i9 c77173i92 = (C77173i9) A00(abstractC38141kxA0G3, null, true);
            if (c77173i92 == null) {
                throw new FQB("Unable to process attached image property");
            }
            A03(c77173i92);
            c2l6.A0i(c77173i92, "image");
        }
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C2L6 c2l62 = (C2L6) c2l6.A0G(strA0h);
            if (c2l62 != null) {
                abstractC38141kxA0G3 = c2l62.A0G("image");
                if (abstractC38141kxA0G3 != null) {
                    c77173i9 = (C77173i9) A00(abstractC38141kxA0G3, strA0h, true);
                    if (c77173i9 != null) {
                    }
                } else {
                    abstractC38141kxA0G3 = c2l62.A0G("og:image");
                    if (abstractC38141kxA0G3 != null) {
                        c2l62._children.remove("og:image");
                    }
                    if (abstractC38141kxA0G3 == null) {
                    }
                }
            } else if (abstractC38141kxA0G3 == null) {
                c77173i9 = (C77173i9) A00(abstractC38141kxA0G3, strA0h, true);
                if (c77173i9 != null) {
                    String strA0Z2 = AbstractC10760Rg.A0Z("Unable to process attached image property on ", strA0h);
                    C24750yX.A0G(strA0Z2, 1);
                    throw new FQB(strA0Z2);
                }
                A03(c77173i9);
                if (c2l62 != null) {
                    c2l62.A0i(c77173i9, "image");
                }
            } else {
                continue;
            }
        }
        this.A01 = true;
    }
}
