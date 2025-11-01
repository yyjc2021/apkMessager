package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;

/* renamed from: X.6t8 */
/* loaded from: classes4.dex */
public final class C146776t8 {
    public final Context A00;
    public final MigColorScheme A01;
    public final C146766t7 A02;
    public final ThreadKey A03;

    public C146776t8(Context context, C146766t7 c146766t7, ThreadKey threadKey, MigColorScheme migColorScheme) {
        C24750yX.A0G(c146766t7, 3);
        C24750yX.A0G(threadKey, 4);
        this.A00 = context;
        this.A01 = migColorScheme;
        this.A02 = c146766t7;
        this.A03 = threadKey;
    }

    public void A00(View view, Integer num, int i, int i2, int i3, long j) throws Resources.NotFoundException {
        C146766t7 c146766t7;
        ThreadKey threadKey;
        String str;
        C24750yX.A0G(num, 3);
        int iIntValue = num.intValue();
        Context context = this.A00;
        Resources resources = context.getResources();
        if (iIntValue != 0) {
            String quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f120017, i, AnonymousClass001.A1Z(i));
            C24750yX.A0C(quantityString);
            ((C93834aM) C273318u.A05(context, 67082)).A03(view, this.A01, quantityString);
            c146766t7 = this.A02;
            threadKey = this.A03;
            str = "bottom_sheet_dialog_delete_for_me";
        } else {
            String quantityString2 = resources.getQuantityString(R.plurals._name_removed__res_0x7f120016, i, AnonymousClass001.A1Z(i));
            C24750yX.A0C(quantityString2);
            ((C93834aM) C273318u.A05(context, 67082)).A03(view, this.A01, quantityString2);
            c146766t7 = this.A02;
            threadKey = this.A03;
            str = "bottom_sheet_dialog_delete_for_everyone";
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("successfully_deleted", ConstantsKt.CAMERA_ID_BACK);
        mapA0w.put("is_author", String.valueOf(i2));
        mapA0w.put("is_not_author", String.valueOf(i3));
        C146766t7.A00(c146766t7, threadKey, str, mapA0w, j);
    }

    public void A01(Integer num, int i, int i2, long j) {
        boolean zA1W = AbstractC93744aC.A1W(num);
        int iIntValue = num.intValue();
        C146766t7 c146766t7 = this.A02;
        ThreadKey threadKey = this.A03;
        String str = iIntValue != zA1W ? "bottom_sheet_dialog_delete_for_me" : "bottom_sheet_dialog_delete_for_everyone";
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("successfully_deleted", ConstantsKt.CAMERA_ID_FRONT);
        mapA0w.put("is_author", String.valueOf(i));
        mapA0w.put("is_not_author", String.valueOf(i2));
        C146766t7.A00(c146766t7, threadKey, str, mapA0w, j);
    }
}
