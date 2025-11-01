package p000X;

import android.content.Context;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class AVB implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcPresenter$maybeApplyFirstAvatarForGroupAvatar$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C207029ru A01;
    public final /* synthetic */ C8GS A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public AVB(Context context, C207029ru c207029ru, C8GS c8gs, String str, boolean z) {
        this.A02 = c8gs;
        this.A00 = context;
        this.A01 = c207029ru;
        this.A04 = z;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        Object[] objArr;
        String str;
        C8GS c8gs = this.A02;
        A5W a5w = (A5W) C273418w.A0D(c8gs.A05);
        Context context2 = this.A00;
        a5w.A04(context2, this.A01, true, false, this.A04, false, true);
        C175468Ha c175468Ha = (C175468Ha) C273418w.A0D(c8gs.A0C);
        String str2 = this.A03;
        String strA0t = C18N.A0t(context2, 2132026312);
        for (C9a7 c9a7 : c175468Ha.A0K) {
            if (c9a7 instanceof C1919192j) {
                EffectImplementation effectImplementation = ((C1919192j) c9a7).A00;
                User userA00 = EffectImplementation.A00(effectImplementation, str2);
                C8KB c8kb = ((AbstractC199529br) effectImplementation).A00;
                if (c8kb != null) {
                    C9Z8 c9z8 = C9Z8.A0r;
                    if (userA00 == null || (str = userA00.A0a.firstName) == null || str.length() == 0) {
                        context = effectImplementation.A01;
                        i = 2132032119;
                        objArr = new Object[]{strA0t};
                    } else {
                        context = effectImplementation.A01;
                        i = 2132032120;
                        objArr = new Object[]{str, strA0t};
                    }
                    String string = context.getString(i, objArr);
                    C24750yX.A0F(string);
                    c8kb.A03(new C194939Hi(null, null, AnonymousClass702.A03.migIconName, EnumC45771zl.SIZE_32, null, null, c9z8, string, null, C17700kr.A00, 0, 0, 3000L, true));
                }
            }
        }
    }
}
