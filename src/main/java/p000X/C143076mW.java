package p000X;

import android.graphics.Color;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.stickers.model.Sticker;
import java.util.ArrayList;

/* renamed from: X.6mW */
/* loaded from: classes4.dex */
public final class C143076mW {
    public final C139276fd A00 = (C139276fd) AbstractC272018e.A05(69266);

    public static C2CD A00(Sticker sticker, C143076mW c143076mW) {
        C139276fd c139276fd = c143076mW.A00;
        if ((sticker.A07 == null ? null : c139276fd.A09(sticker)) != null || (!(sticker.A00 == null || c139276fd.A03(sticker) == null) || sticker.A05 == null || c139276fd.A07(sticker) == null)) {
            return null;
        }
        return C2F8.A01(c139276fd.A07(sticker)).A04();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C41714JmK A01(FbUserSession fbUserSession, Sticker sticker, C82W c82w) {
        Uri uriA05;
        JS1 js1;
        String str;
        if (c82w.A0E) {
            C139276fd c139276fd = this.A00;
            Uri uri = sticker.A02;
            if (c139276fd.A0B(uri) || uri == null) {
                C139276fd c139276fd2 = this.A00;
                if (c139276fd2.A03(sticker) != null) {
                    uriA05 = c139276fd2.A03(sticker);
                } else {
                    if (c139276fd2.A04(sticker) == null) {
                        if (c139276fd2.A05(sticker) != null && C18N.A1X(C1CO.A08(), 36322495487233045L)) {
                            uriA05 = c139276fd2.A05(sticker);
                        }
                        return null;
                    }
                    uriA05 = c139276fd2.A04(sticker);
                }
                if (uriA05 != null) {
                    js1 = new JS1();
                    C112745Qc c112745Qc = new C112745Qc();
                    if (c82w.A0B) {
                        c112745Qc.A07 = true;
                    } else if (c82w.A0C) {
                        c112745Qc.A0A = true;
                    }
                    int i = c82w.A01;
                    if (Color.alpha(i) != 0) {
                        c112745Qc.A00 = i;
                    }
                    C82713sZ c82713sZ = new C82713sZ(c112745Qc);
                    C4ZN c4zn = c82w.A04;
                    C2F8 c2f8A01 = C2F8.A01(uriA05);
                    if (c4zn != null) {
                        c2f8A01.A0C = c4zn;
                    }
                    c2f8A01.A04 = c82713sZ;
                    C2CD c2cdA04 = c2f8A01.A04();
                    js1.A01 = c2cdA04;
                    C2N6.A07(c2cdA04, "imageRequest");
                    str = "webp";
                }
                return null;
            }
            if (c139276fd.A0B(uri)) {
                uri = null;
            }
            C0CO.A02(uri);
            JYK jyk = (JYK) AbstractC272018e.A05(115206);
            jyk.A03 = "messenger_stickers";
            jyk.A01 = sticker.A0D;
            jyk.A02 = uri.toString();
            C55J c55jA00 = jyk.A00();
            js1 = new JS1();
            C2CD c2cdA06 = c55jA00.A06(fbUserSession);
            js1.A01 = c2cdA06;
            C2N6.A07(c2cdA06, "imageRequest");
            js1.A00 = new K96(c55jA00);
            str = "keyframes";
        }
        js1.A02 = str;
        return new C41714JmK(js1);
    }

    private C41714JmK A02(FbUserSession fbUserSession, Sticker sticker, C82W c82w) {
        if (!A03(sticker)) {
            return null;
        }
        C208209uZ c208209uZ = new C208209uZ();
        if (c82w != null) {
            c208209uZ.A07 = c82w.A06;
            c208209uZ.A08 = c82w.A07;
            String str = c82w.A08;
            c208209uZ.A02 = str != null ? (EnumC143496nE) EnumHelper.A00(str, EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
            c208209uZ.A01 = c82w.A01;
            c208209uZ.A0C = c82w.A0C;
            c208209uZ.A0D = c82w.A0D;
            c208209uZ.A0B = c82w.A0B;
            c208209uZ.A03 = c82w.A02;
            c208209uZ.A09 = c82w.A09;
            c208209uZ.A04 = c82w.A03;
            c208209uZ.A05 = c82w.A04;
            c208209uZ.A06 = c82w.A05;
            c208209uZ.A0A = c82w.A0A;
            c208209uZ.A00 = c82w.A00;
            c208209uZ.A0E = c82w.A0E;
        }
        c208209uZ.A0B = false;
        return A01(fbUserSession, sticker, new C82W(c208209uZ));
    }

    public static boolean A03(Sticker sticker) {
        return ((Boolean) AbstractC272018e.A05(98528)).booleanValue() && C174048Ar.A00.A05(sticker);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C41714JmK A04(FbUserSession fbUserSession, Sticker sticker, C82W c82w) {
        C2CD c2cdA04;
        C41714JmK c41714JmKA02 = A02(fbUserSession, sticker, c82w);
        if (c41714JmKA02 != null) {
            return c41714JmKA02;
        }
        C139276fd c139276fd = this.A00;
        if (c139276fd.A09(sticker) != null) {
            Uri uriA09 = c139276fd.A09(sticker);
            C4ZN c4zn = c82w != null ? c82w.A04 : null;
            C2F8 c2f8A01 = C2F8.A01(uriA09);
            if (c4zn != null) {
                c2f8A01.A0C = c4zn;
            }
            c2cdA04 = c2f8A01.A04();
            if (c2cdA04 == null) {
                Uri uri = sticker.A08;
                C4ZN c4zn2 = c82w != null ? c82w.A04 : null;
                C2F8 c2f8A012 = C2F8.A01(uri);
                if (c4zn2 != null) {
                    c2f8A012.A0C = c4zn2;
                }
                c2cdA04 = c2f8A012.A04();
            }
        }
        C2N6.A07(c2cdA04, "imageRequest");
        return new C41714JmK(c2cdA04);
    }

    public C2CD[] A05(FbUserSession fbUserSession, Sticker sticker) {
        return A06(fbUserSession, sticker, new C82W(null, null, null, 255, 0, false, false, true, false, false));
    }

    public C2CD[] A06(FbUserSession fbUserSession, Sticker sticker, C82W c82w) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C41714JmK c41714JmKA01 = A01(fbUserSession, sticker, c82w);
        if (c41714JmKA01 != null) {
            arrayListA0t.add(c41714JmKA01.A01);
        }
        return (C2CD[]) arrayListA0t.toArray(new C2CD[arrayListA0t.size()]);
    }

    public C2CD[] A07(FbUserSession fbUserSession, Sticker sticker, C82W c82w) {
        ArrayList arrayList = new ArrayList();
        C41714JmK c41714JmKA02 = A02(fbUserSession, sticker, c82w);
        if (c41714JmKA02 != null) {
            arrayList.add(c41714JmKA02.A01);
        }
        if (arrayList.isEmpty()) {
            C139276fd c139276fd = this.A00;
            if (c139276fd.A09(sticker) != null) {
                Uri uriA09 = c139276fd.A09(sticker);
                C4ZN c4zn = c82w.A04;
                C2F8 c2f8A01 = C2F8.A01(uriA09);
                if (c4zn != null) {
                    c2f8A01.A0C = c4zn;
                }
                arrayList.add(c2f8A01.A04());
            }
            Uri uri = sticker.A08;
            C4ZN c4zn2 = c82w.A04;
            C2F8 c2f8A012 = C2F8.A01(uri);
            if (c4zn2 != null) {
                c2f8A012.A0C = c4zn2;
            }
            arrayList.add(c2f8A012.A04());
        }
        return (C2CD[]) arrayList.toArray(new C2CD[arrayList.size()]);
    }

    public C2CD[] A08(Sticker sticker) {
        Uri uri;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (sticker.A09 == EnumC39979Iy0.LOCKED) {
            uri = sticker.A03;
        } else {
            C139276fd c139276fd = this.A00;
            if (c139276fd.A07(sticker) != null) {
                arrayListA0t.add(C2CD.A00(c139276fd.A07(sticker)));
            }
            if (c139276fd.A09(sticker) != null) {
                arrayListA0t.add(C2CD.A00(c139276fd.A09(sticker)));
            }
            if (c139276fd.A08(sticker) != null) {
                arrayListA0t.add(C2CD.A00(c139276fd.A08(sticker)));
            }
            uri = sticker.A08;
        }
        arrayListA0t.add(C2CD.A00(uri));
        return (C2CD[]) arrayListA0t.toArray(new C2CD[arrayListA0t.size()]);
    }
}
