package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.H5t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35881H5t implements InterfaceC22036AeY {
    public static final C0K4 A03;
    public static final C0K4 A04;
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, HJX.A00);

    static {
        Integer num = C0RG.A0C;
        A03 = AnonymousClass016.A00(num, HJV.A00);
        A04 = AnonymousClass016.A00(num, HJW.A00);
    }

    public C35881H5t(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = threadKey;
        this.A00 = fbUserSession;
    }

    public static final void A00(Context context, C35881H5t c35881H5t, String str, String str2) {
        Intent intentAddCategory;
        C10E c10eA0D;
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                c35881H5t.A01(str2, uriA04);
                if (C18N.A1X(C1CO.A03(), 72343741939132590L)) {
                    if (AbstractC17990lQ.A01(uriA04)) {
                        GKB.A00((GKB) C273418w.A0D(((C33955Fyo) A04.getValue()).A00));
                    } else if (AbstractC17990lQ.A00(uriA04) && ((C45611zV) A03.getValue()).A0H()) {
                    }
                    if (AbstractC17990lQ.A01(uriA04)) {
                        GKB.A00((GKB) C273418w.A0D(((C33955Fyo) A04.getValue()).A00));
                        intentAddCategory = null;
                        if (AbstractC83583uP.A02(context, null, uriA04.toString()) != null || AbstractC83583uP.A02(context, null, AbstractC10760Rg.A0k(uriA04.getScheme(), "://", uriA04.getAuthority())) != null) {
                            String scheme = uriA04.getScheme();
                            if (scheme != null && scheme.length() != 0) {
                                Intent intentA03 = AbstractC76803hP.A03();
                                intentA03.setData(uriA04);
                                intentA03.addFlags(268435456);
                                intentA03.addCategory("android.intent.category.DEFAULT");
                                if (scheme.equals("fb-messenger") || scheme.equals("fb-messenger-sametask")) {
                                    intentA03.setAction("com.facebook.orca.notify.SECURE_VIEW");
                                } else if (scheme.equals("fb-messenger-secure")) {
                                    intentA03.setAction("android.intent.action.VIEW");
                                    intentA03.addCategory("android.intent.category.BROWSABLE");
                                }
                                intentAddCategory = intentA03;
                            }
                            c35881H5t.A01("m4a-m4a", uriA04);
                            c10eA0D = C18O.A0M();
                            c10eA0D.A0B(context, intentAddCategory);
                            return;
                        }
                        str2 = "not handled by DFA";
                    } else if (AbstractC17990lQ.A00(uriA04) && ((C45611zV) A03.getValue()).A0H()) {
                        intentAddCategory = AbstractC93734aB.A0D(uriA04).addCategory("android.intent.category.DEFAULT").addCategory("android.intent.category.BROWSABLE");
                        C24750yX.A0C(intentAddCategory);
                        c35881H5t.A01("m4a-fb4a", uriA04);
                        c10eA0D = C09a.A00().A0D();
                        c10eA0D.A0B(context, intentAddCategory);
                        return;
                    }
                }
                c35881H5t.A01(str2, uriA04);
                C187228rQ c187228rQ = (C187228rQ) c35881H5t.A02.getValue();
                FbUserSession fbUserSession = c35881H5t.A00;
                ThreadKey threadKey = c35881H5t.A01;
                c187228rQ.A03(context, uriA04, fbUserSession, threadKey, C6BL.A00(threadKey), null, null);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }

    private final void A01(String str, Uri uri) {
        String strA0k;
        try {
            C56332fO c56332fOA03 = C56332fO.A03(AbstractC187008qz.A00());
            if (C0JZ.A00(c56332fOA03)) {
                String scheme = uri.getScheme();
                String str2 = XplatRemoteAsset.UNKNOWN;
                if (scheme == null) {
                    scheme = XplatRemoteAsset.UNKNOWN;
                }
                boolean z = true;
                if (!"https".equalsIgnoreCase(scheme) && !"http".equalsIgnoreCase(scheme)) {
                    z = false;
                }
                boolean z2 = false;
                try {
                    Set setA18 = ECG.A18(new String[]{"facebook.com", "messenger.com", "m.me", "threads.com", "threads.net", "instagram.com", AbstractC44809L6o.A00(163), "wa.me", "meta.com", "fb.gg", "fb.me", "fb.com", "oculus.com", AnonymousClass000.A00(268), "novi.com", "diem.com", "libra.org", "calibra.com", "facebookcareers.com", "aboutfacebook.com", "facebookblueprint.com", "facebookbrand.com"});
                    if (!(setA18 instanceof Collection) || !setA18.isEmpty()) {
                        Iterator it = setA18.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (C0C4.A08(uri, AnonymousClass001.A0h(it))) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                if (!z || z2) {
                    String host = uri.getHost();
                    if (host != null) {
                        str2 = host;
                    }
                    strA0k = AbstractC10760Rg.A0k(scheme, "://", str2);
                } else {
                    String strA00 = AbstractC93724aA.A00(1199);
                    String host2 = uri.getHost();
                    if (host2 != null) {
                        str2 = host2;
                    }
                    strA0k = AbstractC10760Rg.A0x(strA00, scheme, "://", str2);
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("WebUrlCallToActionHandler");
                if (str != null && (!AbstractC18130li.A0Q(str))) {
                    sbA0k.append(";");
                    sbA0k.append(str);
                }
                String strA0e = AnonymousClass001.A0e(";", sbA0k);
                c56332fOA03.A0C("sanitized_url", strA0k);
                c56332fOA03.A0C(Property.SYMBOL_Z_ORDER_SOURCE, strA0e);
                c56332fOA03.Beo();
            }
        } catch (Exception unused2) {
        }
    }

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0I(context, interfaceC1519178w);
        if (interfaceC1519178w instanceof C7JY) {
            C7JY c7jy = (C7JY) interfaceC1519178w;
            long j = c7jy.A00;
            if (j != -1) {
                String str = c7jy.A03;
                String str2 = c7jy.A02;
                if (str2.length() > 0 && !C18N.A1X(C1CO.A03(), 72341654584958380L)) {
                    A00(context, this, str2, str);
                    return;
                }
                ((C2S9) AbstractC29061Hl.A04(context, this.A00, 65705)).A00(new C35640Gwp(context, this, str, 7), (int) j);
            }
        }
    }
}
