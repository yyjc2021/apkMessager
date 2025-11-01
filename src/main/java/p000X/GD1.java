package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import com.facebook.fbservice.service.ServiceException;

/* loaded from: classes7.dex */
public final class GD1 {
    public int A00 = -1;
    public Activity A01;
    public DialogInterface.OnClickListener A02;
    public ServiceException A03;
    public String A04;
    public String A05;
    public final Resources A06;

    public GD1(Resources resources) {
        this.A06 = resources;
    }

    public void A00(int i) {
        this.A04 = this.A06.getString(i);
    }

    public void A01(int i) {
        this.A05 = this.A06.getString(i);
    }
}
