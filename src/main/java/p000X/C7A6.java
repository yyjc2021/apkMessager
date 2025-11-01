package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.photo.RefreshableMedia;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.7A6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7A6 {
    public static final C7A6 A00 = new C7A6();

    private final Photo A00(C7A9 c7a9) {
        String strA02;
        RefreshableMedia refreshableMedia = null;
        if (c7a9 == null || (strA02 = A02(c7a9)) == null) {
            return null;
        }
        JSONObject jSONObject = c7a9.A00;
        int iOptInt = jSONObject.optInt(Property.ICON_TEXT_FIT_WIDTH);
        int iOptInt2 = jSONObject.optInt(Property.ICON_TEXT_FIT_HEIGHT);
        String strA0A = c7a9.A0A("mime_type");
        if (strA0A == null) {
            return null;
        }
        if (c7a9.A0A("url") != null) {
            refreshableMedia = new RefreshableMedia(AbstractC93744aC.A0Z("expiration_timestamp_ms", jSONObject), c7a9.A0A("url_fallback"), c7a9.A0A("url"));
        }
        C130776Dg c130776Dg = new C130776Dg();
        c130776Dg.A0F = strA0A;
        c130776Dg.A02 = iOptInt;
        c130776Dg.A01 = iOptInt2;
        c130776Dg.A0G = strA02;
        c130776Dg.A08 = refreshableMedia;
        return new Photo(c130776Dg);
    }

    public static final C140746iC A01(C7A8 c7a8) throws NoSuchMethodException, SecurityException {
        C7AW c7awA0D = c7a8.A0D();
        Integer numA0X = c7awA0D != null ? AbstractC93744aC.A0X(AbstractC36434HSp.A00(130), c7awA0D.A00) : null;
        C7AW c7awA0D2 = c7a8.A0D();
        if (c7awA0D2 != null) {
            ImmutableList immutableListA07 = c7awA0D2.A07("medias", C7AX.class);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableListA07.iterator();
            while (it.hasNext()) {
                Photo photoA00 = A00.A00(new C7A9(((AbstractC187648sH) it.next()).A00));
                if (photoA00 != null) {
                    arrayListA0t.add(photoA00);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                C140746iC c140746iC = new C140746iC();
                c140746iC.A01 = arrayListA0t;
                c140746iC.A00 = numA0X;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c140746iC;
            }
        }
        return null;
    }

    public static final String A02(C7A9 c7a9) {
        if (c7a9 == null) {
            return null;
        }
        return ((C0C9) C272118f.A01(284)).A04(Long.valueOf(c7a9.A00.optLong("expiration_timestamp_ms")), c7a9.A0A("url"), c7a9.A0A("url_fallback"), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC22064Af0 A03(C7A8 c7a8) throws NoSuchMethodException, SecurityException {
        C7A9 c7a9A0H;
        InterfaceC22064Af0 c139886ge;
        C7A9 c7a9A0H2;
        Photo photoA00;
        C7AE c7aeA0E;
        Uri uriA04;
        Integer num;
        if (c7a8 == null) {
            c7a9A0H = null;
            if (A02(c7a9A0H) == null) {
                c139886ge = null;
                if (c7a8 != null && (c7aeA0E = c7a8.A0E()) != null) {
                    AbstractC187648sH abstractC187648sHA02 = c7aeA0E.A02(C7AF.class, "preview");
                    Photo photoA002 = A00(abstractC187648sHA02 != null ? new C7A9(abstractC187648sHA02.A00) : null);
                    if (photoA002 != null) {
                        AbstractC187648sH abstractC187648sHA022 = c7aeA0E.A02(C153667Gf.class, "video");
                        String strA02 = A02(abstractC187648sHA022 != null ? new C7A9(abstractC187648sHA022.A00) : null);
                        if (strA02 != null) {
                            try {
                                uriA04 = C0C4.A04(strA02);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                uriA04 = null;
                            }
                            EnumC198439Yy enumC198439Yy = (EnumC198439Yy) c7aeA0E.A09("decoration_type", EnumC198439Yy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            if (enumC198439Yy == null) {
                                num = C0RG.A01;
                                c139886ge = new C139006fA(uriA04, photoA002, num, false);
                            } else {
                                int iOrdinal = enumC198439Yy.ordinal();
                                if (iOrdinal == 4) {
                                    num = C0RG.A0Y;
                                } else if (iOrdinal == 9) {
                                    num = C0RG.A00;
                                } else if (iOrdinal == 8) {
                                    num = C0RG.A0C;
                                }
                                c139886ge = new C139006fA(uriA04, photoA002, num, false);
                            }
                        }
                    }
                }
            } else {
                c139886ge = null;
                if (c7a8 == null) {
                    c7a9A0H2 = null;
                    photoA00 = A00(c7a9A0H2);
                    if (photoA00 != null) {
                        c139886ge = new C139886ge(photoA00);
                    }
                } else {
                    C7AW c7awA0D = c7a8.A0D();
                    if (c7awA0D == null) {
                        C7AE c7aeA0E2 = c7a8.A0E();
                        if (c7aeA0E2 != null) {
                            c7a9A0H2 = AbstractC93764aE.A0H(c7aeA0E2, C7AF.class, "preview");
                        }
                        photoA00 = A00(c7a9A0H2);
                        if (photoA00 != null) {
                        }
                    } else if (c7awA0D.A07("medias", C7AX.class).size() == 1) {
                        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) C18N.A0p(c7awA0D.A07("medias", C7AX.class));
                        photoA00 = A00(abstractC187648sH != null ? new C7A9(abstractC187648sH.A00) : null);
                        if (photoA00 != null) {
                        }
                    }
                }
            }
        } else {
            C7AW c7awA0D2 = c7a8.A0D();
            if (c7awA0D2 == null || c7awA0D2.A07("medias", C7AX.class).size() <= 1) {
                C7AE c7aeA0E3 = c7a8.A0E();
                if (c7aeA0E3 != null) {
                    c7a9A0H = AbstractC93764aE.A0H(c7aeA0E3, C153667Gf.class, "video");
                }
                if (A02(c7a9A0H) == null) {
                }
            } else {
                c139886ge = A01(c7a8);
            }
        }
        return c139886ge;
    }
}
