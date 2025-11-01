package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;

/* renamed from: X.JlY */
/* loaded from: classes8.dex */
public final class C41674JlY {
    public Resources A00;
    public final int A01;
    public final int A02;

    public C41674JlY() {
        Resources resources = FbInjector.A00().getResources();
        this.A00 = resources;
        this.A02 = AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f19002a);
        this.A01 = AbstractC36435HSq.A0J(this.A00, C01882._name_removed__res_0x7f190009);
    }

    public static String A00(Context context, RetailAddress retailAddress) {
        int i;
        Object[] objArr;
        String str = retailAddress.A02;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = retailAddress.A05;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        String str3 = retailAddress.A04;
        String str4 = retailAddress.A03;
        boolean zIsEmpty = TextUtils.isEmpty(str3);
        boolean zIsEmpty2 = TextUtils.isEmpty(str4);
        Resources resources = context.getResources();
        if (zIsEmpty) {
            if (zIsEmpty2) {
                i = 2132020243;
                objArr = new Object[]{str, str2};
            } else {
                i = 2132020244;
                objArr = new Object[]{str, str2, str4};
            }
        } else if (zIsEmpty2) {
            i = 2132020245;
            objArr = new Object[]{str, str2, str3};
        } else {
            i = 2132020246;
            objArr = new Object[]{str, str2, str3, str4};
        }
        return resources.getString(i, objArr);
    }

    public boolean A01(CallerContext callerContext, FbDraweeView fbDraweeView, LogoImage logoImage) {
        Uri uri;
        int i;
        Preconditions.checkNotNull(fbDraweeView);
        if (logoImage == null || (uri = logoImage.A02) == null) {
            fbDraweeView.setVisibility(8);
        } else {
            fbDraweeView.setVisibility(0);
            fbDraweeView.A08(uri, callerContext);
            fbDraweeView.setBackgroundResource(C01872._name_removed__res_0x7f1800d3);
            int i2 = logoImage.A01;
            if (i2 > 0 && (i = logoImage.A00) > 0) {
                ViewGroup.LayoutParams layoutParams = fbDraweeView.getLayoutParams();
                layoutParams.width = Math.min(i2, this.A02);
                layoutParams.height = Math.min(i, this.A01);
                fbDraweeView.setLayoutParams(layoutParams);
                return true;
            }
        }
        return false;
    }
}
