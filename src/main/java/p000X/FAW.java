package p000X;

import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class FAW extends AbstractC48668NFv {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public ArrayList A0I;
    public ArrayList A0J;
    public ArrayList A0K;

    public static Object A00(BaseBundle baseBundle, String str) {
        Locale locale = Locale.getDefault();
        C24750yX.A0C(locale);
        String upperCase = str.toUpperCase(locale);
        C24750yX.A0C(upperCase);
        return baseBundle.get(upperCase);
    }

    @Override // p000X.AbstractC48668NFv
    public boolean A03(Intent intent) {
        ArrayList arrayListA0t;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ArrayList arrayListA03;
        ArrayList arrayListA0t2;
        String str6 = "com.facebook.platform.extra.PLACE";
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw AnonymousClass001.A0O();
        }
        Object objA1A = extras.get("com.facebook.platform.extra.PLACE");
        if ((objA1A == null && (objA1A = ECK.A1A(extras, "com.facebook.platform.extra.PLACE")) == null) || ECK.A1b(String.class, objA1A)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                throw AnonymousClass001.A0O();
            }
            Object objA00 = extras2.get("com.facebook.platform.extra.FRIENDS");
            if (objA00 == null && (objA00 = A00(extras2, "com.facebook.platform.extra.FRIENDS")) == null) {
                arrayListA0t = AnonymousClass001.A0t();
            } else {
                if (!(objA00 instanceof ArrayList)) {
                    AbstractC48668NFv.A01(this, ArrayList.class, objA00, "com.facebook.platform.extra.FRIENDS");
                    return false;
                }
                arrayListA0t = (ArrayList) objA00;
                Iterator itA0z = C18N.A0z(arrayListA0t);
                while (itA0z.hasNext()) {
                    Object next = itA0z.next();
                    if (!ECK.A1b(String.class, next)) {
                        AbstractC48668NFv.A02(this, String.class, next, "com.facebook.platform.extra.FRIENDS");
                        return false;
                    }
                }
            }
            this.A0I = arrayListA0t;
            str6 = "com.facebook.platform.extra.LINK";
            Bundle extras3 = intent.getExtras();
            if (extras3 == null) {
                throw AnonymousClass001.A0O();
            }
            objA1A = extras3.get("com.facebook.platform.extra.LINK");
            if (objA1A != null || (objA1A = ECK.A1A(extras3, "com.facebook.platform.extra.LINK")) != null) {
                str = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A06 = str;
            str6 = "com.facebook.platform.extra.IMAGE";
            Bundle extras4 = intent.getExtras();
            if (extras4 == null) {
                throw AnonymousClass001.A0O();
            }
            objA1A = extras4.get("com.facebook.platform.extra.IMAGE");
            if (objA1A != null || (objA1A = ECK.A1A(extras4, "com.facebook.platform.extra.IMAGE")) != null) {
                str2 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A04 = str2;
            str6 = "com.facebook.platform.extra.TITLE";
            Bundle extras5 = intent.getExtras();
            if (extras5 == null) {
                throw AnonymousClass001.A0O();
            }
            objA1A = extras5.get("com.facebook.platform.extra.TITLE");
            if (objA1A != null || (objA1A = ECK.A1A(extras5, "com.facebook.platform.extra.TITLE")) != null) {
                str3 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A0G = str3;
            str6 = "com.facebook.platform.extra.SUBTITLE";
            Bundle extras6 = intent.getExtras();
            if (extras6 == null) {
                throw AnonymousClass001.A0O();
            }
            objA1A = extras6.get("com.facebook.platform.extra.SUBTITLE");
            if (objA1A != null || (objA1A = ECK.A1A(extras6, "com.facebook.platform.extra.SUBTITLE")) != null) {
                str4 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A0E = str4;
            str6 = "com.facebook.platform.extra.DESCRIPTION";
            Bundle extras7 = intent.getExtras();
            if (extras7 == null) {
                throw AnonymousClass001.A0O();
            }
            objA1A = extras7.get("com.facebook.platform.extra.DESCRIPTION");
            if (objA1A != null || (objA1A = ECK.A1A(extras7, "com.facebook.platform.extra.DESCRIPTION")) != null) {
                str5 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A03 = str5;
            str6 = "com.facebook.platform.extra.REF";
            Bundle extras8 = intent.getExtras();
            if (extras8 == null) {
                throw AnonymousClass001.A0O();
            }
            objA1A = extras8.get("com.facebook.platform.extra.REF");
            if ((objA1A == null && (objA1A = ECK.A1A(extras8, "com.facebook.platform.extra.REF")) == null) || ECK.A1b(String.class, objA1A)) {
                Bundle extras9 = intent.getExtras();
                if (extras9 == null) {
                    throw AnonymousClass001.A0O();
                }
                Object objA1A2 = extras9.get("com.facebook.platform.extra.DATA_FAILURES_FATAL");
                if ((objA1A2 != null || (objA1A2 = ECK.A1A(extras9, "com.facebook.platform.extra.DATA_FAILURES_FATAL")) != null) && !ECK.A1b(Boolean.class, objA1A2)) {
                    AbstractC48668NFv.A01(this, Boolean.class, objA1A2, "com.facebook.platform.extra.DATA_FAILURES_FATAL");
                    return false;
                }
                Bundle extras10 = intent.getExtras();
                if (extras10 == null) {
                    throw AnonymousClass001.A0O();
                }
                Object objA002 = extras10.get("com.facebook.platform.extra.PHOTOS");
                if (objA002 == null && (objA002 = A00(extras10, "com.facebook.platform.extra.PHOTOS")) == null) {
                    arrayListA03 = AnonymousClass001.A0t();
                } else {
                    if (objA002 instanceof ArrayList) {
                        arrayListA03 = (ArrayList) objA002;
                        Iterator itA0z2 = C18N.A0z(arrayListA03);
                        while (itA0z2.hasNext()) {
                            Object next2 = itA0z2.next();
                            if (!ECK.A1b(String.class, next2)) {
                                AbstractC48668NFv.A02(this, String.class, next2, "com.facebook.platform.extra.PHOTOS");
                            }
                        }
                    } else {
                        AbstractC48668NFv.A01(this, ArrayList.class, objA002, "com.facebook.platform.extra.PHOTOS");
                    }
                    Bundle extras11 = intent.getExtras();
                    if (extras11 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Object objA1A3 = extras11.get("com.facebook.platform.extra.PHOTOS");
                    if (objA1A3 == null && (objA1A3 = ECK.A1A(extras11, "com.facebook.platform.extra.PHOTOS")) == null) {
                        arrayListA03 = null;
                    } else {
                        if (!ECK.A1b(String.class, objA1A3)) {
                            AbstractC48668NFv.A01(this, String.class, objA1A3, "com.facebook.platform.extra.PHOTOS");
                            return false;
                        }
                        arrayListA03 = AbstractC29301Ir.A03((String) objA1A3);
                    }
                }
                this.A0K = arrayListA03;
                str6 = "com.facebook.platform.extra.QUOTE";
                Bundle extras12 = intent.getExtras();
                if (extras12 == null) {
                    throw AnonymousClass001.A0O();
                }
                objA1A = extras12.get("com.facebook.platform.extra.QUOTE");
                if ((objA1A == null && (objA1A = ECK.A1A(extras12, "com.facebook.platform.extra.QUOTE")) == null) || ECK.A1b(String.class, objA1A)) {
                    Bundle extras13 = intent.getExtras();
                    if (extras13 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Object objA003 = extras13.get("com.facebook.platform.extra.MEDIA");
                    if (objA003 == null && (objA003 = A00(extras13, "com.facebook.platform.extra.MEDIA")) == null) {
                        arrayListA0t2 = AnonymousClass001.A0t();
                    } else {
                        if (!(objA003 instanceof ArrayList)) {
                            AbstractC48668NFv.A01(this, ArrayList.class, objA003, "com.facebook.platform.extra.MEDIA");
                            return false;
                        }
                        arrayListA0t2 = (ArrayList) objA003;
                        Iterator itA0z3 = C18N.A0z(arrayListA0t2);
                        while (itA0z3.hasNext()) {
                            Object next3 = itA0z3.next();
                            if (!ECK.A1b(Bundle.class, next3)) {
                                AbstractC48668NFv.A02(this, Bundle.class, next3, "com.facebook.platform.extra.MEDIA");
                                return false;
                            }
                        }
                    }
                    this.A0J = arrayListA0t2;
                    return true;
                }
            }
        }
        AbstractC48668NFv.A01(this, String.class, objA1A, str6);
        return false;
    }

    @Override // p000X.AbstractC48668NFv
    public boolean A04(Bundle bundle) {
        ArrayList arrayListA0t;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ArrayList arrayListA03;
        String str6;
        ArrayList arrayListA0t2;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19 = "PLACE";
        Object objA1A = bundle.get("PLACE");
        if ((objA1A == null && (objA1A = ECK.A1A(bundle, "PLACE")) == null) || ECK.A1b(String.class, objA1A)) {
            Object objA00 = bundle.get("FRIENDS");
            if (objA00 == null && (objA00 = A00(bundle, "FRIENDS")) == null) {
                arrayListA0t = AnonymousClass001.A0t();
            } else {
                if (!(objA00 instanceof ArrayList)) {
                    AbstractC48668NFv.A01(this, ArrayList.class, objA00, "FRIENDS");
                    return false;
                }
                arrayListA0t = (ArrayList) objA00;
                Iterator itA0z = C18N.A0z(arrayListA0t);
                while (itA0z.hasNext()) {
                    Object next = itA0z.next();
                    if (!ECK.A1b(String.class, next)) {
                        AbstractC48668NFv.A02(this, String.class, next, "FRIENDS");
                        return false;
                    }
                }
            }
            this.A0I = arrayListA0t;
            str19 = "link";
            objA1A = bundle.get("link");
            if (objA1A != null || (objA1A = ECK.A1A(bundle, "link")) != null) {
                str = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A06 = str;
            str19 = "IMAGE";
            objA1A = bundle.get("IMAGE");
            if (objA1A != null || (objA1A = ECK.A1A(bundle, "IMAGE")) != null) {
                str2 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A04 = str2;
            str19 = "TITLE";
            objA1A = bundle.get("TITLE");
            if (objA1A != null || (objA1A = ECK.A1A(bundle, "TITLE")) != null) {
                str3 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A0G = str3;
            str19 = "SUBTITLE";
            objA1A = bundle.get("SUBTITLE");
            if (objA1A != null || (objA1A = ECK.A1A(bundle, "SUBTITLE")) != null) {
                str4 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A0E = str4;
            str19 = "DESCRIPTION";
            objA1A = bundle.get("DESCRIPTION");
            if (objA1A != null || (objA1A = ECK.A1A(bundle, "DESCRIPTION")) != null) {
                str5 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
            }
            this.A03 = str5;
            str19 = "REF";
            objA1A = bundle.get("REF");
            if ((objA1A == null && (objA1A = ECK.A1A(bundle, "REF")) == null) || ECK.A1b(String.class, objA1A)) {
                String str20 = "DATA_FAILURES_FATAL";
                Object objA1A2 = bundle.get("DATA_FAILURES_FATAL");
                if ((objA1A2 == null && (objA1A2 = ECK.A1A(bundle, "DATA_FAILURES_FATAL")) == null) || ECK.A1b(Boolean.class, objA1A2)) {
                    Object objA002 = bundle.get("PHOTOS");
                    if (objA002 == null && (objA002 = A00(bundle, "PHOTOS")) == null) {
                        arrayListA03 = AnonymousClass001.A0t();
                    } else {
                        if (objA002 instanceof ArrayList) {
                            arrayListA03 = (ArrayList) objA002;
                            Iterator itA0z2 = C18N.A0z(arrayListA03);
                            while (itA0z2.hasNext()) {
                                Object next2 = itA0z2.next();
                                if (!ECK.A1b(String.class, next2)) {
                                    AbstractC48668NFv.A02(this, String.class, next2, "PHOTOS");
                                }
                            }
                        } else {
                            AbstractC48668NFv.A01(this, ArrayList.class, objA002, "PHOTOS");
                        }
                        Object objA1A3 = bundle.get("PHOTOS");
                        if (objA1A3 == null && (objA1A3 = ECK.A1A(bundle, "PHOTOS")) == null) {
                            arrayListA03 = null;
                        } else {
                            if (!ECK.A1b(String.class, objA1A3)) {
                                AbstractC48668NFv.A01(this, String.class, objA1A3, "PHOTOS");
                                return false;
                            }
                            arrayListA03 = AbstractC29301Ir.A03((String) objA1A3);
                        }
                    }
                    this.A0K = arrayListA03;
                    str19 = "VIDEO";
                    objA1A = bundle.get("VIDEO");
                    if (objA1A != null || (objA1A = ECK.A1A(bundle, "VIDEO")) != null) {
                        str6 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                    }
                    this.A0H = str6;
                    str19 = "QUOTE";
                    objA1A = bundle.get("QUOTE");
                    if ((objA1A == null && (objA1A = ECK.A1A(bundle, "QUOTE")) == null) || ECK.A1b(String.class, objA1A)) {
                        str19 = "HASHTAG";
                        objA1A = bundle.get("HASHTAG");
                        if ((objA1A == null && (objA1A = ECK.A1A(bundle, "HASHTAG")) == null) || ECK.A1b(String.class, objA1A)) {
                            Object objA003 = bundle.get("MEDIA");
                            if (objA003 == null && (objA003 = A00(bundle, "MEDIA")) == null) {
                                arrayListA0t2 = AnonymousClass001.A0t();
                            } else {
                                if (!(objA003 instanceof ArrayList)) {
                                    AbstractC48668NFv.A01(this, ArrayList.class, objA003, "MEDIA");
                                    return false;
                                }
                                arrayListA0t2 = (ArrayList) objA003;
                                Iterator itA0z3 = C18N.A0z(arrayListA0t2);
                                while (itA0z3.hasNext()) {
                                    Object next3 = itA0z3.next();
                                    if (!ECK.A1b(Bundle.class, next3)) {
                                        AbstractC48668NFv.A02(this, Bundle.class, next3, "MEDIA");
                                        return false;
                                    }
                                }
                            }
                            this.A0J = arrayListA0t2;
                            str20 = "IS_NATIVE_INTENT";
                            objA1A2 = bundle.get("IS_NATIVE_INTENT");
                            if ((objA1A2 == null && (objA1A2 = ECK.A1A(bundle, "IS_NATIVE_INTENT")) == null) || ECK.A1b(Boolean.class, objA1A2)) {
                                str19 = "BUTTON_TITLE";
                                objA1A = bundle.get("BUTTON_TITLE");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "BUTTON_TITLE")) != null) {
                                    str7 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A01 = str7;
                                str19 = "BUTTON_URL";
                                objA1A = bundle.get("BUTTON_URL");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "BUTTON_URL")) != null) {
                                    str8 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A02 = str8;
                                str19 = "PREVIEW_TYPE";
                                objA1A = bundle.get("PREVIEW_TYPE");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "PREVIEW_TYPE")) != null) {
                                    str9 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A0D = str9;
                                str19 = "TARGET_DISPLAY";
                                objA1A = bundle.get("TARGET_DISPLAY");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "TARGET_DISPLAY")) != null) {
                                    str10 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A0F = str10;
                                str19 = "ATTACHMENT_ID";
                                objA1A = bundle.get("ATTACHMENT_ID");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "ATTACHMENT_ID")) != null) {
                                    str11 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A00 = str11;
                                str19 = "PAGE";
                                objA1A = bundle.get("PAGE");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "PAGE")) != null) {
                                    str12 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A0C = str12;
                                str19 = "OPEN_GRAPH_URL";
                                objA1A = bundle.get("OPEN_GRAPH_URL");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "OPEN_GRAPH_URL")) != null) {
                                    str13 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A0B = str13;
                                str19 = "type";
                                objA1A = bundle.get("type");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "type")) != null) {
                                    str14 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A07 = str14;
                                str19 = TraceFieldType.Uri;
                                objA1A = bundle.get(TraceFieldType.Uri);
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, TraceFieldType.Uri)) != null) {
                                    str15 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A08 = str15;
                                str19 = "ITEM_URL";
                                objA1A = bundle.get("ITEM_URL");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "ITEM_URL")) != null) {
                                    str16 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A05 = str16;
                                str19 = "MESSENGER_LINK";
                                objA1A = bundle.get("MESSENGER_LINK");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "MESSENGER_LINK")) != null) {
                                    str17 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A09 = str17;
                                str19 = "MESSENGER_PLATFORM_CONTENT";
                                objA1A = bundle.get("MESSENGER_PLATFORM_CONTENT");
                                if (objA1A != null || (objA1A = ECK.A1A(bundle, "MESSENGER_PLATFORM_CONTENT")) != null) {
                                    str18 = ECK.A1b(String.class, objA1A) ? (String) objA1A : null;
                                }
                                this.A0A = str18;
                                return true;
                            }
                        }
                    }
                }
                AbstractC48668NFv.A01(this, Boolean.class, objA1A2, str20);
                return false;
            }
        }
        AbstractC48668NFv.A01(this, String.class, objA1A, str19);
        return false;
    }
}
