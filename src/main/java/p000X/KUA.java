package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class KUA implements Runnable {
    public static final String __redex_internal_original_name = "SaveLinkExtensionController$onHandleNewIntentInBackground$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ C37801Hxi A01;

    public KUA(Intent intent, C37801Hxi c37801Hxi) {
        this.A01 = c37801Hxi;
        this.A00 = intent;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        String strA0l;
        int i;
        C37801Hxi c37801Hxi = this.A01;
        Intent intent = this.A00;
        Context context = c37801Hxi.mContext;
        View view = c37801Hxi.mRootView;
        if (context == null || view == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("EXTRA_SAVE_COLLECTION_NAME");
        boolean booleanExtra = intent.getBooleanExtra("EXTRA_SAVE_LINK_SUCCEED", false);
        ViewOnClickListenerC48818NbV viewOnClickListenerC48818NbV = new ViewOnClickListenerC48818NbV(c37801Hxi, 38);
        Resources resources = context.getResources();
        if (stringExtra == null) {
            strA0l = resources.getString(R.string._name_removed__res_0x7f140068);
            i = R.string._name_removed__res_0x7f140054;
        } else {
            strA0l = AbstractC93744aC.A0l(resources, stringExtra, R.string._name_removed__res_0x7f140053);
            i = R.string._name_removed__res_0x7f140055;
        }
        String string = resources.getString(i);
        C24750yX.A0G(strA0l, 2);
        if (booleanExtra) {
            C39319Imt c39319ImtA00 = C39319Imt.A00(null, view, strA0l, 0);
            c39319ImtA00.A0A(-1);
            c39319ImtA00.A0D(viewOnClickListenerC48818NbV, string);
            View viewFindViewById = c39319ImtA00.A0C.findViewById(R.id._name_removed__res_0x7f0b14b8);
            if (viewFindViewById == null) {
                throw AnonymousClass001.A0O();
            }
            ((TextView) viewFindViewById).setMaxLines(1);
            c39319ImtA00.A06();
        }
    }
}
