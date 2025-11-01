package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Nqn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49572Nqn implements InterfaceC36285HMl {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Function1 A02;

    @NeverInline
    public C49572Nqn(Context context, FbUserSession fbUserSession, Function1 function1) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = function1;
    }

    @Override // p000X.InterfaceC36285HMl
    public final void CQG(Community community) {
        if (community != null) {
            Context context = this.A00;
            C22687Apn c22687Apn = new C22687Apn(9, community, this.A01, this.A02, context);
            AbstractC272018e.A05(68401);
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
            C24750yX.A0I(context, migColorScheme);
            C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
            c23061AwO.A0M(2132022971);
            c23061AwO.A05(2132022970);
            DialogInterfaceOnClickListenerC48749NQv.A02(c23061AwO, c22687Apn, 33, 2132022972);
            c23061AwO.A0B(DialogInterfaceOnClickListenerC48748NQu.A00, 2132022969);
            AbstractC22355AkG.A17(c23061AwO);
        }
    }
}
