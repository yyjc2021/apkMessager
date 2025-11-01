package p000X;

import android.content.Context;

/* renamed from: X.JCv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40404JCv {
    public static DialogC37894Hzk A00(JXT jxt, int i) {
        Context context = jxt.A0M;
        DialogC37894Hzk dialogC37894Hzk = new DialogC37894Hzk(context, DialogC37024HhJ.A00(context, i));
        jxt.A00(dialogC37894Hzk.A00);
        dialogC37894Hzk.setCancelable(jxt.A0H);
        if (jxt.A0H) {
            dialogC37894Hzk.setCanceledOnTouchOutside(true);
        }
        dialogC37894Hzk.setOnCancelListener(jxt.A01);
        dialogC37894Hzk.setOnDismissListener(jxt.A06);
        return dialogC37894Hzk;
    }
}
