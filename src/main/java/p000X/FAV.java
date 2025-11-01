package p000X;

import android.content.Intent;
import android.os.Bundle;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class FAV extends AbstractC48668NFv {
    public C47P A00;
    public C2L6 A01;
    public String A02;
    public String A03;

    public static void A00(FAV fav, String str) {
        if (str != null) {
            try {
                AbstractC38141kx abstractC38141kxA0F = fav.A00.A0F(str);
                if (abstractC38141kxA0F == null || !abstractC38141kxA0F.A0Y()) {
                    return;
                }
                fav.A01 = (C2L6) abstractC38141kxA0F;
            } catch (AbstractC79203mA | IOException e) {
                C18960nH.A05(FAV.class, "Exception deserializing action", e);
                fav.A01 = null;
            }
        }
    }

    @Override // p000X.AbstractC48668NFv
    public boolean A03(Intent intent) {
        Class cls = String.class;
        String str = "com.facebook.platform.extra.ACTION_TYPE";
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw AnonymousClass001.A0O();
        }
        Object objA1A = extras.get("com.facebook.platform.extra.ACTION_TYPE");
        if ((objA1A != null || (objA1A = ECK.A1A(extras, "com.facebook.platform.extra.ACTION_TYPE")) != null) && ECK.A1b(cls, objA1A)) {
            this.A02 = (String) objA1A;
            str = "com.facebook.platform.extra.PREVIEW_PROPERTY_NAME";
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                throw AnonymousClass001.A0O();
            }
            objA1A = extras2.get("com.facebook.platform.extra.PREVIEW_PROPERTY_NAME");
            if ((objA1A != null || (objA1A = ECK.A1A(extras2, "com.facebook.platform.extra.PREVIEW_PROPERTY_NAME")) != null) && ECK.A1b(cls, objA1A)) {
                this.A03 = (String) objA1A;
                str = "com.facebook.platform.extra.ACTION";
                Bundle extras3 = intent.getExtras();
                if (extras3 == null) {
                    throw AnonymousClass001.A0O();
                }
                objA1A = extras3.get("com.facebook.platform.extra.ACTION");
                if ((objA1A != null || (objA1A = ECK.A1A(extras3, "com.facebook.platform.extra.ACTION")) != null) && ECK.A1b(cls, objA1A)) {
                    A00(this, (String) objA1A);
                    cls = Boolean.class;
                    str = "com.facebook.platform.extra.DATA_FAILURES_FATAL";
                    Bundle extras4 = intent.getExtras();
                    if (extras4 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    objA1A = extras4.get("com.facebook.platform.extra.DATA_FAILURES_FATAL");
                    if ((objA1A == null && (objA1A = ECK.A1A(extras4, "com.facebook.platform.extra.DATA_FAILURES_FATAL")) == null) || ECK.A1b(cls, objA1A)) {
                        return this.A01 != null;
                    }
                }
            }
        }
        AbstractC48668NFv.A01(this, cls, objA1A, str);
        return false;
    }

    @Override // p000X.AbstractC48668NFv
    public boolean A04(Bundle bundle) {
        Class cls = String.class;
        String str = "action_type";
        Object objA1A = bundle.get("action_type");
        if ((objA1A != null || (objA1A = ECK.A1A(bundle, "action_type")) != null) && ECK.A1b(cls, objA1A)) {
            this.A02 = (String) objA1A;
            str = "preview_property_name";
            objA1A = bundle.get("preview_property_name");
            if ((objA1A != null || (objA1A = ECK.A1A(bundle, "preview_property_name")) != null) && ECK.A1b(cls, objA1A)) {
                this.A03 = (String) objA1A;
                str = "action";
                objA1A = bundle.get("action");
                if ((objA1A != null || (objA1A = ECK.A1A(bundle, "action")) != null) && ECK.A1b(cls, objA1A)) {
                    A00(this, (String) objA1A);
                    str = "HASHTAG";
                    objA1A = bundle.get("HASHTAG");
                    if ((objA1A == null && (objA1A = ECK.A1A(bundle, "HASHTAG")) == null) || ECK.A1b(cls, objA1A)) {
                        cls = Boolean.class;
                        str = "DATA_FAILURES_FATAL";
                        objA1A = bundle.get("DATA_FAILURES_FATAL");
                        if ((objA1A == null && (objA1A = ECK.A1A(bundle, "DATA_FAILURES_FATAL")) == null) || ECK.A1b(cls, objA1A)) {
                            return this.A01 != null;
                        }
                    }
                }
            }
        }
        AbstractC48668NFv.A01(this, cls, objA1A, str);
        return false;
    }
}
