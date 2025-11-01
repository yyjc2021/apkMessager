package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.RestrictUserBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;

/* renamed from: X.Ctt */
/* loaded from: classes6.dex */
public final class C27379Ctt {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4EB A03;
    public InterfaceC875145m A04;
    public C273418w A05;
    public ThreadKey A06;
    public FNA A07;
    public EnumC32502FMu A08;
    public E8M A09;
    public RestrictUserBottomSheetFragment A0A;
    public RestrictUserBottomSheetUserModel A0B;
    public C23905BQi A0C;
    public Integer A0D;
    public Long A0E;

    public static final String A00(C27379Ctt c27379Ctt, boolean z) {
        Context context;
        int i;
        int iIntValue = c27379Ctt.A0D.intValue();
        if (iIntValue == 0) {
            context = c27379Ctt.A00;
            i = 2132035080;
            if (z) {
                i = 2132034460;
            }
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            context = c27379Ctt.A00;
            i = 2132035081;
            if (z) {
                i = 2132034491;
            }
        }
        return AbstractC22353AkE.A0v(context, i);
    }
}
