package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FeB */
/* loaded from: classes7.dex */
public final class C32891FeB {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final ImmutableList A00(Context context, View view, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, C35465Gsm c35465Gsm, MigColorScheme migColorScheme) {
        EnumC34141dR enumC34141dR;
        String string;
        S2B gwE;
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1O(migColorScheme, 2, view);
        CowatchShareModel cowatchShareModel = c35465Gsm.B0k().A02;
        if (cowatchShareModel == null) {
            return C18N.A0c();
        }
        Integer num = cowatchShareModel.A01;
        EnumC34141dR enumC34141dR2 = EnumC34141dR.A0i;
        C2JK c2jk = C2JK.SIZE_32;
        AnonymousClass576 anonymousClass576A00 = DAC.A00(enumC34141dR2, c2jk, new GwD(context, fbUserSession, threadKey, threadSummary, c35465Gsm, this, true), migColorScheme, context.getString(2132021104));
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                throw C18O.A0W("Unsupported CowatchShareSource: ", AbstractC26357Cc9.A00(num));
            }
            enumC34141dR = EnumC34141dR.A2h;
            string = context.getString(2132021082);
            gwE = new GwD(context, fbUserSession, threadKey, threadSummary, c35465Gsm, this, false);
        } else {
            if (!C18N.A1X(C177168Rh.A00((C177168Rh) C273418w.A0D(this.A01)), 2342156983473676283L)) {
                return ImmutableList.m411of((Object) anonymousClass576A00);
            }
            enumC34141dR = EnumC34141dR.A2G;
            string = context.getString(2132021087);
            gwE = new GwE(3, context, view, fbUserSession, cowatchShareModel, threadKey, this);
        }
        return ImmutableList.m412of((Object) DAC.A00(enumC34141dR, c2jk, gwE, migColorScheme, string), (Object) anonymousClass576A00);
    }
}
